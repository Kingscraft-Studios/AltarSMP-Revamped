package net.kingscraft.altarsmp.command;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.ability.abilities.knightfall.KnightfallEnchantments;
import net.kingscraft.altarsmp.menu.DialogBuilder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Locale;

public final class KnightfallCommand implements CommandExecutor, TabCompleter {

    private static final int REQUIRED_KILLS = 8;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("This command can only be used by players.", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0 || !args[0].equalsIgnoreCase("path")) {
            player.sendMessage(Component.text("Usage: /knightfall path", NamedTextColor.RED));
            return true;
        }

        ItemStack item = getHeldKnightfall(player);
        if (item == null) {
            player.sendMessage(Component.text("Hold the Knightfall mace whose path you want to change.", NamedTextColor.RED));
            return true;
        }

        if (AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player) < REQUIRED_KILLS) {
            player.sendMessage(Component.text("Reach " + REQUIRED_KILLS
                    + " Knightfall kills to unlock your mace path.", NamedTextColor.RED));
            return true;
        }

        Long lastChange = KnightfallEnchantments.getLastChange(item);
        if (lastChange != null) {
            long elapsed = Math.max(0L, System.currentTimeMillis() - lastChange);
            long remaining = KnightfallEnchantments.CHANGE_COOLDOWN_MILLIS - elapsed;

            if (remaining > 0) {
                player.sendMessage(Component.text("You can change this Knightfall's path again in "
                        + formatDuration(remaining) + ".", NamedTextColor.RED));
                return true;
            }
        }

        openPathDialog(player);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return args.length == 1 ? List.of("path") : List.of();
    }

    private void openPathDialog(Player player) {
        DialogBuilder.multiAction()
                .title(Component.text("Chose your KnightFall's Path", NamedTextColor.RED, TextDecoration.BOLD))
                .columns(2)
                .addActionButton(Component.text("Breach", NamedTextColor.GOLD),
                        target -> submitPath(target, KnightfallEnchantments.BREACH))
                .addActionButton(Component.text("Density", NamedTextColor.GOLD),
                        target -> submitPath(target, KnightfallEnchantments.DENSITY))
                .show(player);
    }

    private void submitPath(Player player, String path) {
        AltarSMP plugin = AltarSMP.getInstance();
        if (!plugin.isEnabled()) {
            return;
        }

        plugin.getServer().getScheduler().runTask(plugin, () -> selectPath(player, path));
    }

    private void selectPath(Player player, String choice) {
        String path = choice == null ? "" : choice.toUpperCase(Locale.ROOT);

        if (!path.equals(KnightfallEnchantments.DENSITY) && !path.equals(KnightfallEnchantments.BREACH)) {
            player.sendMessage(Component.text("Invalid Knightfall path.", NamedTextColor.RED));
            return;
        }

        ItemStack item = getHeldKnightfall(player);
        if (item == null) {
            player.sendMessage(Component.text("Hold the Knightfall mace whose path you want to change.", NamedTextColor.RED));
            return;
        }

        if (AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player) < REQUIRED_KILLS) {
            player.sendMessage(Component.text("Reach " + REQUIRED_KILLS
                    + " Knightfall kills to unlock your mace path.", NamedTextColor.RED));
            return;
        }

        String current = KnightfallEnchantments.getStoredPath(item);
        if (current != null && current.equals(path)) {
            KnightfallEnchantments.apply(player, item);
            player.updateInventory();
            player.sendMessage(Component.text("This Knightfall's path is already " + path + ".", NamedTextColor.YELLOW));
            return;
        }

        KnightfallEnchantments.setPath(item, path);
        KnightfallEnchantments.apply(player, item);
        player.updateInventory();

        player.sendMessage(Component.text("This Knightfall's path set to " + path + ".", NamedTextColor.GREEN));
        player.playSound(player, Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
    }

    private ItemStack getHeldKnightfall(Player player) {
        ItemStack mainHand = player.getInventory().getItemInMainHand();
        if (KnightfallEnchantments.isKnightfall(mainHand)) {
            return mainHand;
        }

        ItemStack offHand = player.getInventory().getItemInOffHand();
        return KnightfallEnchantments.isKnightfall(offHand) ? offHand : null;
    }

    private String formatDuration(long millis) {
        long minutes = Math.max(1L, millis / 60000L);
        long hours = minutes / 60L;
        long remainder = minutes % 60L;
        return hours > 0L ? hours + "h " + remainder + "m" : remainder + "m";
    }
}
