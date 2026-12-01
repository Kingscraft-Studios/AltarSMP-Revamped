package net.kingscraft.altarsmp.item;

import net.kingscraft.altarsmp.util.ItemUtil;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CustomItemRegistry {
    private static ItemStack boneBlade;
    private static ItemStack vulcanCrossbow;
    private static ItemStack nukeRemote;
    private static ItemStack strikerBow;
    private static ItemStack bloodlust;
    private static ItemStack crazyslots;
    private static ItemStack hyperion;
    private static ItemStack nightpiercer;
    private static ItemStack pureBlade;
    private static ItemStack earthGauntlet;
    private static ItemStack witheredBoneBlade;
    private static ItemStack shadowBlade;
    private static ItemStack cutlass;
    private static ItemStack paladinAxe;
    private static ItemStack windweaver;
    private static ItemStack paleCannon;
    private static ItemStack echo;
    private static ItemStack eclipse;
    private static ItemStack frostScythe;
    private static ItemStack illusionWand;
    private static ItemStack knightfall;
//    private static ItemStack contagionSignal;
//
//    private static ItemStack copperHelmet;
//    private static ItemStack copperChestplate;
//    private static ItemStack copperLeggings;
//    private static ItemStack copperBoots;
//    private static ItemStack copperPickaxe;
//
    private static ItemStack wardenHeart;
    private static ItemStack weaponHandle;
    private static ItemStack vulcanSkull;
    private static ItemStack illusionCore;
    private static ItemStack hyperionShard;
    private static ItemStack vampireShard;
    private static ItemStack paleShard;
    private static ItemStack chestplateShard;
    private static ItemStack helmetShard;
//
//    private static ItemStack tidebreaker;
//    private static ItemStack ancientBlade;
//    private static ItemStack witherSymbiote;
//    private static ItemStack omen;
//    private static ItemStack dragonrend;


    // TODO: Move these CustomPDC to the Builder Method instead
    public static void create() {
        boneBlade = CustomItemBuilder.createBoneBlade();
        ItemUtil.applyCustomPdc(boneBlade, "boneblade");
        vulcanCrossbow = CustomItemBuilder.createVulcanCrossbow();
        ItemUtil.applyCustomPdc(vulcanCrossbow, "vulcan_crossbow");
        nukeRemote = CustomItemBuilder.createNukeRemote();
        ItemUtil.applyCustomPdc(nukeRemote, "nuke_remote");
        strikerBow = CustomItemBuilder.createStrikerBow();
        ItemUtil.applyCustomPdc(strikerBow, "striker_bow");
        bloodlust = CustomItemBuilder.createBloodlust();
        ItemUtil.applyCustomPdc(bloodlust, "bloodlust");
        crazyslots = CustomItemBuilder.createCrazySlots();
        ItemUtil.applyCustomPdc(crazyslots, "crazy_slots");
        hyperion = CustomItemBuilder.createHyperion();
        ItemUtil.applyCustomPdc(hyperion, "hyperion");
        nightpiercer = CustomItemBuilder.createNightpiercer();
        ItemUtil.applyCustomPdc(nightpiercer, "night_piercer");
        pureBlade = CustomItemBuilder.createPureBlade();
        ItemUtil.applyCustomPdc(pureBlade, "pureblade");
        earthGauntlet = CustomItemBuilder.createEarthGauntlet();
        ItemUtil.applyCustomPdc(earthGauntlet, "earth_gauntlet");
        witheredBoneBlade = CustomItemBuilder.createWitheredBoneBlade();
        ItemUtil.applyCustomPdc(witheredBoneBlade, "withered_boneblade");
        shadowBlade = CustomItemBuilder.createShadowBlade();
        ItemUtil.applyCustomPdc(shadowBlade, "shadowblade");
        cutlass = CustomItemBuilder.createCutlass();
        ItemUtil.applyCustomPdc(cutlass, "cutlass");
        paladinAxe = CustomItemBuilder.createPaladinAxe();
        ItemUtil.applyCustomPdc(paladinAxe, "paladin_axe");
        windweaver = CustomItemBuilder.createWindweaver();
        ItemUtil.applyCustomPdc(windweaver, "wind_weaver");
        paleCannon = CustomItemBuilder.createPaleCannon();
        ItemUtil.applyCustomPdc(paleCannon, "pale_cannon");
        echo = CustomItemBuilder.createEcho();
        ItemUtil.applyCustomPdc(echo, "echo");
        eclipse = CustomItemBuilder.createEclipse();
        ItemUtil.applyCustomPdc(eclipse, "eclipse");
        frostScythe = CustomItemBuilder.createFrostScythe();
        ItemUtil.applyCustomPdc(frostScythe, "frost_scythe");
        illusionWand = CustomItemBuilder.createIllusionWand();
        ItemUtil.applyCustomPdc(illusionWand, "illusion_wand");
        knightfall = CustomItemBuilder.createKnightfall(null);
        ItemUtil.applyCustomPdc(knightfall, "knightfall");

        wardenHeart = CustomItemBuilder.createWardenHeart();
        ItemUtil.applyCustomPdc(wardenHeart, "warden_heart");
        weaponHandle = CustomItemBuilder.createWeaponHandle();
        ItemUtil.applyCustomPdc(weaponHandle, "weapon_handle");
        vulcanSkull = CustomItemBuilder.createVulcanSkull();
        ItemUtil.applyCustomPdc(vulcanSkull, "vulcan_skull");
        illusionCore = CustomItemBuilder.createIllusionCore();
        ItemUtil.applyCustomPdc(illusionCore, "illusion_core");
        hyperionShard = CustomItemBuilder.createHyperionShard();
        ItemUtil.applyCustomPdc(hyperionShard, "hyperion_shard");
        vampireShard = CustomItemBuilder.createVampireShard();
        ItemUtil.applyCustomPdc(vampireShard, "vampire_shard");
        paleShard = CustomItemBuilder.createPaleShard();
        ItemUtil.applyCustomPdc(paleShard, "pale_shard");
        chestplateShard = CustomItemBuilder.createChestplateShard();
        ItemUtil.applyCustomPdc(chestplateShard, "chestplate_shard");
        helmetShard = CustomItemBuilder.createHelmetShard();
        ItemUtil.applyCustomPdc(helmetShard, "helmet_shard");
    }

    public static ItemStack getBoneBlade() { return boneBlade.clone(); }
    public static ItemStack getVulcanCrossbow() { return vulcanCrossbow.clone(); }
    public static ItemStack getNukeRemote() { return nukeRemote.clone(); }
    public static ItemStack getStrikerBow() { return strikerBow.clone(); }
    public static ItemStack getBloodlust() { return bloodlust.clone(); }
    public static ItemStack getCrazyslots() { return crazyslots.clone(); }
    public static ItemStack getHyperion() { return hyperion.clone(); }
    public static ItemStack getNightpiercer() { return nightpiercer.clone(); }
    public static ItemStack getPureBlade() { return pureBlade.clone(); }
    public static ItemStack getEarthGauntlet() { return earthGauntlet.clone(); }
    public static ItemStack getWitheredBoneBlade() { return witheredBoneBlade.clone(); }
    public static ItemStack getShadowBlade() { return shadowBlade.clone(); }
    public static ItemStack getCutlass() { return cutlass.clone(); }
    public static ItemStack getPaladinAxe() { return paladinAxe.clone(); }
    public static ItemStack getWindweaver() { return windweaver.clone(); }
    public static ItemStack getPaleCannon() { return paleCannon.clone(); }
    public static ItemStack getEcho() { return echo.clone(); }
    public static ItemStack getEclipse() { return eclipse.clone(); }
    public static ItemStack getFrostScythe() { return frostScythe.clone(); }
    public static ItemStack getIllusionWand() { return illusionWand.clone(); }
    public static ItemStack getKnightfall(Player player) {
        return ItemUtil.applyKnightfallKills(knightfall.clone(), player);
    }

    public static ItemStack getWardenHeart() { return wardenHeart.clone(); }
    public static ItemStack getWeaponHandle() { return weaponHandle.clone(); }
    public static ItemStack getVulcanSkull() { return vulcanSkull.clone(); }
    public static ItemStack getIllusionCore() { return illusionCore.clone(); }
    public static ItemStack getHyperionShard() { return hyperionShard.clone(); }
    public static ItemStack getVampireShard() { return vampireShard.clone(); }
    public static ItemStack getPaleShard() { return paleShard.clone(); }
    public static ItemStack getChestplateShard() { return chestplateShard.clone(); }
    public static ItemStack getHelmetShard() { return helmetShard.clone(); }
}
