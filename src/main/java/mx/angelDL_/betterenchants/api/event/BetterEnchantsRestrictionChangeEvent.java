package mx.angelDL_.betterenchants.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Fired after one API integration changes its player-scoped enchantment restrictions. */
public final class BetterEnchantsRestrictionChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final String source;
    private final Set<String> previousEnchantIds;
    private final Set<String> currentEnchantIds;

    public BetterEnchantsRestrictionChangeEvent(Player player, String source,
                                                Set<String> previousEnchantIds,
                                                Set<String> currentEnchantIds) {
        this.player = player;
        this.source = source;
        this.previousEnchantIds = immutableCopy(previousEnchantIds);
        this.currentEnchantIds = immutableCopy(currentEnchantIds);
    }

    private static Set<String> immutableCopy(Set<String> values) {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(values));
    }

    public Player getPlayer() { return player; }
    public String getSource() { return source; }
    public Set<String> getPreviousEnchantIds() { return previousEnchantIds; }
    public Set<String> getCurrentEnchantIds() { return currentEnchantIds; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}