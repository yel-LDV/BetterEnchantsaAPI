package mx.angelDL_.betterenchants.api;

import org.bukkit.Location;
import org.bukkit.entity.Player;

/** Public particle helper. Uses PacketEvents when available and a Bukkit fallback otherwise. */
public interface ParticleService {

    void play(String particle, Location location, int count, double offset, double speed, Player... viewers);

    void playPreset(String preset, Player player);
}
