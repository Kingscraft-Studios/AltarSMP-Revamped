package net.kingscraft.altarsmp;

import net.kingscraft.altarsmp.ability.AbilityCooldownManager;
import net.kingscraft.altarsmp.ability.AbilityDispatcher;
import net.kingscraft.altarsmp.ability.AbilityInputListener;
import net.kingscraft.altarsmp.ability.AbilityRegistry;
import net.kingscraft.altarsmp.ability.abilities.Abilities;
import net.kingscraft.altarsmp.bossbar.BossBarManager;
import net.kingscraft.altarsmp.command.KnightfallCommand;
import net.kingscraft.altarsmp.command.SetKillsCommand;
import net.kingscraft.altarsmp.config.Config;
import net.kingscraft.altarsmp.core.KillTracker;
import net.kingscraft.altarsmp.core.KillType;
import net.kingscraft.altarsmp.core.KnightFallKillTracker;
import net.kingscraft.altarsmp.item.CustomItemRegistry;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public final class AltarSMP extends JavaPlugin {
    public KillTracker BLOODLUST_KILL_TRACKER;
    public KillTracker ANCIENTBLADE_KILL_TRACKER;
    public KnightFallKillTracker KNIGHTFALL_KILL_TRACKER;
    private Config config;

    private AbilityCooldownManager cooldownManager;
    private AbilityDispatcher dispatcher;
    private AbilityRegistry abilityRegistry;

    private BukkitTask cooldownPruneTask;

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

        cooldownManager = new AbilityCooldownManager();
        dispatcher = new AbilityDispatcher(cooldownManager);
        abilityRegistry = new AbilityRegistry();

        abilityRegistry.register("knightfall", Abilities.KNIGHTFALL_PRIMARY, Abilities.KNIGHTFALL_SECONDARY);

        getServer().getPluginManager().registerEvents( new AbilityInputListener(abilityRegistry, dispatcher), this);

        // TODO: First Check Whether the Command is registered first if yes Register if not Log Severe!
        SetKillsCommand setKillsCommand = new SetKillsCommand();
        getCommand("setkills").setExecutor(setKillsCommand);
        getCommand("setkills").setTabCompleter(setKillsCommand);

        KnightfallCommand knightfallCommand = new KnightfallCommand();
        getCommand("knightfall").setExecutor(knightfallCommand);
        getCommand("knightfall").setTabCompleter(knightfallCommand);

        // Periodically drop expired cooldown entries so the map cannot grow forever.
        cooldownPruneTask = getServer().getScheduler().runTaskTimer(this, cooldownManager::pruneExpired, 20L * 60, 20L * 60);

        BossBarManager.start();

        // bStats
        new Metrics(this, 34971);
    }

    @Override
    public void onDisable() {
        if (cooldownPruneTask != null) {
            cooldownPruneTask.cancel();
            cooldownPruneTask = null;
        }

        BossBarManager.shutdown();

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

    public AbilityCooldownManager getCooldownManager() { return cooldownManager; }
    public AbilityDispatcher getAbilityDispatcher() { return dispatcher; }
    public AbilityRegistry getAbilityRegistry() { return abilityRegistry; }

    public static AltarSMP getInstance() {
        return instance;
    }
}
