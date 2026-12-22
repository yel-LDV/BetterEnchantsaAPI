package mx.angelDL_.betterenchants.api;

import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Set;

/** Player-scoped runtime restrictions, kept separate from global enchantment controls. */
public interface EnchantRestrictionService {

    /**
     * Replaces the enchantment IDs restricted for one player by one integration source.
     * An empty collection removes that source's restrictions. Sources are isolated so one
     * plugin cannot clear another plugin's policy.
     *
     * @return true when the source's restriction set changed
     */
    boolean replaceRestrictions(Player player, String source, Collection<String> enchantIds);

    /** Removes only the restrictions owned by the given source. */
    boolean clearRestrictions(Player player, String source);

    /** True when the enchantment is globally enabled and not restricted for this player. */
    boolean isEnabledFor(Player player, Enchant enchant);

    /** Returns the immutable union of every source's restricted IDs for this player. */
    Set<String> getRestrictedEnchantIds(Player player);
}