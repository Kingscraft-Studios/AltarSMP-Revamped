package net.kingscraft.altarsmp.item;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.messages.SeasonOneMessages;
import net.kingscraft.altarsmp.util.ColorUtil;
import net.kingscraft.altarsmp.util.ItemUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.joml.Math;

import java.util.List;

public class CustomItemBuilder {
    // TODO: Fix this Config Path
    private static final int quickChargeLevel = AltarSMP.getInstance().getConfigManager().getInt("preEnchantedVulcanQuickchargeLevel", 1);

    public static ItemStack createBoneBlade() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(ColorUtil.gradientBold("Bone Blade",
                TextColor.color(0xeac492), TextColor.color(0xeed7b0), TextColor.color(0xf1e6ca),
                TextColor.color(0xf4f0e0), TextColor.color(0xf7f5f4), TextColor.color(0xf6efdf),
                TextColor.color(0xf5e5c6), TextColor.color(0xf4dcb4), TextColor.color(0xf3d4a9),
                TextColor.color(0xf3d9a7)));
        itemMeta.lore(SeasonOneMessages.BONE_BLADE);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        ItemUtil.setCustomModelData(itemMeta, 1);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "bone"));
        itemMeta.setUnbreakable(true);
        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    public static ItemStack createVulcanCrossbow() {
        ItemStack itemStack = new ItemStack(Material.CROSSBOW);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(ColorUtil.gradientBold("Vulcan's Crossbow",
                TextColor.color(0xff4500), TextColor.color(0xff5a17), TextColor.color(0xff6e2f),
                TextColor.color(0xff8144), TextColor.color(0xff9257), TextColor.color(0xffa068),
                TextColor.color(0xffab6f), TextColor.color(0xffb067), TextColor.color(0xffa462),
                TextColor.color(0xff9257), TextColor.color(0xff8144), TextColor.color(0xff6e2f),
                TextColor.color(0xff5a17), TextColor.color(0xff4500), TextColor.color(0xff4500),
                TextColor.color(0xff4500), TextColor.color(0xff4500)));
        itemMeta.addEnchant(Enchantment.QUICK_CHARGE, quickChargeLevel, true);
        ItemUtil.setCustomModelData(itemMeta, 1);
        itemMeta.setUnbreakable(true);
        itemMeta.lore(SeasonOneMessages.VULCAN_CROSSBOW);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "vulcan"));
        itemStack.setItemMeta(itemMeta);

        return itemStack;
    }

    public static ItemStack createNukeRemote() {
        ItemStack itemStack = new ItemStack(Material.CLAY_BALL);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Nuke Remote", NamedTextColor.RED, TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 12);
        itemMeta.setUnbreakable(true);
        itemMeta.lore(SeasonOneMessages.NUKE_REMOTE);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createStrikerBow() {
        ItemStack itemStack = new ItemStack(Material.BOW);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Striker Bow", NamedTextColor.RED, TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 1);
        itemMeta.setUnbreakable(true);
        itemMeta.addEnchant(Enchantment.POWER, 5, true);
        itemMeta.lore(SeasonOneMessages.STRIKER);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createBloodlust() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
        ItemUtil.setCustomModelData(itemMeta, 3);
        itemMeta.displayName(ColorUtil.gradientBold("Bloodlust",
                TextColor.color(0x8b0000), TextColor.color(0x9e0000), TextColor.color(0xb10000),
                TextColor.color(0xc40000), TextColor.color(0xd70000), TextColor.color(0xea0000),
                TextColor.color(0xf50000), TextColor.color(0xff0000), TextColor.color(0xd20000)));
        itemMeta.lore(SeasonOneMessages.BLOODLUST);
        itemMeta.setUnbreakable(true);
        itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createFrostScythe() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);

        // TODO: Fix this Config Path
        if (AltarSMP.getInstance().getConfigManager().getBoolean("holdForThrowFrostScythe", true))
            ItemUtil.setConsumableData(itemStack, "frostScytheChargeDuration");

        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 4);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.gradientBold("Frost Scythe",
                TextColor.color(0xbfffff), TextColor.color(0xc9ffff), TextColor.color(0xd3ffff),
                TextColor.color(0xddffff), TextColor.color(0xe7ffff), TextColor.color(0xf1ffff),
                TextColor.color(0xffffff), TextColor.color(0xf1ffff), TextColor.color(0xe7ffff),
                TextColor.color(0xddffff), TextColor.color(0xd3ffff), TextColor.color(0xc9ffff)));
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.lore(SeasonOneMessages.FROST_SCYTHE);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "frost"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createIllusionWand() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemUtil.setConsumableData(itemStack, java.lang.Math.max(1, AltarSMP.getInstance().getConfigManager().getInt("illusion.charge-duration", 2)), "minecraft:entity.illusioner.mirror_move");
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(ColorUtil.gradientBold("Wand of Illusion",
                TextColor.color(0x872BA8), TextColor.color(0x932EAB), TextColor.color(0x9E31AE),
                TextColor.color(0xA934B1), TextColor.color(0xB237B4), TextColor.color(0xBC3AB7),
                TextColor.color(0xC138B6), TextColor.color(0xB73AC0), TextColor.color(0xAC3CC9),
                TextColor.color(0xA03FCF), TextColor.color(0x943FCC), TextColor.color(0x883FC9),
                TextColor.color(0x7D3FCA), TextColor.color(0x803CC6), TextColor.color(0x8539C2),
                TextColor.color(0x993CBE)));
        itemMeta.lore(SeasonOneMessages.ILLUSION_WAND);
        ItemUtil.setCustomModelData(itemMeta, 2);
        itemMeta.setUnbreakable(true);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "purple"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createCrazySlots() {
        ItemStack itemStack = new ItemStack(Material.CLAY_BALL);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 4);
        itemMeta.setMaxStackSize(1);
        itemMeta.displayName(Component.text("Crazy Slots", NamedTextColor.GOLD, TextDecoration.BOLD));
        itemMeta.setUnbreakable(true);
        itemMeta.lore(SeasonOneMessages.CRAZY_SLOTS);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createHyperion() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setUnbreakable(true);
        ItemUtil.setCustomModelData(itemMeta, 6);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
        itemMeta.lore(SeasonOneMessages.HYPERION);
        itemMeta.displayName(ColorUtil.gradientBold("Hyperion",
                NamedTextColor.WHITE, NamedTextColor.YELLOW, NamedTextColor.GOLD,
                TextColor.color(0xE27B41), TextColor.color(0xE27B41), NamedTextColor.GOLD,
                NamedTextColor.YELLOW, NamedTextColor.WHITE));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createNightpiercer() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.lore(SeasonOneMessages.NIGHTPIERCER);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        ItemUtil.setCustomModelData(itemMeta, 5);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.gradientBold("Nightpiercer",
                TextColor.color(0x55131d), TextColor.color(0x5d1823), TextColor.color(0x652029),
                TextColor.color(0x6d2830), TextColor.color(0x753037), TextColor.color(0x7d383e),
                TextColor.color(0x86333d), TextColor.color(0x7d383e), TextColor.color(0x753037),
                TextColor.color(0x6d2830), TextColor.color(0x652029), TextColor.color(0x5d1823)));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createPureBlade() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.lore(SeasonOneMessages.PURE_BLADE);
        itemMeta.setUnbreakable(true);
        ItemUtil.setCustomModelData(itemMeta, 7);
        itemMeta.displayName(Component.text("Pure Blade", NamedTextColor.WHITE, TextDecoration.BOLD));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "pure"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createEarthGauntlet() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.lore(SeasonOneMessages.EARTH_GAUNTLET);
        ItemUtil.setCustomModelData(itemMeta, 8);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.translateColors("&#FACA8C&lE&#FBD39F&la&#FCDCB2&lr&#FDE5C6&lt&#FDEDD9&lh &#FFFFFF&lG&#FEF7EF&la&#FEF0DE&lu&#FDE8CE&ln&#FCE1BD&lt&#FBD9AD&ll&#FBD29C&le&#FACA8C&lt"));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "earth"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createWitheredBoneBlade() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.lore(SeasonOneMessages.WITHERED_BONE);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        ItemUtil.setCustomModelData(itemMeta, 9);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.translateColors("&#424242&lW&#424242&li&#424242&lt&#424242&lh&#4C4C4C&le&#555555&lr&#5F5F5F&le&#686868&ld &#7C7C7C&lB&#858585&lo&#8F8F8F&ln&#989898&le &#ACACAC&lB&#B5B5B5&ll&#BFBFBF&la&#C8C8C8&ld&#D2D2D2&le"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createShadowBlade() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.lore(SeasonOneMessages.SHADOW_BLADE);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        ItemUtil.setCustomModelData(itemMeta, 10);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.gradientBold("ѕʜᴀᴅᴏᴡ ʙʟᴀᴅᴇ",
                TextColor.color(0x1a1a1a), TextColor.color(0x242424), TextColor.color(0x2e2e2e),
                TextColor.color(0x383838), TextColor.color(0x424242), TextColor.color(0x4c4c4c),
                TextColor.color(0x4c4c4c), TextColor.color(0x565656), TextColor.color(0x606060),
                TextColor.color(0x6a6a6a), TextColor.color(0x747474), TextColor.color(0x888888)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createCutlass() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.lore(SeasonOneMessages.CUTLASS);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        ItemUtil.setCustomModelData(itemMeta, 11);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.translateColors("&#65CFF5&lC&#98DFF8&lu&#CCEFFC&lt&#FFFFFF&ll&#CCEFFC&la&#98DFF8&ls&#65CFF5&ls"));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "frost"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createPaladinAxe() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_AXE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.lore(SeasonOneMessages.PALADIN_AXE);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.EFFICIENCY, 5, true);
        ItemUtil.setCustomModelData(itemMeta, 2);
        itemMeta.setUnbreakable(true);
        itemMeta.displayName(ColorUtil.translateColors("&#EEB215&lP&#F0BA2C&la&#F1C144&ll&#F3C95B&la&#F5D173&ld&#F7D98A&li&#F8E0A1&ln&#FAE8B9&l'&#FCF0D0&ls &#FFFFFF&lB&#FDF6E5&la&#FBEECB&lt&#F9E5B1&lt&#F7DD97&ll&#F6D47D&le &#F2C349&lA&#F0BB2F&lx&#EEB215&le"));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createWindweaver() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(ColorUtil.gradientBold("ᴡɪɴᴅᴡᴇᴀᴠᴇʀ",
                TextColor.color(0x78C5C0), TextColor.color(0x90CFCA), TextColor.color(0xA9D8D5),
                TextColor.color(0xC1E2DF), TextColor.color(0xDAEBEA), TextColor.color(0xF2F5F4),
                TextColor.color(0xD4E9E7), TextColor.color(0xB5DDDA), TextColor.color(0x97D1CD),
                TextColor.color(0x78C5C0)));
        ItemUtil.setCustomModelData(itemMeta, 12);
        itemMeta.lore(SeasonOneMessages.WINDWEAVER);
        itemMeta.setUnbreakable(true);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "pure"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createPaleCannon() {
        ItemStack itemStack = new ItemStack(Material.CROSSBOW);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(ColorUtil.gradientBold("Pale Cannon",
                TextColor.color(0x9A9999), TextColor.color(0xA4928A), TextColor.color(0xAE8A7B),
                TextColor.color(0xB8836C), TextColor.color(0xB8836C), TextColor.color(0xCC744E),
                TextColor.color(0xC27B5D), TextColor.color(0xB8836C), TextColor.color(0xAE8A7B),
                TextColor.color(0xA4928A), TextColor.color(0x9A9999)));
        ItemUtil.setCustomModelData(itemMeta, 2);
        itemMeta.lore(SeasonOneMessages.PALE_CANNON);
        itemMeta.setUnbreakable(true);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemMeta.addEnchant(Enchantment.QUICK_CHARGE, 3, true);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createEcho() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Echo", TextColor.color(0x00A9A8), TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 13);
        itemMeta.lore(SeasonOneMessages.ECHO);
        itemMeta.setUnbreakable(true);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "ancient"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createEclipse() {
        ItemStack itemStack = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Eclipse", NamedTextColor.WHITE, TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 14);
        itemMeta.lore(SeasonOneMessages.ECLIPSE);
        itemMeta.setUnbreakable(true);
        itemMeta.addEnchant(Enchantment.SHARPNESS, Math.clamp(AltarSMP.getInstance().getConfigManager().getInt("general.sharpness", 5), 1, 255), true);
        itemMeta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
        itemMeta.addEnchant(Enchantment.LOOTING, 3, true);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "pure"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createKnightfall(Player player) {
        ItemStack itemStack = new ItemStack(Material.MACE);
        ItemMeta meta = itemStack.getItemMeta();

        int kills = 0;

        if (player != null) {
            kills = AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player);
        }

        ItemUtil.applyKnightfallDisplay(meta, kills);
        meta.lore(SeasonOneMessages.getKnightfallLore(kills));

        meta.displayName(Component.text("Knightfall", NamedTextColor.WHITE, TextDecoration.BOLD));
        meta.setUnbreakable(true);
        meta.setTooltipStyle(new NamespacedKey("minecraft", "pure"));
        meta.getPersistentDataContainer().set(new NamespacedKey("altarsmp", "knightfall"), PersistentDataType.BOOLEAN, true);

        itemStack.setItemMeta(meta);
        //TODO: Fix ME!
//        KnightfallEnchantments.apply(player, itemStack);

        return itemStack;
    }

    public static ItemStack createWardenHeart() {
        ItemStack itemStack = new ItemStack(Material.PAPER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 5);
        itemMeta.displayName(ColorUtil.gradientBold("Warden's Heart",
                TextColor.color(0x009999), TextColor.color(0x00a3a3), TextColor.color(0x00adad),
                TextColor.color(0x00b7b7), TextColor.color(0x00c1c1), TextColor.color(0x00cbcb),
                TextColor.color(0x00d5d5), TextColor.color(0x22cccc), TextColor.color(0x00c5c5),
                TextColor.color(0x00b5b5), TextColor.color(0x00a7a7), TextColor.color(0x009f9f),
                TextColor.color(0x009797), TextColor.color(0x008f8f)));
        itemMeta.addEnchant(Enchantment.MENDING, 1, true);
        itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "ancient"));
        itemMeta.lore(List.of(Component.text("Used to forge Mythical Weapons", NamedTextColor.GRAY)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createWeaponHandle() {
        ItemStack itemStack = new ItemStack(Material.PAPER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 9);
        itemMeta.displayName(Component.text("Weapon Handle", NamedTextColor.RED));
        itemMeta.lore(SeasonOneMessages.WEAPON_HANDLE);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createVulcanSkull() {
        ItemStack itemStack = new ItemStack(Material.CLAY_BALL);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 3);
        itemMeta.displayName(Component.text("Vulcan's Skull", NamedTextColor.RED));
        itemMeta.lore(SeasonOneMessages.VULCANS_SKULL);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "vulcan"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createIllusionCore() {
        ItemStack itemStack = new ItemStack(Material.CLAY_BALL);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 1);
        itemMeta.displayName(Component.text("Illusion Core", NamedTextColor.LIGHT_PURPLE));
        itemMeta.lore(SeasonOneMessages.ILLUSION_CORE);
        itemMeta.addEnchant(Enchantment.MENDING, 1, true);
        itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "purple"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createHyperionShard() {
        ItemStack itemStack = new ItemStack(Material.PAPER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Hyperion Shard", NamedTextColor.GOLD, TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 3);
        itemMeta.lore(List.of(Component.text("Used to forge the Hyperion", NamedTextColor.GRAY)));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createVampireShard() {
        ItemStack itemStack = new ItemStack(Material.PAPER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Vampire Shard", NamedTextColor.DARK_RED, TextDecoration.BOLD));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "red"));
        itemMeta.lore(List.of(Component.text("Used to forge Nightpiercer", NamedTextColor.GRAY)));
        ItemUtil.setCustomModelData(itemMeta, 1);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createPaleShard() {
        ItemStack itemStack = new ItemStack(Material.PAPER);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Pale Shard", NamedTextColor.GRAY, TextDecoration.BOLD));
        ItemUtil.setCustomModelData(itemMeta, 2);
        itemMeta.lore(List.of(Component.text("Used to forge the Pale Cannon", NamedTextColor.GRAY)));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "pure"));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createChestplateShard() {
        ItemStack itemStack = new ItemStack(Material.AMETHYST_SHARD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 66);
        itemMeta.displayName(Component.text("Chestplate Shard", TextColor.color(0xB06736), TextDecoration.BOLD));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemMeta.lore(List.of(Component.text("Used to forge the Copper Chestplate", NamedTextColor.GRAY)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public static ItemStack createHelmetShard() {
        ItemStack itemStack = new ItemStack(Material.AMETHYST_SHARD);
        ItemMeta itemMeta = itemStack.getItemMeta();
        ItemUtil.setCustomModelData(itemMeta, 67);
        itemMeta.displayName(Component.text("Helmet Shard", TextColor.color(0xB06736), TextDecoration.BOLD));
        itemMeta.setTooltipStyle(new NamespacedKey("minecraft", "gold"));
        itemMeta.lore(List.of(Component.text("Used to forge the Copper Helmet", NamedTextColor.GRAY)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}
