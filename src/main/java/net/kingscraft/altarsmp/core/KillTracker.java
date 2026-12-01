package net.kingscraft.altarsmp.core;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.config.KillStorage;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class KillTracker {
    protected final AltarSMP plugin;
    protected final KillType killType;
    protected final Map<UUID, Integer> killCounts;

    public KillTracker(AltarSMP plugin, KillType killType) {
        this.plugin = plugin;
        this.killType = killType;
        this.killCounts = new HashMap<>();
        loadKills();
    }

    protected void loadKills() {
        ConfigurationSection section = KillStorage.get(this.plugin).configSection(this.killType);
        for (String key : section.getKeys(false)) {
            try {
                UUID uuid = UUID.fromString(key);
                this.killCounts.put(uuid, section.getInt(key + ".kills", 0));
            } catch (IllegalArgumentException exception) {
                this.plugin.getLogger().warning("Invalid UUID in kills.yml (" + this.killType.getSectionName() + "): " + key);
            }
        }
    }

    public void setKillCount(Player player, int killCount) {
        UUID uuid = player.getUniqueId();
        this.killCounts.put(uuid, killCount);
        store(uuid, player.getName(), killCount);
    }

    // TODO: inline this instead and remove this!
    public void incrementKillCount(Player player) {
        setKillCount(player, getKillCount(player) + 1);
    }

    public int getKillCount(Player player) {
        return this.killCounts.getOrDefault(player.getUniqueId(), 0);
    }

    private void store(UUID uuid, String name, int killCount) {
        ConfigurationSection section = KillStorage.get(this.plugin).configSection(this.killType);
        section.set(uuid + ".name", name);
        section.set(uuid + ".kills", killCount);
        KillStorage.get(this.plugin).save();
    }

    public void flush() { KillStorage.get(this.plugin).save(); }
}
