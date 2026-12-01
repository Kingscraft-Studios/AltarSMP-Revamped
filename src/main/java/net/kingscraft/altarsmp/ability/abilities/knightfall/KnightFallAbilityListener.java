package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.core.KnightFallKillTracker;
import net.kingscraft.altarsmp.util.TrueDamage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

public final class KnightFallAbilityListener implements Listener {

    private static final long WARNING_COOLDOWN_MILLIS = 2000L;
    private static final int SPEED_UNLOCK_KILLS = 6;
    private static final int WIND_BURST_UNLOCK_KILLS = 2;
    private static final int PATH_UNLOCK_KILLS = 8;
    private static final Component INVISIBLE_LABEL =
            Component.text("[ INVISIBLE ]", NamedTextColor.RED, TextDecoration.BOLD);

    private final AltarSMP plugin;
    private final KnightFallKillTracker killTracker;
    private final Random random = new Random();
    private final Map<UUID, CloakTask> cloaks = new HashMap<>();
    private final Map<UUID, Long> lastWarnings = new HashMap<>();
    private final Set<UUID> speedGranted = new HashSet<>();
    private final BukkitTask speedTask;

    public KnightFallAbilityListener(AltarSMP plugin) {
        this.plugin = plugin;
        this.killTracker = plugin.getKnightfallKillTracker();
        this.speedTask = plugin.getServer().getScheduler().runTaskTimer(
                plugin,
                this::applySpeedLoop,
                0L,
                20L
        );
    }

