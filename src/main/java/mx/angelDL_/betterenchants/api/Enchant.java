package mx.angelDL_.betterenchants.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Set;

/** Public view of one registered enchantment. */
public interface Enchant {

    String getId();

    /** Current effective state, including any runtime override from the API. */
    boolean isEnabled();

    int getMaxTier();

    Set<EnchantSlot> getSlots();

    EnchantTrigger getTrigger();

    /** Category used by the GUI (for example weapon, armor or utility). */
    default String getCategory() {
        return "misc";
    }

    /** Localized display name already parsed from MiniMessage. */
    String getDisplayName(String languageId);

    /** Localized description already parsed from MiniMessage. */
    String getDescription(String languageId);

    boolean canApply(ItemStack item);

    /** Full lore line for one tier, already parsed and localized for the viewer. */
    String renderLoreLine(Player viewer, int tier);
}
