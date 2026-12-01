package net.kingscraft.altarsmp.util;

import net.kingscraft.altarsmp.AltarSMP;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

public final class TrueDamage {

    private static final String TRUE_DAMAGE_ENABLED_KEY = "general.true-damage";

    private TrueDamage() {
    }

    public static void apply(LivingEntity target, double damage, Player source) {
        apply(target, damage, source, false);
    }

    public static void apply(LivingEntity target, double damage, Player source, boolean ignoreBlocking) {
        int initialHealth = (int) target.getHealth();

        if (source.getGameMode() == GameMode.SPECTATOR) {
            return;
        }

        if (target instanceof Player targetPlayer) {
            if (!ignoreBlocking && targetPlayer.isBlocking()) {
                return;
            }

            if (targetPlayer.getGameMode() == GameMode.SPECTATOR
                    || targetPlayer.getGameMode() == GameMode.CREATIVE) {
                return;
            }

            if (!isTrueDamageEnabled()) {
                targetPlayer.damage(damage);
                return;
            }

            Material mainHand = targetPlayer.getInventory().getItemInMainHand().getType();
            Material offHand = targetPlayer.getInventory().getItemInOffHand().getType();

            if (mainHand == Material.TOTEM_OF_UNDYING || offHand == Material.TOTEM_OF_UNDYING) {
                if (initialHealth <= damage) {
                    targetPlayer.damage(200.0D);
                } else {
                    damageDirect(targetPlayer, damage);
                }
            } else {
                damageDirect(targetPlayer, damage);
            }

            return;
        }

        damageDirect(target, damage);
    }

    public static void damageDirect(LivingEntity target, double damage) {
        double absorption = 0.0D;

        if (target.hasPotionEffect(PotionEffectType.ABSORPTION)) {
            absorption = target.getAbsorptionAmount();
            target.setAbsorptionAmount(Math.max(absorption - damage, 0.0D));
            damage = Math.max(damage - absorption, 0.0D);
        }

        Sound sound = target.getHurtSound();
        if (sound != null) {
            target.getWorld().playSound(target.getLocation(), sound, 1.0F, 1.0F);
        }

        target.setHealth(Math.max(target.getHealth() - damage, 0.0D));
        target.playHurtAnimation(0.0F);
    }

    private static boolean isTrueDamageEnabled() {
        return AltarSMP.getInstance().getConfigManager().getBoolean(TRUE_DAMAGE_ENABLED_KEY, true);
    }
}
