package net.kingscraft.altarsmp.core;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.ability.abilities.knightfall.KnightfallEnchantments;
import org.bukkit.entity.Player;

public class KnightFallKillTracker extends KillTracker {
    public KnightFallKillTracker(AltarSMP plugin) {
        super(plugin, KillType.KNIGHTFALL);
    }

    @Override
    public void setKillCount(Player player, int killCount) {
        super.setKillCount(player, killCount);

        this.plugin.getServer().getScheduler().runTask(this.plugin, () -> KnightfallEnchantments.applyToAll(player));
    }
}
