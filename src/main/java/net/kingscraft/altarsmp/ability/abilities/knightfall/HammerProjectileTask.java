package net.kingscraft.altarsmp.ability.abilities.knightfall;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.util.TrueDamage;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;

public class HammerProjectileTask extends BukkitRunnable {

    public double distanceTravelled;

    public Location currentLocation;

    public boolean hit;

    public final Location origin;

    public final double maxDistance;

    public final Player thrower;

    public final ItemDisplay display;

    public final Vector direction;

    public final double speed;

    public final World world;

    public final boolean stunShield;

    public final int shieldStunTicks;

    public final double damage;

    public HammerProjectileTask(Location origin, double maxDistance, Player thrower, ItemDisplay display,
                                Vector direction, double speed, World world, boolean stunShield,
                                int shieldStunTicks, double damage) {
        this.origin = origin;
        this.maxDistance = maxDistance;
        this.thrower = thrower;
        this.display = display;
        this.direction = direction;
        this.speed = speed;
        this.world = world;
        this.stunShield = stunShield;
        this.shieldStunTicks = shieldStunTicks;
        this.damage = damage;
        this.distanceTravelled = 0.0D;
        this.currentLocation = origin.clone();
        this.hit = false;
    }

    @Override
    public void run() {
        if (distanceTravelled >= maxDistance || hit || !thrower.isOnline()) {
            display.remove();
            cancel();
            return;
        }

        direction.normalize();
        currentLocation.add(direction.clone().multiply(speed));
        distanceTravelled += speed;

        display.setTeleportDuration(2);
        display.teleport(currentLocation);
        display.setInterpolationDelay(0);
        display.setInterpolationDuration(2);

        Transformation transformation = display.getTransformation();
        transformation.getScale().set(1.0F, 1.0F, 1.0F);
        transformation.getLeftRotation().rotateZ((float) Math.toRadians(speed * 20.0D));
        display.setTransformation(transformation);

        world.spawnParticle(Particle.DUST, currentLocation, 3, 0.1D, 0.1D, 0.1D,
                new Particle.DustOptions(Color.BLACK, 1.0F));
        world.spawnParticle(Particle.ELECTRIC_SPARK, currentLocation, 3, 0.1D, 0.1D, 0.1D, 0.0D);

        for (Entity entity : world.getNearbyEntities(currentLocation, 1.0D, 1.0D, 1.0D)) {
            if (entity instanceof LivingEntity livingEntity && entity != thrower) {
                if (livingEntity instanceof Player player && stunShield) {
                    player.setCooldown(Material.SHIELD, shieldStunTicks);
                    player.clearActiveItem();
                    player.updateInventory();
                }

                hit = true;

                KnightfallKillCredit.mark(livingEntity, thrower);
                TrueDamage.apply(livingEntity, damage, thrower);

                world.spawnParticle(Particle.DUST, currentLocation, 100, 0.5D, 0.5D, 0.5D,
                        new Particle.DustOptions(Color.BLACK, 1.0F));
                world.spawnParticle(Particle.ELECTRIC_SPARK, currentLocation, 100, 1.0D, 1.0D, 1.0D, 0.0D);
                world.spawnParticle(Particle.END_ROD, currentLocation, 10, 0.5D, 0.5D, 0.0D);

                new ChainPullTask(livingEntity, thrower).runTaskTimer(AltarSMP.getInstance(), 0L, 1L);
                break;
            }
        }

        if (currentLocation.getBlock().getType().isSolid()) {
            cancel();
            display.remove();
        }
    }
}
