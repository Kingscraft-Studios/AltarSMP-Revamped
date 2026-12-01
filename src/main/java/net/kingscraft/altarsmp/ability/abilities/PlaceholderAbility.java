package net.kingscraft.altarsmp.ability.abilities;

import net.kingscraft.altarsmp.ability.Ability;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

public class PlaceholderAbility implements Ability {
    private final String name;
    private final long cooldown;

    public PlaceholderAbility(String name, long cooldown) {
        this.name = name;
        this.cooldown = cooldown;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getCooldown() {
        return cooldown;
    }

    @Override
    public boolean activate(Player player) {
        player.sendMessage(Component.text("ACTIVATED!"));
        return true;
    }
}
