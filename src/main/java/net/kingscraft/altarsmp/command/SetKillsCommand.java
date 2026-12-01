package net.kingscraft.altarsmp.command;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.core.KillTracker;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Locale;

public final class SetKillsCommand implements CommandExecutor, TabCompleter {

    private static final String PERMISSION = "altarsmp.setkills";
    private static final List<String> TRACKER_TYPES = List.of("knightfall", "ancientblade", "bloodlust");
    private static final List<String> AMOUNT_SUGGESTIONS = List.of("0", "4", "10", "25", "50");
    private static final String USAGE =
            "/setkills <knightfall | ancientblade | bloodlust> <Player> <amount>";

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission(PERMISSION)) {
            sender.sendMessage(Component.text("You do not have permission to use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length != 3) {
            sender.sendMessage(Component.text("Usage: " + USAGE, NamedTextColor.RED));
            return true;
        }

        KillTracker tracker = resolveTracker(args[0]);
        if (tracker == null) {
            sender.sendMessage(Component.text("Unknown tracker. Valid types: " + String.join(", ", TRACKER_TYPES), NamedTextColor.RED));
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(Component.text("Player not found: " + args[1], NamedTextColor.RED));
            return true;
        }

        int amount;
        try {
            amount = Integer.parseInt(args[2]);
        } catch (NumberFormatException exception) {
            sender.sendMessage(Component.text("Amount must be a whole number.", NamedTextColor.RED));
            return true;
        }

        if (amount < 0) {
            sender.sendMessage(Component.text("Amount cannot be negative.", NamedTextColor.RED));
            return true;
        }

        tracker.setKillCount(target, amount);

        sender.sendMessage(Component.text()
                .append(Component.text("Set ", NamedTextColor.GRAY))
                .append(Component.text(target.getName(), NamedTextColor.YELLOW))
                .append(Component.text("'s " + trackerName(args[0]) + " kills to ", NamedTextColor.GRAY))
                .append(Component.text(amount, NamedTextColor.GREEN, TextDecoration.BOLD))
                .build());

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission(PERMISSION) || args.length == 0) {
            return List.of();
        }

        List<String> suggestions = switch (args.length) {
            case 1 -> TRACKER_TYPES;
            case 2 -> Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
            case 3 -> AMOUNT_SUGGESTIONS;
            default -> List.of();
        };

        String prefix = args[args.length - 1].toLowerCase(Locale.ROOT);

        return suggestions.stream()
                .filter(suggestion -> suggestion.toLowerCase(Locale.ROOT).startsWith(prefix))
                .toList();
    }

    private KillTracker resolveTracker(String input) {
        AltarSMP plugin = AltarSMP.getInstance();

        return switch (input.toLowerCase(Locale.ROOT)) {
            case "knightfall" -> plugin.getKnightfallKillTracker();
            case "ancientblade" -> plugin.getAncientbladeKillTracker();
            case "bloodlust" -> plugin.getBloodlustKillTracker();
            default -> null;
        };
    }

    private String trackerName(String input) {
        return switch (input.toLowerCase(Locale.ROOT)) {
            case "knightfall" -> "Knightfall";
            case "ancientblade" -> "AncientBlade";
            case "bloodlust" -> "BloodLust";
            default -> input;
        };
    }
}
