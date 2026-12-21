package mx.angelDL_.betterenchants.api;

import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;

/** Player language management and localized text resolution. */
public interface LanguageService {

    List<String> getAvailableLanguages();

    String getDefaultLanguage();

    String getPlayerLanguage(Player player);

    boolean setPlayerLanguage(Player player, String languageId);

    String getMessage(String languageId, String key, Map<String, String> placeholders);

    String getEnchantName(String languageId, String enchantId);

    String getEnchantDescription(String languageId, String enchantId);

    void reload();
}
