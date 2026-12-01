package net.kingscraft.altarsmp.ability.abilities.knightfall;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class GrapplePullTask extends BukkitRunnable {

    public int ticks;

    public final Player player;

    public final double maxTicks;

    public final Location hookLocation;

    public final int leapStrength;

    public final ItemStack chainItem;

    public final double pullStrength;

    public GrapplePullTask(Player player, double maxTicks, Location hookLocation, int leapStrength,
                           ItemStack chainItem, double pullStrength) {
        this.player = player;
        this.maxTicks = maxTicks;
        this.hookLocation = hookLocation;
        this.leapStrength = leapStrength;
        this.chainItem = chainItem;
        this.pullStrength = pullStrength;
        this.ticks = 0;
    }

    @Override
    public void run() {
        if (!player.isValid() || (double) ticks > maxTicks) {
            cancel();
            return;
        }

        if (hookLocation.getWorld() != player.getWorld()) {
            return;
        }

        if (hookLocation.distance(player.getLocation()) <= 2.0D || (player.isOnGround() && ticks <= 5)) {
            player.setVelocity(player.getVelocity().setY(leapStrength));
            player.getWorld().spawnParticle(Particle.DUST, player.getEyeLocation(), 10, 0.25D, 0.25D, 0.25D,
                    new Particle.DustOptions(Color.WHITE, 2.0F));
            cancel();
            return;
        }

        if (ticks % 2 == 0) {
            Location playerEye = player.getLocation().clone().add(0.0D, 1.6D, 0.0D);
            Vector toHook = hookLocation.toVector().subtract(playerEye.toVector());
            double distance = toHook.length();
            double step = 0.1D;
            Vector stepVector = toHook.normalize().multiply(step);
            int steps = (int) (distance / step);

            for (int index = 0; index <= steps; index++) {
                Location particleLocation = playerEye.clone().add(stepVector.clone().multiply(index));
                particleLocation.getWorld().spawnParticle(Particle.ITEM, particleLocation, 0,
                        0.0D, 0.0D, 0.0D, 0.0D, chainItem);
            }
        }

        Vector pullVector = hookLocation.toVector().subtract(player.getLocation().toVector()).normalize();
        player.setVelocity(pullVector.multiply(pullStrength));
        player.getWorld().playSound(player.getLocation(), Sound.BLOCK_CHAIN_PLACE, 2.0F, 0.9F);
        ticks++;
    }
}
