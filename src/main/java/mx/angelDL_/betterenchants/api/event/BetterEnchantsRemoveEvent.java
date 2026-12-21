package mx.angelDL_.betterenchants.api.event;

import mx.angelDL_.betterenchants.api.Enchant;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

/** Fired before an enchantment is removed from an item; player is null for API calls without a player. */
public class BetterEnchantsRemoveEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final ItemStack item;
    private final Enchant enchant;
    private boolean cancelled;

    public BetterEnchantsRemoveEvent(Player player, ItemStack item, Enchant enchant) {
        this.player = player;
        this.item = item;
        this.enchant = enchant;
    }

    public Player getPlayer() { return player; }
    public ItemStack getItem() { return item; }
    public Enchant getEnchant() { return enchant; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
