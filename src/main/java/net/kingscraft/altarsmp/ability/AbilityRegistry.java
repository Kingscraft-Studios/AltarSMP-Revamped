package net.kingscraft.altarsmp.ability;

import net.kingscraft.altarsmp.AltarSMP;
import net.kingscraft.altarsmp.util.ItemUtil;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class AbilityRegistry {
    private final Map<String, AbilityPair> abilities = new HashMap<>();
    private final Set<Listener> registeredListeners =
            Collections.newSetFromMap(new IdentityHashMap<>());

    public void register(String itemId, Ability primary, Ability secondary) {
        Objects.requireNonNull(itemId, "itemId");

        if (primary == null && secondary == null)
            throw new IllegalArgumentException("At least one ability must be registered.");

        if (abilities.containsKey(itemId))
            throw new IllegalArgumentException("Abilities already registered for the item: " + itemId);

        abilities.put(itemId, new AbilityPair(primary, secondary));

        registerAbilityListener(primary);
        registerAbilityListener(secondary);
    }

    private void registerAbilityListener(Ability ability) {
        if (!(ability instanceof AbilityListenerProvider provider)) {
            return;
        }

        Listener listener = provider.getListener();
        if (listener == null || !registeredListeners.add(listener)) {
            return;
        }

        AltarSMP plugin = AltarSMP.getInstance();
        plugin.getServer().getPluginManager().registerEvents(listener, plugin);
    }

    public Ability getPrimary(ItemStack item) {
        AbilityPair pair = getAbilityPair(item);
        return pair == null ? null : pair.primary();
    }

    public Ability getSecondary(ItemStack item) {
        AbilityPair pair = getAbilityPair(item);
        return pair == null ? null : pair.secondary();
    }

    public boolean isRegistered(ItemStack item) {
        String itemId = ItemUtil.getItemId(item);
        return itemId != null && abilities.containsKey(itemId);
    }

    private AbilityPair getAbilityPair(ItemStack item) {
        String itemId = ItemUtil.getItemId(item);

        if (itemId == null) {
            return null;
        }

        return abilities.get(itemId);
    }

    private record AbilityPair(Ability primary, Ability secondary) {}
}
