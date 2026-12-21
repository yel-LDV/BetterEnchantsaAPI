package mx.angelDL_.betterenchants.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

/** Informational event fired after the renderer reports an update from an API item-service operation. */
public class BetterEnchantsItemRefreshEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final ItemStack item;
    private final String reason;

    public BetterEnchantsItemRefreshEvent(Player player, ItemStack item, String reason) {
        this.player = player;
        this.item = item;
        this.reason = reason;
    }

    public Player getPlayer() { return player; }
    public ItemStack getItem() { return item; }
    /** Returns the operation: apply, remove, clear, applyBook, or refresh. */
    public String getReason() { return reason; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
