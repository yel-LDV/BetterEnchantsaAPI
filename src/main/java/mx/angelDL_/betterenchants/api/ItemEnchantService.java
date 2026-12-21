package mx.angelDL_.betterenchants.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

/** Item mutation and query service. All methods must be called from the server thread. */
public interface ItemEnchantService {

    Map<Enchant, Integer> getEnchants(ItemStack item);

    /** Returns every stored enchantment id and tier, including ids not in the current registry. */
    Map<String, Integer> getStoredEnchantTiers(ItemStack item);

    int getTier(ItemStack item, Enchant enchant);

    boolean hasEnchant(ItemStack item, Enchant enchant);

    ApplyResult apply(ItemStack item, Enchant enchant, int tier);

    ApplyResult removeEnchant(ItemStack item, Enchant enchant);

    /**
     * Removes each registered enchantment independently. A cancelled
     * {@code BetterEnchantsRemoveEvent} leaves that enchantment on the item.
     */
    void clearEnchants(ItemStack item);

    boolean isEnchanted(ItemStack item);

    /**
     * Creates a book for a current registry enchantment at the requested tier.
     * Invalid, outdated, or out-of-range input throws {@link IllegalArgumentException}.
     */
    ItemStack createBook(Enchant enchant, int tier);

    /**
     * Creates a book with the requested enchantments. References must come from
     * the current registry, and every tier must be within its configured range;
     * invalid or empty input throws {@link IllegalArgumentException}.
     */
    ItemStack createBook(Map<Enchant, Integer> enchantments);

    /**
     * Applies an enchanted book to another item or book. The source stack is not
     * mutated; callers are responsible for consuming {@link BookApplyResult#getConsumed()}.
     */
    BookApplyResult applyBook(Player player, ItemStack book, ItemStack target);

    /** Re-renders every BetterEnchants item in the player's inventory for the player's language. */
    void refresh(Player player);

    /** Re-renders one item using the viewer's language. */
    void refresh(ItemStack item, Player viewer);
}