    @EventHandler
    public void onMaceDamage(EntityDamageByEntityEvent event) {
        if (event.isCancelled() || !(event.getDamager() instanceof Player player)) {
            return;
        }

        ItemStack held = player.getInventory().getItemInMainHand();
        if (!KnightfallEnchantments.isKnightfall(held)) {
            return;
        }

        int damageLimit = plugin.getConfigManager().getInt("knightfallDamageLimit", 12);
        if (damageLimit <= 0 || event.getFinalDamage() <= damageLimit) {
            return;
        }

        event.setDamage(0.0D);

        if (event.getEntity() instanceof LivingEntity livingEntity) {
            TrueDamage.apply(livingEntity, damageLimit, player, true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onMaceCooldown(EntityDamageByEntityEvent event) {
        if (event.isCancelled() || !(event.getDamager() instanceof Player player)) {
            return;
        }

        ItemStack held = player.getInventory().getItemInMainHand();
        if (!KnightfallEnchantments.isKnightfall(held)) {
            return;
        }

        int cooldownSeconds = plugin.getConfigManager().getInt("knightfallCooldown", 0);
        if (cooldownSeconds <= 0 || event.getFinalDamage() <= 1.0D) {
            return;
        }

        if (player.hasCooldown(Material.MACE)) {
            event.setCancelled(true);
            player.setVelocity(player.getVelocity().zero());
            player.setFallDistance(0.0F);
            player.sendMessage(Component.text("Your Knightfall is still on cooldown", NamedTextColor.RED));
            return;
        }

        player.setCooldown(held, cooldownSeconds * 20);
    }

    @EventHandler
    public void onCloakChance(EntityDamageByEntityEvent event) {
        if (event.isCancelled() || !(event.getDamager() instanceof Player player)) {
            return;
        }

        if (!KnightfallEnchantments.isKnightfall(player.getInventory().getItemInMainHand())) {
            return;
        }

        if (!(event.getEntity() instanceof LivingEntity)) {
            return;
        }

        int chance = plugin.getConfigManager().getInt("cloakChances", 10);
        int duration = plugin.getConfigManager().getInt("cloakDuration", 3);

        if (chance <= 0 || duration <= 0) {
            return;
        }

        if (random.nextInt(100) < chance) {
            startCloak(player, duration);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        if (killer == null) {
            killer = KnightfallKillCredit.consume(victim);
        } else {
            KnightfallKillCredit.clear(victim);
        }

        if (killer == null) {
            return;
        }

        if (!KnightfallEnchantments.isKnightfall(killer.getInventory().getItemInMainHand())) {
            return;
        }

        int before = killTracker.getKillCount(killer);
        killTracker.incrementKillCount(killer);
        int kills = killTracker.getKillCount(killer);

        killer.sendMessage(Component.text("Knightfall is now at " + kills + " kills", NamedTextColor.RED));
        KnightfallEnchantments.applyToAll(killer);

        if (before < WIND_BURST_UNLOCK_KILLS && kills >= WIND_BURST_UNLOCK_KILLS) {
            killer.sendMessage(Component.text("Knightfall unlocked Wind Burst I!", NamedTextColor.GOLD));
        }

        if (before < PATH_UNLOCK_KILLS && kills >= PATH_UNLOCK_KILLS) {
            killer.sendMessage(Component.text(
                    "Knightfall path unlocked! Run /knightfall path to choose Density V or Breach IV.",
                    NamedTextColor.GOLD
            ));
        }
    }

    @EventHandler
    public void onEnchantItem(EnchantItemEvent event) {
        ItemStack item = event.getItem();
        if (!KnightfallEnchantments.isKnightfall(item)) {
            return;
        }

        boolean blocked = event.getEnchantsToAdd().keySet().removeIf(KnightfallEnchantments::isForbidden);
        if (!blocked) {
            return;
        }

        warn(event.getEnchanter());
        if (event.getEnchantsToAdd().isEmpty()) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        ItemStack result = event.getResult();
        if (!KnightfallEnchantments.isKnightfall(result)) {
            return;
        }

        if (!(event.getView().getPlayer() instanceof Player player)) {
            return;
        }

        ItemStack cleaned = result.clone();
        boolean blocked = false;

        for (Enchantment enchantment : List.of(
                Enchantment.DENSITY,
                Enchantment.BREACH,
                Enchantment.WIND_BURST
        )) {
            if (cleaned.containsEnchantment(enchantment)) {
                cleaned.removeEnchantment(enchantment);
                blocked = true;
            }
        }

        if (blocked) {
            event.setResult(cleaned);
            warn(player);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        KnightfallEnchantments.applyToAll(player);

        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online != player && cloaks.containsKey(online.getUniqueId())) {
                player.hidePlayer(plugin, online);
            }
        }
    }

    @EventHandler
    public void onItemHeld(PlayerItemHeldEvent event) {
        ItemStack held = event.getPlayer().getInventory().getItem(event.getNewSlot());
        KnightfallEnchantments.apply(event.getPlayer(), held);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        CloakTask cloakTask = cloaks.remove(uuid);
        if (cloakTask != null) {
            cloakTask.cancel();
        }

        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online != player) {
                online.showPlayer(plugin, player);
            }
        }

        speedGranted.remove(uuid);
        KnightfallKillCredit.clear(player);
        lastWarnings.remove(uuid);
    }

    private void startCloak(Player player, int durationSeconds) {
        UUID uuid = player.getUniqueId();
        if (cloaks.containsKey(uuid)) {
            return;
        }

        player.addPotionEffect(new PotionEffect(
                PotionEffectType.INVISIBILITY,
                durationSeconds * 20,
                1,
                true,
                false,
                false
        ));
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 0.5F);
        player.getWorld().spawnParticle(Particle.SQUID_INK, player.getLocation(), 20, 0.0D, 0.0D, 0.0D, 0.0D);

        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online != player) {
                online.hidePlayer(plugin, player);
            }
        }

        CloakTask cloakTask = new CloakTask(player, durationSeconds * 20);
        cloakTask.runTaskTimer(plugin, 0L, 1L);
        cloaks.put(uuid, cloakTask);
    }

    private void endCloak(Player player, boolean playEffects) {
        cloaks.remove(player.getUniqueId());

        if (!player.isOnline()) {
            return;
        }

        player.removePotionEffect(PotionEffectType.INVISIBILITY);

        for (Player online : Bukkit.getOnlinePlayers()) {
            online.showPlayer(plugin, player);
        }

        if (playEffects) {
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 0.5F);
            player.getWorld().spawnParticle(Particle.SQUID_INK, player.getLocation(), 20, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    private void applySpeedLoop() {
        int amplifier = plugin.getConfigManager().getInt("KnightfallSpeedAmplifier", 1);

        for (Player player : Bukkit.getOnlinePlayers()) {
            boolean shouldHaveSpeed = killTracker.getKillCount(player) >= SPEED_UNLOCK_KILLS
                    && KnightfallEnchantments.isKnightfall(player.getInventory().getItemInMainHand());

            if (shouldHaveSpeed) {
                player.addPotionEffect(new PotionEffect(
                        PotionEffectType.SPEED,
                        200,
                        amplifier,
                        true,
                        true,
                        true
                ));
                speedGranted.add(player.getUniqueId());
            } else if (speedGranted.remove(player.getUniqueId())) {
                player.removePotionEffect(PotionEffectType.SPEED);
            }
        }
    }

    private void warn(Player player) {
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        Long last = lastWarnings.get(uuid);

        if (last != null && now - last < WARNING_COOLDOWN_MILLIS) {
            return;
        }

        lastWarnings.put(uuid, now);
        player.sendMessage(Component.text(
                "Knightfall enchants unlock through kills. Wind Burst I unlocks at 2 kills; use /knightfall path at 8 kills for Density V or Breach IV.",
                NamedTextColor.RED
        ));
    }

    private final class CloakTask extends BukkitRunnable {
        private final Player player;
        private final int durationTicks;
        private int ticks;

        private CloakTask(Player player, int durationTicks) {
            this.player = player;
            this.durationTicks = durationTicks;
            this.ticks = 0;
        }

        @Override
        public void run() {
            if (!player.isOnline() || ticks >= durationTicks) {
                endCloak(player, player.isOnline());
                cancel();
                return;
            }

            player.sendActionBar(INVISIBLE_LABEL);
            ticks++;
        }
    }
}
