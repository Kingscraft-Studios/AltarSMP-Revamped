package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.util.ItemUtil;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public final class KnightfallEnchantments {

    public static final String DENSITY = "DENSITY";
    public static final String BREACH = "BREACH";
    public static final long CHANGE_COOLDOWN_MILLIS = 24L * 60L * 60L * 1000L;

    public static final NamespacedKey PATH_KEY =
            new NamespacedKey(AltarSMP.getInstance(), "knightfall_path");
    public static final NamespacedKey CHANGED_AT_KEY =
            new NamespacedKey(AltarSMP.getInstance(), "knightfall_path_changed_at");

    private static final String KNIGHTFALL_ID = "knightfall";
    private static final int WIND_BURST_KILLS = 2;
    private static final int PATH_KILLS = 8;

    private KnightfallEnchantments() {
    }

    public static boolean isKnightfall(ItemStack itemStack) {
        return KNIGHTFALL_ID.equals(ItemUtil.getItemId(itemStack));
    }

    public static boolean isForbidden(Enchantment enchantment) {
        return enchantment.equals(Enchantment.DENSITY)
                || enchantment.equals(Enchantment.BREACH)
                || enchantment.equals(Enchantment.WIND_BURST);
    }

    public static String getStoredPath(ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }

        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return null;
        }

        return meta.getPersistentDataContainer().get(PATH_KEY, PersistentDataType.STRING);
    }

    public static Long getLastChange(ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }

        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return null;
        }

        return meta.getPersistentDataContainer().get(CHANGED_AT_KEY, PersistentDataType.LONG);
    }

    public static void setPath(ItemStack itemStack, String path) {
        if (itemStack == null) {
            return;
        }

        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return;
        }

        meta.getPersistentDataContainer().set(PATH_KEY, PersistentDataType.STRING, path);
        meta.getPersistentDataContainer().set(CHANGED_AT_KEY, PersistentDataType.LONG, System.currentTimeMillis());
        itemStack.setItemMeta(meta);
    }

    public static void apply(Player player, ItemStack itemStack) {
        if (player == null || itemStack == null || !isKnightfall(itemStack)) {
            return;
        }

        int kills = AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player);
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return;
        }

        boolean changed = false;

        if (kills >= WIND_BURST_KILLS && meta.getEnchantLevel(Enchantment.WIND_BURST) < 1) {
            meta.addEnchant(Enchantment.WIND_BURST, 1, true);
            changed = true;
        }

        String path = getStoredPath(itemStack);

        if (kills >= PATH_KILLS && (DENSITY.equals(path) || BREACH.equals(path))) {
            Enchantment wanted = DENSITY.equals(path) ? Enchantment.DENSITY : Enchantment.BREACH;
            Enchantment other = DENSITY.equals(path) ? Enchantment.BREACH : Enchantment.DENSITY;
            int level = DENSITY.equals(path) ? 5 : 4;

            if (meta.getEnchantLevel(other) > 0) {
                meta.removeEnchant(other);
                changed = true;
            }

            if (meta.getEnchantLevel(wanted) != level) {
                meta.addEnchant(wanted, level, true);
                changed = true;
            }

            meta.getPersistentDataContainer().set(PATH_KEY, PersistentDataType.STRING, path);
            changed = true;
        }

        if (changed) {
            itemStack.setItemMeta(meta);
        }

        ItemUtil.applyKnightfallKills(itemStack, player);
    }

    public static boolean hasKnightfall(Player player) {
        if (player == null) {
            return false;
        }

        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (isKnightfall(itemStack)) {
                return true;
            }
        }

        return isKnightfall(player.getInventory().getItemInOffHand())
                || isKnightfall(player.getItemOnCursor());
    }

    public static void applyToAll(Player player) {
        if (player == null) {
            return;
        }

        for (ItemStack itemStack : player.getInventory().getContents()) {
            apply(player, itemStack);
        }

        apply(player, player.getInventory().getItemInOffHand());
        apply(player, player.getItemOnCursor());

        player.updateInventory();
    }
}
