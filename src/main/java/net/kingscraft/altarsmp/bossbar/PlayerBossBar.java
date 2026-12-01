package net.kingscraft.altarsmp.bossbar;

import org.bukkit.boss.BossBar;

import java.util.Objects;

final class PlayerBossBar {

    private final BossBar bar;
    private final String title;
    private final long expireNanos;
    private final long durationNanos;

    PlayerBossBar(BossBar bar, String title, long expireNanos, long durationNanos) {
        this.bar = Objects.requireNonNull(bar, "bar");
        this.title = Objects.requireNonNull(title, "title");
        this.expireNanos = expireNanos;
        this.durationNanos = durationNanos;
    }

    BossBar getBar() {
        return bar;
    }

    String getTitle() {
        return title;
    }

    boolean isExpired(long nowNanos) {
        return remainingNanos(nowNanos) <= 0L;
    }

    double progress(long nowNanos) {
        if (durationNanos <= 0L) {
            return 0.0D;
        }

        double progress = (double) remainingNanos(nowNanos) / (double) durationNanos;
        return Math.clamp(progress, 0.0D, 1.0D);
    }

    private long remainingNanos(long nowNanos) {
        return expireNanos - nowNanos;
    }
}