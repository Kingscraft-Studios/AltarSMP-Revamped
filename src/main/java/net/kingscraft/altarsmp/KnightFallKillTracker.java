package net.kingscraft.altarsmp;

import org.bukkit.entity.Player;

public class KnightFallKillTracker extends KillTracker {
    public KnightFallKillTracker(AltarSMP plugin) {
        super(plugin, KillType.KNIGHTFALL);
    }

    @Override
    public void setKillCount(Player player, int killCount) {
        super.setKillCount(player, killCount);

        if (!this.plugin.isEnabled()) {
            return;
        }
        // TODO: FIX ME!
//        this.plugin.getServer().getScheduler().runTask(this.plugin, () -> KnightfallEnchantments.applyToAll(player));
    }
}
