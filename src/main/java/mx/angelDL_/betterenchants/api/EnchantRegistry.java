package mx.angelDL_.betterenchants.api;

import java.util.Collection;
import java.util.Optional;

/** Read access to every enchantment known by BetterEnchants. */
public interface EnchantRegistry {

    Collection<Enchant> getAll();

    Optional<Enchant> getById(String id);

    Optional<Enchant> getByDisplayName(String displayName);

    boolean exists(String id);
}
