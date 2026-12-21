package mx.angelDL_.betterenchants.api.event;

import mx.angelDL_.betterenchants.api.Enchant;
import mx.angelDL_.betterenchants.api.EnchantTrigger;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

import java.util.LinkedHashMap;
import java.util.Map;

/** Fired before an enchantment effect is executed. Cancel it to suppress the effect. */
public class BetterEnchantsTriggerEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final LivingEntity victim;
    private final ItemStack item;
    private final Enchant enchant;
    private final int tier;
    private final EnchantTrigger trigger;
    private final Map<String, Object> context = new LinkedHashMap<String, Object>();
    private boolean cancelled;

    public BetterEnchantsTriggerEvent(Player player, LivingEntity victim, ItemStack item,
                                      Enchant enchant, int tier, EnchantTrigger trigger) {
        this.player = player;
        this.victim = victim;
        this.item = item;
        this.enchant = enchant;
        this.tier = tier;
        this.trigger = trigger;
    }

    public Player getPlayer() { return player; }
    public LivingEntity getVictim() { return victim; }
    public ItemStack getItem() { return item; }
    public Enchant getEnchant() { return enchant; }
    public int getTier() { return tier; }
    public EnchantTrigger getTrigger() { return trigger; }
    public Map<String, Object> getContext() { return context; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
