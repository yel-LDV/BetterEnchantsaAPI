package mx.angelDL_.betterenchants.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

/** Cosmetic item helpers with MiniMessage support. */
public interface ItemCustomizer {

    ItemStack setDisplayName(ItemStack item, String miniMessage, Player viewer);

    ItemStack setLore(ItemStack item, List<String> miniMessageLore, Player viewer);

    ItemStack addLore(ItemStack item, String... miniMessageLines);

    ItemStack setGlow(ItemStack item, boolean glow);

    ItemStack setUnbreakable(ItemStack item, boolean unbreakable);

    ItemStack setAmount(ItemStack item, int amount);

    ItemStack setCustomModelData(ItemStack item, int data);
}
