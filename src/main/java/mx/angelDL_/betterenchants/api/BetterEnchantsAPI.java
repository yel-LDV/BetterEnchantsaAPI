package mx.angelDL_.betterenchants.api;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

/** Entry point of the public BetterEnchants API. */
public interface BetterEnchantsAPI {

    static BetterEnchantsAPI get() {
        RegisteredServiceProvider<BetterEnchantsAPI> registration =
                Bukkit.getServicesManager().getRegistration(BetterEnchantsAPI.class);
        return registration == null ? null : registration.getProvider();
    }

    EnchantRegistry registry();

    EnchantControlService enchantControl();

    ItemEnchantService items();

    ItemCustomizer customizer();

    LanguageService languages();

    ParticleService particles();

    String apiVersion();

    String pluginVersion();
}
