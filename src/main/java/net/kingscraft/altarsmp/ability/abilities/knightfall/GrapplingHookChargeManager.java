package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.bossbar.BossBarManager;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

final class GrapplingHookChargeManager {

    private static final int MAX_CHARGES = 3;
    private static final String BAR_TITLE_PREFIX = "Grappling Hook x";

    private final Map<UUID, Integer> spentCharges = new HashMap<>();
    private final Map<UUID, BukkitTask> restoreTasks = new HashMap<>();

    boolean canUse(Player player) {
        return spentCharges.getOrDefault(player.getUniqueId(), 0) < MAX_CHARGES;
    }

    int getSpentCharges(Player player) {
        return spentCharges.getOrDefault(player.getUniqueId(), 0);
    }

    void consume(Player player) {
        UUID uuid = player.getUniqueId();

        BukkitTask task = restoreTasks.remove(uuid);
        if (task != null) {
            task.cancel();
        }

        int spent = Math.min(MAX_CHARGES, spentCharges.getOrDefault(uuid, 0) + 1);
        spentCharges.put(uuid, spent);

        clearChargeBars(player);

        BukkitTask restoreTask = Bukkit.getScheduler().runTaskLater(AltarSMP.getInstance(), () -> restoreCharge(uuid), getRechargeTicks());
        restoreTasks.put(uuid, restoreTask);
    }

    void showChargeBar(Player player) {
        int spent = getSpentCharges(player);

        if (spent <= 0) {
            return;
        }

        clearChargeBars(player);

        BossBarManager.createBar(player, BAR_TITLE_PREFIX + spent, getRechargeSeconds(), NamedTextColor.YELLOW, BarColor.YELLOW);
    }

    void clear(Player player) {
        UUID uuid = player.getUniqueId();

        BukkitTask task = restoreTasks.remove(uuid);
        if (task != null) {
            task.cancel();
        }

        spentCharges.remove(uuid);
        clearChargeBars(player);
    }

    private void restoreCharge(UUID uuid) {
        restoreTasks.remove(uuid);

        int spent = spentCharges.getOrDefault(uuid, 0) - 1;

        if (spent <= 0) {
            spentCharges.remove(uuid);
            return;
        }

        spentCharges.put(uuid, spent);

        Player player = Bukkit.getPlayer(uuid);
        if (player != null && player.isOnline()) {
            clearChargeBars(player);
            showChargeBar(player);
        }

        BukkitTask restoreTask = Bukkit.getScheduler().runTaskLater(AltarSMP.getInstance(), () -> restoreCharge(uuid), getRechargeTicks());
        restoreTasks.put(uuid, restoreTask);
    }

    private void clearChargeBars(Player player) {
        for (int charge = 1; charge <= MAX_CHARGES; charge++) {
            BossBarManager.removeBar(player, BAR_TITLE_PREFIX + charge);
        }
    }

    private int getRechargeSeconds() {
        return AltarSMP.getInstance().getConfigManager().getInt("grapplingHookCooldown", 10);
    }

    private long getRechargeTicks() {
        return getRechargeSeconds() * 20L;
    }
}
