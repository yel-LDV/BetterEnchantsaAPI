package mx.angelDL_.betterenchants.api;

import java.util.Collection;

/** Runtime controls for globally enabling and disabling registered enchantments. All methods run on the server thread. */
public interface EnchantControlService {

    /**
     * Enables or disables one current enchantment. Returns {@code false} if the
     * reference is null, unknown, or outdated after a reload.
     */
    boolean setEnabled(Enchant enchant, boolean enabled);

    /**
     * Enables or disables a group of current enchantments and returns the number
     * whose effective state changed. The operation is validated before any state
     * is changed; null or outdated references cause {@link IllegalArgumentException}.
     */
    int setEnabled(Collection<? extends Enchant> enchants, boolean enabled);

    /** Enables or disables every registered enchantment and returns the number changed. */
    int setAllEnabled(boolean enabled);

    /**
     * Restores each enchantment to its {@code enabled} value from its JSON
     * configuration and returns the number of runtime overrides cleared.
     */
    int resetEnabled();
}