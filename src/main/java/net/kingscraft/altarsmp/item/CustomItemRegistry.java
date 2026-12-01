package net.kingscraft.altarsmp.item;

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


    public static void create() {
        boneBlade = CustomItemBuilder.createBoneBlade();
        vulcanCrossbow = CustomItemBuilder.createVulcanCrossbow();
        nukeRemote = CustomItemBuilder.createNukeRemote();
        strikerBow = CustomItemBuilder.createStrikerBow();
        bloodlust = CustomItemBuilder.createBloodlust();
        crazyslots = CustomItemBuilder.createCrazySlots();
        hyperion = CustomItemBuilder.createHyperion();
        nightpiercer = CustomItemBuilder.createNightpiercer();
        pureBlade = CustomItemBuilder.createPureBlade();
        earthGauntlet = CustomItemBuilder.createEarthGauntlet();
        witheredBoneBlade = CustomItemBuilder.createWitheredBoneBlade();
        shadowBlade = CustomItemBuilder.createShadowBlade();
        cutlass = CustomItemBuilder.createCutlass();
        paladinAxe = CustomItemBuilder.createPaladinAxe();
        windweaver = CustomItemBuilder.createWindweaver();
        paleCannon = CustomItemBuilder.createPaleCannon();
        echo = CustomItemBuilder.createEcho();
        eclipse = CustomItemBuilder.createEclipse();
        frostScythe = CustomItemBuilder.createFrostScythe();
        illusionWand = CustomItemBuilder.createIllusionWand();
        knightfall = CustomItemBuilder.createKnightfall(null);

        wardenHeart = CustomItemBuilder.createWardenHeart();
        weaponHandle = CustomItemBuilder.createWeaponHandle();
        vulcanSkull = CustomItemBuilder.createVulcanSkull();
        illusionCore = CustomItemBuilder.createIllusionCore();
        hyperionShard = CustomItemBuilder.createHyperionShard();
        vampireShard = CustomItemBuilder.createVampireShard();
        paleShard = CustomItemBuilder.createPaleShard();
        chestplateShard = CustomItemBuilder.createChestplateShard();
        helmetShard = CustomItemBuilder.createHelmetShard();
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
    public static ItemStack getKnightfall() { return knightfall.clone(); }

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
