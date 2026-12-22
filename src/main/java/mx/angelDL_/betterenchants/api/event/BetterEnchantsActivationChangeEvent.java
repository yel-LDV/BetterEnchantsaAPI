package mx.angelDL_.betterenchants.api.event;

import mx.angelDL_.betterenchants.api.Enchant;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Fired after an enchantment's effective enabled state changes globally or for one player. */
public final class BetterEnchantsActivationChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final Enchant enchant;
    private final boolean previousEnabled;
    private final boolean enabled;
    private final String source;

    public BetterEnchantsActivationChangeEvent(Player player, Enchant enchant,
                                               boolean previousEnabled, boolean enabled, String source) {
        this.player = player;
        this.enchant = enchant;
        this.previousEnabled = previousEnabled;
        this.enabled = enabled;
        this.source = source;
    }

    /** Null for a global change; otherwise the player whose effective state changed. */
    public Player getPlayer() { return player; }
    public boolean isGlobalChange() { return player == null; }
    public Enchant getEnchant() { return enchant; }
    public boolean wasEnabled() { return previousEnabled; }
    public boolean isEnabled() { return enabled; }
    public String getSource() { return source; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}