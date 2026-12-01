package net.kingscraft.altarsmp.bossbar;

import net.kingscraft.altarsmp.AltarSMP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class BossBarManager {

    private static final long NANOS_PER_SECOND = 1_000_000_000L;
    private static final Map<UUID, List<PlayerBossBar>> BARS = new HashMap<>();

    private static BukkitTask updaterTask;

    private BossBarManager() {
    }

    public static void start() {
        if (updaterTask != null) {
            return;
        }

        updaterTask = Bukkit.getScheduler().runTaskTimer(AltarSMP.getInstance(), BossBarManager::tick, 1L, 1L);
    }

    public static void shutdown() {
        if (updaterTask != null) {
            updaterTask.cancel();
            updaterTask = null;
        }

        for (List<PlayerBossBar> bars : BARS.values()) {
            removeBars(bars);
        }
        BARS.clear();
    }

    public static void createBar(Player player, String title, int durationSeconds, TextColor textColor, BarColor barColor) {
        if (player == null || !player.isOnline() || title == null || title.isBlank() || durationSeconds <= 0) {
            return;
        }

        removeBar(player, title);

        long durationNanos = durationSeconds * NANOS_PER_SECOND;
        long expireNanos = System.nanoTime() + durationNanos;

        BossBar bar = Bukkit.createBossBar(
                LegacyComponentSerializer.legacySection().serialize(formatTitle(Component.text(title), textColor)),
                barColor == null ? BarColor.WHITE : barColor,
                BarStyle.SOLID
        );
        bar.setProgress(1.0D);
        bar.addPlayer(player);

        BARS.computeIfAbsent(player.getUniqueId(), uuid -> new ArrayList<>())
                .add(new PlayerBossBar(bar, title, expireNanos, durationNanos));
    }

    public static void removeBar(Player player, String title) {
        if (player == null || title == null) {
            return;
        }

        UUID uuid = player.getUniqueId();
        List<PlayerBossBar> bars = BARS.get(uuid);
        if (bars == null) {
            return;
        }

        bars.removeIf(playerBossBar -> {
            if (title.equalsIgnoreCase(playerBossBar.getTitle())) {
                playerBossBar.getBar().removeAll();
                return true;
            }
            return false;
        });

        if (bars.isEmpty()) {
            BARS.remove(uuid);
        }
    }

    public static void removeAllBars(Player player) {
        if (player == null) {
            return;
        }

        List<PlayerBossBar> bars = BARS.remove(player.getUniqueId());
        if (bars != null) {
            removeBars(bars);
        }
    }

    public static Component formatTitle(Component title, TextColor color) {
        Component formatted = title.decorate(TextDecoration.BOLD);
        return color == null ? formatted : formatted.colorIfAbsent(color);
    }

    private static void tick() {
        long nowNanos = System.nanoTime();
        Iterator<Map.Entry<UUID, List<PlayerBossBar>>> iterator = BARS.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<UUID, List<PlayerBossBar>> entry = iterator.next();
            Player player = Bukkit.getPlayer(entry.getKey());
            List<PlayerBossBar> bars = entry.getValue();

            if (player == null || !player.isOnline()) {
                removeBars(bars);
                iterator.remove();
                continue;
            }

            Iterator<PlayerBossBar> barIterator = bars.iterator();
            while (barIterator.hasNext()) {
                PlayerBossBar playerBossBar = barIterator.next();
                if (playerBossBar.isExpired(nowNanos)) {
                    playerBossBar.getBar().removeAll();
                    barIterator.remove();
                    continue;
                }

                playerBossBar.getBar().setProgress(playerBossBar.progress(nowNanos));
            }

            if (bars.isEmpty()) {
                iterator.remove();
            }
        }
    }

    private static void removeBars(List<PlayerBossBar> bars) {
        for (PlayerBossBar bar : bars) {
            bar.getBar().removeAll();
        }
    }
}
