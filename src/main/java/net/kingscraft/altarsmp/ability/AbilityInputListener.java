package net.kingscraft.altarsmp.ability;

import net.kingscraft.altarsmp.item.CustomItemRegistry;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;

public class AbilityInputListener implements Listener {

    private final AbilityRegistry registry;
    private final AbilityDispatcher dispatcher;

    public AbilityInputListener(AbilityRegistry registry, AbilityDispatcher dispatcher) {
        this.registry = registry;
        this.dispatcher = dispatcher;
    }

    @EventHandler
    public void onPlayerSwapHandItems(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();

        ItemStack item = player.getInventory().getItemInMainHand();

        if (!registry.isRegistered(item))
            return;

        Ability ability = player.isSneaking() ? registry.getSecondary(item) : registry.getPrimary(item);

        if (ability == null)
            return;

        // Holding an ability item: never let the vanilla hand-swap happen, even on cooldown or on a failed activation.
        event.setCancelled(true);

        if (player.isSneaking()) {
            dispatcher.activateSecondary(player, ability);
        } else {
            dispatcher.activatePrimary(player, ability);
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        ItemStack itemStack = CustomItemRegistry.getKnightfall(event.getPlayer());

        event.getPlayer().getInventory().setItemInMainHand(itemStack);
    }

}
