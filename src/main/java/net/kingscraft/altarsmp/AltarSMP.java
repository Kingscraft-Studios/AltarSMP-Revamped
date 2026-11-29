package net.kingscraft.altarsmp;

import net.kingscraft.altarsmp.config.Config;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;

public final class AltarSMP extends JavaPlugin {
    private Config config;

    @Override
    public void onEnable() {
        config = new Config(this);
        config.load();

        // bStats
        new Metrics(this, 34971);
    }

    @Override
    public void onDisable() {
        config.save();
    }
}
