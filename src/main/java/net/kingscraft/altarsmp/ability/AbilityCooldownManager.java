package net.kingscraft.altarsmp.ability;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AbilityCooldownManager {
    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    private final Map<UUID, Map<Ability, Long>> cooldowns = new HashMap<>();

    public void setCooldown(Player player, Ability ability) {
        long expiration = System.nanoTime() + (ability.getCooldown() * NANOS_PER_SECOND);

        cooldowns.computeIfAbsent(player.getUniqueId(), uuid -> new HashMap<>()).put(ability, expiration);
    }

    public boolean isOnCooldown(Player player, Ability ability) {
        return getRemainingCooldown(player, ability) > 0;
    }

    public long getRemainingCooldown(Player player, Ability ability) {
        Map<Ability, Long> playerCooldowns = cooldowns.get(player.getUniqueId());

        if (playerCooldowns == null)
            return 0;

        Long expiration = playerCooldowns.get(ability);

        if (expiration == null)
            return 0;

        long remaining = expiration - System.nanoTime();

        if (remaining <= 0) {
            removeCooldown(player, ability);
            return 0;
        }

        return (remaining + NANOS_PER_SECOND - 1) / NANOS_PER_SECOND;
    }

    public void removeCooldown(Player player, Ability ability) {
        Map<Ability, Long> playerCooldowns = cooldowns.get(player.getUniqueId());

        if (playerCooldowns == null)
            return;

        playerCooldowns.remove(ability);

        if (playerCooldowns.isEmpty()) {
            cooldowns.remove(player.getUniqueId());
        }
    }

    public void clearCooldowns(Player player) {
        cooldowns.remove(player.getUniqueId());
    }

    public void clearAllCooldowns() {
        cooldowns.clear();
    }

    /**
     * Drops expired cooldown entries so the map does not keep growing for players
     * who used an ability once and never triggered the lazy removal again.
     */
    public void pruneExpired() {
        long now = System.nanoTime();

        cooldowns.values().forEach(playerCooldowns -> playerCooldowns.values().removeIf(expiration -> expiration - now <= 0));
        cooldowns.values().removeIf(Map::isEmpty);
    }
}
