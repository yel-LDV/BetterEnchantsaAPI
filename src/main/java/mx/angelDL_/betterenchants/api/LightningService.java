package mx.angelDL_.betterenchants.api;

import org.bukkit.Location;
import org.bukkit.entity.Player;

/** Player-targeted visual and sound effects for a lightning strike. */
public interface LightningService {

    /**
     * Shows a visual lightning effect only to the supplied online players in the same world.
     * An empty or null viewer list sends nothing.
     *
     * @return true if at least one valid viewer was targeted
     */
    boolean showVisual(Location location, Player... viewers);

    /**
     * Plays a sound at the strike location only for the supplied online players in the same
     * world. An empty or null viewer list sends nothing.
     */
    void playSound(Location location, String sound, float volume, float pitch, Player... viewers);
}