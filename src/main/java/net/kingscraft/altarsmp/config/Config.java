package net.kingscraft.altarsmp.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class Config {

    private final JavaPlugin plugin;
    private FileConfiguration configuration;

    public Config(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();

        this.configuration = plugin.getConfig();
    }

    public void save() {
        plugin.saveConfig();
    }

    public void reload() {
        plugin.reloadConfig();
        this.configuration = plugin.getConfig();
    }

    public String getString(String path, String def) {
        return configuration.getString(path, def);
    }

    public int getInt(String path, int def) {
        return configuration.getInt(path, def);
    }

    public boolean getBoolean(String path, boolean def) {
        return configuration.getBoolean(path, def);
    }

    public double getDouble(String path, double def) {
        return configuration.getDouble(path, def);
    }

    public void set(String path, Object value) {
        configuration.set(path, value);
    }
}
