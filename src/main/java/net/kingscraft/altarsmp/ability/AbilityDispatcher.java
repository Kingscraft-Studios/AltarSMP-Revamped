package net.kingscraft.altarsmp.ability;

import net.kyori.adventure.text.Component;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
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
        if (!ability.isReady(player, cooldownManager)) {
            Component message = ability.getNotReadyMessage(player, cooldownManager);

            player.sendActionBar(message);
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, SoundCategory.NEUTRAL, 1.0f, 1.0f);

            return false;
        }

        if (!ability.activate(player))
            return false;

        player.swingMainHand();
        player.updateInventory();

        ability.onSuccess(player, cooldownManager);
        ability.showBossBar(player);

        return true;
    }

}
