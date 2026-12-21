package mx.angelDL_.betterenchants.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Fired before a player's language is changed. */
public class BetterEnchantsLanguageChangeEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final String oldLanguage;
    private String newLanguage;
    private boolean cancelled;

    public BetterEnchantsLanguageChangeEvent(Player player, String oldLanguage, String newLanguage) {
        this.player = player;
        this.oldLanguage = oldLanguage;
        this.newLanguage = newLanguage;
    }

    public Player getPlayer() { return player; }
    public String getOldLanguage() { return oldLanguage; }
    public String getNewLanguage() { return newLanguage; }
    public void setNewLanguage(String newLanguage) { this.newLanguage = newLanguage; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
