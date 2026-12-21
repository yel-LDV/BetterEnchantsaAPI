package mx.angelDL_.betterenchants.api.event;

import mx.angelDL_.betterenchants.api.Enchant;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

/** Fired before an enchantment is written to an item. */
public class BetterEnchantsApplyEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final ItemStack item;
    private final Enchant enchant;
    private final int tier;
    private boolean cancelled;

    public BetterEnchantsApplyEvent(Player player, ItemStack item, Enchant enchant, int tier) {
        this.player = player;
        this.item = item;
        this.enchant = enchant;
        this.tier = tier;
    }

    public Player getPlayer() { return player; }
    public ItemStack getItem() { return item; }
    public Enchant getEnchant() { return enchant; }
    public int getTier() { return tier; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
