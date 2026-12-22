package mx.angelDL_.betterenchants.api.platform;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

/**
 * Version-specific operations. Implemented by the legacy (&lt;1.13) and modern (&gt;=1.13)
 * modules and selected at runtime by the main plugin.
 */
public interface Platform {

    String getName();

    boolean isModern();

    Material resolveMaterial(String key);

    /**
     * Creates an item from a material key that may include a legacy data value,
     * for example {@code STAINED_GLASS_PANE:10}.
     */
    ItemStack createItem(String key, int amount);

    /** True when the interaction came from the main hand (always true pre-1.9). */
    boolean isMainHand(PlayerInteractEvent event);

    PotionEffectType resolvePotionEffect(String name);

    void applyGlow(ItemStack item, boolean glow);

    void setUnbreakable(ItemStack item, boolean unbreakable);

    ItemStack getItemInMainHand(Player player);

    void setItemInMainHand(Player player, ItemStack item);

    void sendParticle(Player viewer, Location location, String particle,
                      int count, double offsetX, double offsetY, double offsetZ, double speed);

    void playSound(Player player, String sound, float volume, float pitch);

    void playSound(Player player, Location location, String sound, float volume, float pitch);

    boolean supportsCustomModelData();

    void setCustomModelData(ItemStack item, int data);
}
