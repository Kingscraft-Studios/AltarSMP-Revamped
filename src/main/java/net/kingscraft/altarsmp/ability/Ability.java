package net.kingscraft.altarsmp.ability;

import net.kingscraft.altarsmp.bossbar.BossBarManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.boss.BarColor;
import org.bukkit.entity.Player;

public interface Ability {
    String getName();
    long getCooldown();
    boolean activate(Player player);

    default boolean isReady(Player player, AbilityCooldownManager cooldowns) {
        return !cooldowns.isOnCooldown(player, this);
    }

    default void onSuccess(Player player, AbilityCooldownManager cooldowns) {
        cooldowns.setCooldown(player, this);
    }

    default Component getNotReadyMessage(Player player, AbilityCooldownManager cooldowns) {
        long remaining = cooldowns.getRemainingCooldown(player, this);

        return Component.text("Ability is on cooldown for ", NamedTextColor.RED)
                .append(Component.text(remaining, NamedTextColor.RED).decorate(TextDecoration.BOLD))
                .append(Component.text(" s", NamedTextColor.RED));
    }

    default String bossBarTitle() {
        return getName() + " - " + getCooldown() + "s";
    }

    default String bossBarTitle(Player player) {
        return bossBarTitle();
    }

    default int bossBarDurationSeconds(Player player) {
        return (int) Math.max(1L, getCooldown());
    }

    default TextColor bossBarTextColor() {
        return NamedTextColor.YELLOW;
    }

    default BarColor bossBarColor() {
        return BarColor.YELLOW;
    }

    default void showBossBar(Player player) {
        BossBarManager.createBar(
                player,
                bossBarTitle(player),
                bossBarDurationSeconds(player),
                bossBarTextColor(),
                bossBarColor()
        );
    }
}
