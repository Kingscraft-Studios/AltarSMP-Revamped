package net.kingscraft.altarsmp.config;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.core.KillType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class KillStorage {
    private static KillStorage instance;

    private final AltarSMP plugin;
    private final File dataFile;
    private final FileConfiguration config;

    private KillStorage(AltarSMP plugin) {
        this.plugin = plugin;
        if (!this.plugin.getDataFolder().exists()) {
            if (!this.plugin.getDataFolder().mkdirs()) {
                this.plugin.getLogger().warning("Unable to create plugin data directory");
            }
        }

        this.dataFile = new File(this.plugin.getDataFolder(), "kills.yml");
        if (!this.dataFile.exists()) {
            try {
                if (!this.dataFile.createNewFile()) {
                    this.plugin.getLogger().warning("Unable to create kills.yml");
                }
            } catch (IOException exception) {
                this.plugin.getLogger().severe("Exception while creating file: " + exception);
            }
        }

        this.config = YamlConfiguration.loadConfiguration(this.dataFile);
    }

    public static synchronized KillStorage get(AltarSMP plugin) {
        if (instance == null) {
            instance = new KillStorage(plugin);
        }

        return instance;
    }

    public ConfigurationSection configSection(KillType type) {
        ConfigurationSection section = this.config.getConfigurationSection(type.getSectionName());
        if (section == null) {
            section = this.config.createSection(type.getSectionName());
        }

        return section;
    }

    public void save() {
        try {
            this.config.save(this.dataFile);
        } catch (IOException exception) {
            this.plugin.getLogger().severe("Failed to save kills.yml: " + exception);
        }
    }
}
