package net.kingscraft.altarsmp.ability.abilities.knightfall;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class ChainPullTask extends BukkitRunnable {

    public int ticks;

    public final LivingEntity victim;

    public final Player puller;

    private final ItemStack chainItem;

    public ChainPullTask(LivingEntity victim, Player puller) {
        this.victim = victim;
        this.puller = puller;
        this.ticks = 0;
        this.chainItem = new ItemStack(Material.IRON_CHAIN);
    }

    @Override
    public void run() {
        if (ticks < 20) {
            if (!victim.isValid()) {
                cancel();
                return;
            }

            if (!puller.isOnline()) {
                cancel();
                return;
            }

            if (puller.getWorld() != victim.getWorld()) {
                return;
            }

            if (puller.getLocation().distance(victim.getLocation()) <= 2.0D) {
                victim.setVelocity(new Vector(0, 0, 0));
                cancel();
                return;
            }

            Location victimEyes = victim.getLocation().clone().add(0.0D, 1.0D, 0.0D);
            Location pullerEyes = puller.getLocation().clone().add(0.0D, 1.0D, 0.0D);
            Vector towardPuller = pullerEyes.toVector().subtract(victimEyes.toVector());

            double distance = towardPuller.length();
            Vector stepVector = towardPuller.normalize().multiply(1);

            if (ticks % 2 == 0) {
                for (double travelled = 0.0D; travelled < distance; travelled += 0.1D) {
                    Location particleLocation = victimEyes.clone().add(stepVector.clone().multiply(travelled));
                    particleLocation.getWorld().spawnParticle(Particle.ITEM, particleLocation, 0,
                            0.0D, 0.0D, 0.0D, 0.0D, chainItem);
                }
            }

            Vector pullVector = puller.getLocation().toVector().subtract(victim.getLocation().toVector()).normalize();
            victim.setVelocity(pullVector.multiply(1.5D));
            ticks++;
            return;
        }

        cancel();
    }
}
