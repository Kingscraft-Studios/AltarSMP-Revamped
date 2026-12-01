package net.kingscraft.altarsmp.ability;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;

public class AbilityDispatcher {
    private final AbilityCooldownManager cooldownManager;

    public AbilityDispatcher(AbilityCooldownManager manager) {
        this.cooldownManager = manager;
    }

    public boolean activatePrimary(Player player, Ability ability) {
        return activate(player, ability);
    }

    public boolean activateSecondary(Player player, Ability ability) {
        return activate(player, ability);
    }

    private boolean activate(Player player, Ability ability) {
        if (cooldownManager.isOnCooldown(player, ability)) {
            long remaining = cooldownManager.getRemainingCooldown(player, ability);

            player.sendMessage(Component.text("Ability is on cooldown for " + remaining + " seconds.", NamedTextColor.RED));

            return false;
        }

        if (!ability.activate(player))
            return false;

        cooldownManager.setCooldown(player, ability);

        return true;
    }

}
