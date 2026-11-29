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

    public String getString(String path) {
        return configuration.getString(path);
    }

    public int getInt(String path) {
        return configuration.getInt(path);
    }

    public boolean getBoolean(String path) {
        return configuration.getBoolean(path);
    }

    public void set(String path, Object value) {
        configuration.set(path, value);
    }
}
