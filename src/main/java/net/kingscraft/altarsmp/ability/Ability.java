package net.kingscraft.altarsmp.ability;

import org.bukkit.entity.Player;

public interface Ability {
    String getName();
    long getCooldown();
    boolean activate(Player player);
}
