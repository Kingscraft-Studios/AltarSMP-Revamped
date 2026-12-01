package net.kingscraft.altarsmp;

import net.kingscraft.altarsmp.config.Config;
import net.kingscraft.altarsmp.item.CustomItemRegistry;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;

public final class AltarSMP extends JavaPlugin {
    public KillTracker BLOODLUST_KILL_TRACKER;
    public KillTracker ANCIENTBLADE_KILL_TRACKER;
    public KnightFallKillTracker KNIGHTFALL_KILL_TRACKER;
    private Config config;

    private static AltarSMP instance;

    @Override
    public void onEnable() {
        instance = this;
        config = new Config(this);
        config.load();

        BLOODLUST_KILL_TRACKER = new KillTracker(this, KillType.BLOODLUST);
        ANCIENTBLADE_KILL_TRACKER = new KillTracker(this, KillType.ANCIENTBLADE);
        KNIGHTFALL_KILL_TRACKER = new KnightFallKillTracker(this);

        CustomItemRegistry.create();

        // bStats
        new Metrics(this, 34971);
    }

    @Override
    public void onDisable() {
        config.save();

        if (this.BLOODLUST_KILL_TRACKER != null)
            this.BLOODLUST_KILL_TRACKER.flush();

        if (this.KNIGHTFALL_KILL_TRACKER != null)
            this.KNIGHTFALL_KILL_TRACKER.flush();

        if (this.ANCIENTBLADE_KILL_TRACKER != null)
            this.ANCIENTBLADE_KILL_TRACKER.flush();
    }

    public Config getConfigManager() {
        return config;
    }

    public KillTracker getBloodlustKillTracker() { return BLOODLUST_KILL_TRACKER; }
    public KillTracker getAncientbladeKillTracker() { return ANCIENTBLADE_KILL_TRACKER; }
    public KnightFallKillTracker getKnightfallKillTracker() { return KNIGHTFALL_KILL_TRACKER; }

    public static AltarSMP getInstance() {
        return instance;
    }
}
