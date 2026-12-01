package net.kingscraft.altarsmp.util;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation;
import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.messages.SeasonOneMessages;
import net.kyori.adventure.key.Key;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class ItemUtil {
    private static final NamespacedKey ITEM_ID = new NamespacedKey(AltarSMP.getInstance(), "item_id");

    public static void setConsumableData(ItemStack itemStack, String configKey) {
        setConsumableData(itemStack, AltarSMP.getInstance().getConfigManager().getDouble(configKey, 3.0D));
    }

    public static void setConsumableData(ItemStack itemStack, double seconds) {
        setConsumableData(itemStack, seconds, "");
    }

    public static void setConsumableData(ItemStack itemStack, double seconds, String soundKey) {
        itemStack.setData(DataComponentTypes.CONSUMABLE, Consumable.consumable().consumeSeconds((float) seconds)
                .animation(ItemUseAnimation.TRIDENT).hasConsumeParticles(false).sound(Key.key(soundKey)));
    }

    public static void setCustomModelData(ItemMeta itemMeta, int value) {
        CustomModelDataComponent component = itemMeta.getCustomModelDataComponent();
        component.setFloats(List.of((float) value));
        itemMeta.setCustomModelDataComponent(component);
    }

    public static void applyKnightfallDisplay(ItemMeta itemMeta, int kills) {
        if (itemMeta == null) {
            return;
        }
        if (kills >= 10) {
            setCustomModelData(itemMeta, 3);
        } else if (kills >= 4) {
            setCustomModelData(itemMeta, 2);
        } else {
            setCustomModelData(itemMeta, 1);
        }
    }

    public static ItemStack applyKnightfallKills(ItemStack itemStack, Player player) {
        if (itemStack == null) {
            return null;
        }

        int kills = player == null
                ? 0
                : AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player);

        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return itemStack;
        }

        applyKnightfallDisplay(meta, kills);
        meta.lore(SeasonOneMessages.getKnightfallLore(kills));
        itemStack.setItemMeta(meta);

        return itemStack;
    }

    public static void refreshKnightfallItems(Player player) {
        if (player == null) {
            return;
        }

        for (ItemStack stack : player.getInventory().getContents()) {
            refreshKnightfallStack(stack, player);
        }

        refreshKnightfallStack(player.getInventory().getItemInOffHand(), player);
        refreshKnightfallStack(player.getItemOnCursor(), player);

        player.updateInventory();
    }

    private static void refreshKnightfallStack(ItemStack stack, Player player) {
        if (stack == null || !"knightfall".equals(getItemId(stack))) {
            return;
        }

        applyKnightfallKills(stack, player);
    }

    public static void applyCustomPdc(ItemStack itemStack, String itemId) {
        ItemMeta meta = itemStack.getItemMeta();

        meta.getPersistentDataContainer().set(ITEM_ID, PersistentDataType.STRING, itemId);

        itemStack.setItemMeta(meta);
    }

    public static String getItemId(ItemStack itemStack) {
        if (itemStack == null || !itemStack.hasItemMeta())
            return null;

        return itemStack.getItemMeta().getPersistentDataContainer().get(ITEM_ID, PersistentDataType.STRING);
    }
}
