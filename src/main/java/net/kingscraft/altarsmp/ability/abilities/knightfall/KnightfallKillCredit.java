package net.kingscraft.altarsmp.ability.abilities.knightfall;

import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public final class KnightfallKillCredit {

    private static final long CREDIT_TTL_NANOS = TimeUnit.SECONDS.toNanos(5);
    private static final Map<UUID, Credit> CREDITS = new HashMap<>();

    private KnightfallKillCredit() {
    }

    public static void mark(LivingEntity victim, Player killer) {
        if (victim == null || killer == null) {
            return;
        }

        pruneExpired();
        CREDITS.put(victim.getUniqueId(),
                new Credit(killer.getUniqueId(), System.nanoTime() + CREDIT_TTL_NANOS));
    }

    public static Player consume(LivingEntity victim) {
        if (victim == null) {
            return null;
        }

        Credit credit = CREDITS.remove(victim.getUniqueId());
        if (credit == null || System.nanoTime() > credit.expiresAtNanos()) {
            return null;
        }

        return Bukkit.getPlayer(credit.killerId());
    }

    public static void clear(LivingEntity victim) {
        if (victim != null) {
            CREDITS.remove(victim.getUniqueId());
        }
    }

    private static void pruneExpired() {
        long now = System.nanoTime();
        Iterator<Map.Entry<UUID, Credit>> iterator = CREDITS.entrySet().iterator();

        while (iterator.hasNext()) {
            if (now > iterator.next().getValue().expiresAtNanos()) {
                iterator.remove();
            }
        }
    }

    private record Credit(UUID killerId, long expiresAtNanos) {
    }
}
