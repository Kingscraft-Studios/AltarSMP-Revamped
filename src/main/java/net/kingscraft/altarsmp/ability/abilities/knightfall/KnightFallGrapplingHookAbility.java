package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.ability.Ability;
import net.kingscraft.altarsmp.ability.AbilityCooldownManager;
import net.kingscraft.altarsmp.ability.AbilityListenerProvider;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.RayTraceResult;

public class KnightFallGrapplingHookAbility implements Ability, AbilityListenerProvider {

    private static final String NAME = "Grappling Hook";
    private static final int REQUIRED_KILLS = 4;

    private final GrapplingHookChargeManager chargeManager = new GrapplingHookChargeManager();
    private final Listener listener = new KnightFallAbilityListener(AltarSMP.getInstance());

    @Override
    public Listener getListener() {
        return listener;
    }

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public long getCooldown() {
        return AltarSMP.getInstance().getConfigManager().getInt("grapplingHookCooldown", 10);
    }

    @Override
    public boolean activate(Player player) {
        if (AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player) < REQUIRED_KILLS) {
            return false;
        }

        int maxDistance = AltarSMP.getInstance().getConfigManager().getInt("grapplingHookMaxDistance", 50);
        Location target = findHookTargetBlock(player, maxDistance);

        if (target == null || !chargeManager.canUse(player)) {
            return false;
        }

        chargeManager.consume(player);
        launchGrapple(target, player, maxDistance);

        return true;
    }

    @Override
    public boolean isReady(Player player, AbilityCooldownManager cooldowns) {
        return chargeManager.canUse(player);
    }

    @Override
    public void onSuccess(Player player, AbilityCooldownManager cooldowns) {
        // Charges handle their own restore timing; no normal cooldown is applied.
    }

    @Override
    public Component getNotReadyMessage(Player player, AbilityCooldownManager cooldowns) {
        return Component.text("Grappling Hook is recharging.", NamedTextColor.RED);
    }

    @Override
    public void showBossBar(Player player) {
        chargeManager.showChargeBar(player);
    }

    private Location findHookTargetBlock(Player player, int maxDistance) {
        RayTraceResult result = player.getWorld().rayTraceBlocks(player.getEyeLocation(), player.getEyeLocation().getDirection(), maxDistance);

        if (result == null || result.getHitBlock() == null) {
            player.sendMessage(Component.text("No target block found!", NamedTextColor.RED));
            return null;
        }

        return result.getHitBlock().getLocation().add(0.5D, 0.0D, 0.5D);
    }

    private void launchGrapple(Location target, Player player, int maxDistance) {
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ZOMBIE_ATTACK_IRON_DOOR, 1.0F, 2.0F);

        ItemStack chainItem = new ItemStack(Material.IRON_CHAIN);
        Location hookLocation = target.clone().add(0.0D, 1.0D, 0.0D);

        hookLocation.getWorld().spawnParticle(Particle.GUST, hookLocation, 0, 0.0D, 0.0D, 0.0D, 0.0D);
        hookLocation.getWorld().spawnParticle(Particle.ITEM, hookLocation, 120, 0.2D, 0.2D, 0.2D, 0.1D, chainItem);

        double strength = AltarSMP.getInstance().getConfigManager().getDouble("grapplingHookStrength", 1.5D);
        int leapStrength = AltarSMP.getInstance().getConfigManager().getInt("grapplingHookLeapStrength", 1);
        double maxTicks = maxDistance / strength;

        new GrapplePullTask(player, maxTicks, hookLocation, leapStrength, chainItem, strength).runTaskTimer(AltarSMP.getInstance(), 0L, 1L);
    }
}
