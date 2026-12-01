package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.ability.Ability;
import net.kingscraft.altarsmp.item.CustomItemRegistry;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;

public class KnightFallHammerThrowAbility implements Ability {

    private static final String NAME = "Hammer Throw";
    private static final int REQUIRED_KILLS = 10;

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public long getCooldown() {
        return AltarSMP.getInstance().getConfigManager().getInt("hammerThrowCooldown", 30);
    }

    @Override
    public boolean activate(Player player) {
        if (AltarSMP.getInstance().getKnightfallKillTracker().getKillCount(player) < REQUIRED_KILLS) {
            return false;
        }

        double maxDistance = AltarSMP.getInstance().getConfigManager().getDouble("hammerThrowMaxDistance", 100.0D);
        double damage = AltarSMP.getInstance().getConfigManager().getDouble("hammerThrowDamage", 6.0D);
        boolean stunShield = AltarSMP.getInstance().getConfigManager().getBoolean("hammerThrowStunShield", true);
        int stunTicks = AltarSMP.getInstance().getConfigManager().getInt("hammerThrowStunShieldDuration", 5) * 20;
        double speed = AltarSMP.getInstance().getConfigManager().getDouble("hammerThrowSpeed", 1.5D);

        Location origin = player.getEyeLocation();
        Vector direction = origin.getDirection().normalize().clone();
        World world = player.getWorld();

        ItemDisplay display = (ItemDisplay) world.spawnEntity(origin.clone().add(direction.clone().multiply(0.5D)), EntityType.ITEM_DISPLAY);
        display.setItemStack(CustomItemRegistry.getKnightfall(player));

        Transformation transformation = display.getTransformation();
        transformation.getScale().set(1.0F, 1.0F, 1.0F);
        transformation.getLeftRotation().rotateX((float) Math.toRadians(90.0D));
        display.setTransformation(transformation);

        world.playSound(player.getLocation(), Sound.BLOCK_CHAIN_BREAK, 1.0F, 0.1F);

        new HammerProjectileTask(origin, maxDistance, player, display, direction, speed, world, stunShield, stunTicks, damage).runTaskTimer(AltarSMP.getInstance(), 3L, 1L);

        return true;
    }
}
