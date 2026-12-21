# BetterEnchants API

API Java para que otros plugins Bukkit/Spigot consulten y utilicen los servicios del plugin BetterEnchants. Este proyecto contiene contratos, tipos de resultado y eventos; **no implementa el sistema de encantamientos** y no funciona como plugin independiente.

## Requisitos y compatibilidad

- Java 8 o posterior para compilar plugins consumidores.
- Bukkit/Spigot; este módulo compila contra `org.spigotmc:spigot-api:1.8.8-R0.1-SNAPSHOT`.
- Un plugin BetterEnchants compatible instalado en el servidor. Es el proveedor de los servicios registrados en Bukkit.
- Llama los métodos que modifican objetos o el estado del servidor desde el hilo principal, salvo que el método indique otra cosa.

`BetterEnchantsAPI.get()` puede devolver `null` si el proveedor no está instalado o todavía no registró el servicio. Declara una dependencia del plugin proveedor en el `plugin.yml` del plugin consumidor para controlar el orden de carga. El JAR de esta API no incluye Bukkit ni implementaciones.

## Compilar e instalar localmente

El proyecto no configura publicación en un repositorio remoto ni coordenadas Maven oficiales. Genera el JAR con Gradle desde este directorio. La versión predeterminada es `1.0.0`; el nombre incorpora la fecha de compilación:

```bash
gradle clean jar
# build/libs/BetterEnchants-api-1.0.0-<fecha>.jar
```

Para elegir la versión del artefacto:

```bash
gradle -PpluginVersion=1.0.0 clean jar
```

### Maven

Instala el JAR generado en el repositorio Maven local. Sustituye la ruta por el nombre exacto que se generó en `build/libs`:

```bash
API_JAR="build/libs/BetterEnchants-api-1.0.0-$(date +%Y%m%d).jar"
mvn install:install-file \
  -Dfile="$API_JAR" \
  -DgroupId=mx.angeldl \
  -DartifactId=betterenchants-api \
  -Dversion=1.0.0 \
  -Dpackaging=jar
```

En el `pom.xml` del plugin consumidor, agrega el repositorio de snapshots de Spigot y ambas dependencias con alcance `provided` (no se empaquetan dentro del plugin):

```xml
<repositories>
  <repository>
    <id>spigotmc-snapshots</id>
    <url>https://hub.spigotmc.org/nexus/content/repositories/snapshots/</url>
  </repository>
</repositories>

<dependencies>
  <dependency>
    <groupId>mx.angeldl</groupId>
    <artifactId>betterenchants-api</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
  </dependency>
  <dependency>
    <groupId>org.spigotmc</groupId>
    <artifactId>spigot-api</artifactId>
    <version>1.8.8-R0.1-SNAPSHOT</version>
    <scope>provided</scope>
  </dependency>
</dependencies>
```

### Gradle

Una vez instalado el artefacto con `mvn install:install-file`, agrega `mavenLocal()` y Spigot a los repositorios. `compileOnly` evita empaquetar clases que deben proporcionar el servidor y el plugin BetterEnchants.

Kotlin DSL (`build.gradle.kts`):

```kotlin
repositories {
    mavenLocal()
    maven { url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") }
}

dependencies {
    compileOnly("mx.angeldl:betterenchants-api:1.0.0")
    compileOnly("org.spigotmc:spigot-api:1.8.8-R0.1-SNAPSHOT")
}
```

Groovy DSL (`build.gradle`):

```groovy
repositories {
    mavenLocal()
    maven { url = 'https://hub.spigotmc.org/nexus/content/repositories/snapshots/' }
}

dependencies {
    compileOnly 'mx.angeldl:betterenchants-api:1.0.0'
    compileOnly 'org.spigotmc:spigot-api:1.8.8-R0.1-SNAPSHOT'
}
```

Si no quieres instalarlo en Maven Local, puedes guardar el JAR en `libs/` del plugin consumidor y declararlo como `compileOnly(files("libs/BetterEnchants-api-...jar"))` en Gradle. La API y las clases de Bukkit deben estar disponibles en tiempo de ejecución; evita sombrear/copiar una segunda versión de estas clases dentro del plugin consumidor.

## Inicio rápido

Declara el plugin proveedor como dependencia (ajusta el nombre si la distribución instalada usa otro):

```yaml
depend: [BetterEnchants]
```

Obtén el servicio y busca un encantamiento por su ID configurado:

```java
import mx.angelDL_.betterenchants.api.ApplyResult;
import mx.angelDL_.betterenchants.api.BetterEnchantsAPI;
import mx.angelDL_.betterenchants.api.Enchant;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public void applyExample(Player player, ItemStack item) {
    BetterEnchantsAPI api = BetterEnchantsAPI.get();
    if (api == null) {
        return; // BetterEnchants no registró el servicio.
    }

    Enchant enchant = api.registry().getById("fire").orElse(null);
    if (enchant == null) {
        return; // El ID no existe en el registro actual.
    }

    ApplyResult result = api.items().apply(item, enchant, 1);
    if (result == ApplyResult.SUCCESS) {
        player.getInventory().setItemInMainHand(item);
    }
}
```

Los IDs de encantamiento dependen de la configuración instalada. Consulta `getAll()` o `getById(...)` en lugar de asumir que un ID está disponible.

## Referencia de métodos

### `BetterEnchantsAPI`

- `get()` — obtiene el proveedor registrado en Bukkit; devuelve `null` cuando aún no está disponible.
- `registry()` — devuelve el registro de encantamientos.
- `enchantControl()` — devuelve el servicio para habilitar o deshabilitar encantamientos.
- `items()` — devuelve el servicio para consultar, aplicar y retirar encantamientos de objetos.
- `customizer()` — devuelve las utilidades cosméticas de objetos.
- `languages()` — devuelve el servicio de idiomas y textos localizados.
- `particles()` — devuelve las utilidades de partículas.
- `apiVersion()` — versión de la API expuesta por el proveedor.
- `pluginVersion()` — versión del plugin proveedor.

### `EnchantRegistry` y `Enchant`

`EnchantRegistry` es de solo lectura:

- `getAll()` — colección de los encantamientos registrados actualmente.
- `getById(String id)` — busca por ID y devuelve `Optional<Enchant>`.
- `getByDisplayName(String displayName)` — busca por nombre visible y devuelve `Optional<Enchant>`.
- `exists(String id)` — indica si existe ese ID.

`Enchant` representa un encantamiento del registro actual:

- `getId()` — ID estable/configurado.
- `isEnabled()` — estado efectivo, incluyendo cambios de estado realizados durante la ejecución.
- `getMaxTier()` — nivel máximo.
- `getSlots()` — conjunto de ranuras/equipos compatibles.
- `getTrigger()` — tipo de activación (`EnchantTrigger`).
- `getCategory()` — categoría de GUI; devuelve `misc` por defecto si el proveedor no ofrece otra.
- `getDisplayName(String languageId)` — nombre localizado con MiniMessage ya procesado.
- `getDescription(String languageId)` — descripción localizada con MiniMessage ya procesado.
- `canApply(ItemStack item)` — comprueba si el objeto es compatible.
- `renderLoreLine(Player viewer, int tier)` — genera la línea de lore localizada para ese jugador y nivel.

### `EnchantControlService`

Todas las operaciones se ejecutan en el hilo del servidor:

- `setEnabled(Enchant enchant, boolean enabled)` — cambia el estado de un encantamiento actual; devuelve `false` si la referencia es nula, desconocida o quedó obsoleta tras una recarga.
- `setEnabled(Collection<? extends Enchant> enchants, boolean enabled)` — cambia un grupo y devuelve cuántos estados efectivos cambiaron. Valida el grupo antes de modificarlo; referencias nulas u obsoletas producen `IllegalArgumentException`.
- `setAllEnabled(boolean enabled)` — cambia todos los encantamientos registrados y devuelve cuántos cambiaron.
- `resetEnabled()` — quita los cambios temporales y restaura el valor `enabled` de la configuración JSON; devuelve cuántos overrides se quitaron.

### `ItemEnchantService`

Todas las operaciones deben llamarse desde el hilo del servidor:

- `getEnchants(ItemStack item)` — obtiene los encantamientos reconocidos en el objeto y sus niveles.
- `getStoredEnchantTiers(ItemStack item)` — obtiene IDs y niveles almacenados, incluso si un ID ya no está en el registro.
- `getTier(ItemStack item, Enchant enchant)` — devuelve el nivel que tiene ese encantamiento.
- `hasEnchant(ItemStack item, Enchant enchant)` — comprueba si el objeto tiene ese encantamiento.
- `apply(ItemStack item, Enchant enchant, int tier)` — intenta aplicar un encantamiento y devuelve un `ApplyResult`.
- `removeEnchant(ItemStack item, Enchant enchant)` — intenta retirar un encantamiento y devuelve un `ApplyResult`.
- `clearEnchants(ItemStack item)` — intenta retirar individualmente todos los encantamientos registrados; los que cancelen `BetterEnchantsRemoveEvent` permanecen.
- `isEnchanted(ItemStack item)` — indica si el objeto contiene encantamientos BetterEnchants.
- `createBook(Enchant enchant, int tier)` — crea un libro para un encantamiento del registro actual. Lanza `IllegalArgumentException` ante una referencia inválida/obsoleta o un nivel fuera de rango.
- `createBook(Map<Enchant, Integer> enchantments)` — crea un libro con varios encantamientos. El mapa no puede estar vacío, las referencias deben pertenecer al registro actual y los niveles deben ser válidos; de lo contrario lanza `IllegalArgumentException`.
- `applyBook(Player player, ItemStack book, ItemStack target)` — aplica un libro a un objeto o a otro libro y devuelve `BookApplyResult`. No modifica el stack fuente; el plugin consumidor debe retirar `getConsumed()` unidades si el resultado tiene éxito.
- `refresh(Player player)` — vuelve a renderizar en el inventario del jugador los objetos BetterEnchants con el idioma de ese jugador.
- `refresh(ItemStack item, Player viewer)` — vuelve a renderizar un objeto usando el idioma del observador.

### `ItemCustomizer`

Los métodos devuelven el `ItemStack` resultante; usa el valor retornado:

- `setDisplayName(ItemStack item, String miniMessage, Player viewer)` — establece el nombre visible procesando MiniMessage para el observador.
- `setLore(ItemStack item, List<String> miniMessageLore, Player viewer)` — establece el lore procesando cada línea para el observador.
- `addLore(ItemStack item, String... miniMessageLines)` — agrega líneas de lore MiniMessage.
- `setGlow(ItemStack item, boolean glow)` — activa o desactiva el brillo.
- `setUnbreakable(ItemStack item, boolean unbreakable)` — establece el estado irrompible.
- `setAmount(ItemStack item, int amount)` — establece la cantidad del stack.
- `setCustomModelData(ItemStack item, int data)` — establece el Custom Model Data cuando lo soporta la plataforma.

### `LanguageService`

- `getAvailableLanguages()` — IDs de idioma disponibles.
- `getDefaultLanguage()` — ID del idioma predeterminado.
- `getPlayerLanguage(Player player)` — idioma asociado al jugador.
- `setPlayerLanguage(Player player, String languageId)` — intenta cambiar el idioma del jugador; indica el éxito como `boolean` y puede disparar el evento `BetterEnchantsLanguageChangeEvent`.
- `getMessage(String languageId, String key, Map<String, String> placeholders)` — resuelve un mensaje localizado con placeholders.
- `getEnchantName(String languageId, String enchantId)` — obtiene el nombre localizado de un encantamiento.
- `getEnchantDescription(String languageId, String enchantId)` — obtiene la descripción localizada de un encantamiento.
- `reload()` — vuelve a cargar los datos de idioma.

### `ParticleService`

- `play(String particle, Location location, int count, double offset, double speed, Player... viewers)` — muestra la partícula en la ubicación para los observadores indicados; usa PacketEvents cuando está disponible y una alternativa de Bukkit si no.
- `playPreset(String preset, Player player)` — reproduce para un jugador el preset configurado con ese nombre.

### Resultados y enumeraciones

`ApplyResult` puede devolver:

- `SUCCESS` — operación completada.
- `ALREADY_PRESENT` — el encantamiento ya está presente.
- `NOT_PRESENT` — no había encantamiento que retirar.
- `INCOMPATIBLE_ITEM` — el objeto no es compatible.
- `INVALID_TIER` — nivel no válido.
- `MAX_ENCHANTS_REACHED` — se alcanzó el límite de encantamientos.
- `ENCHANT_DISABLED` — encantamiento deshabilitado.
- `UNKNOWN_ENCHANT` — encantamiento no reconocido.
- `CANCELLED` — evento cancelado.
- `NOT_A_BOOK` — el objeto fuente no es un libro BetterEnchants.
- `BOOK_EMPTY` — el libro no contiene encantamientos utilizables.
- `LEVEL_MISMATCH` — el objeto destino ya tiene el encantamiento en otro nivel.
- `MAX_TIER` — la combinación superaría el nivel máximo.
- `BOOK_TO_BOOK_DISABLED` — combinación de libros deshabilitada por configuración.
- `BOOK_TO_ITEM_DISABLED` — aplicación de libro a objeto deshabilitada por configuración.

`BookApplyResult` resume la aplicación de un libro:

- `BookApplyResult(ApplyResult result, int consumed, Map<Enchant, Integer> applied, List<String> conflicts)` — constructor público; copia los mapas/listas para que el resultado no cambie si el llamador modifica las colecciones originales.
- `success(Map<Enchant, Integer> applied)` — crea resultado exitoso (consume una unidad).
- `failure(ApplyResult result, List<String> conflicts)` y `failure(ApplyResult result, String conflict)` — crean un fallo con cero consumo y los IDs conflictivos opcionales.
- `getResult()` — resultado general como `ApplyResult`.
- `isSuccess()` — indica si el resultado general es `SUCCESS`.
- `getConsumed()` — cantidad que el consumidor debe retirar del stack fuente.
- `getApplied()` — encantamientos y niveles aplicados; mapa inmutable.
- `getConflicts()` — IDs que causaron el fallo; lista inmutable.

`EnchantSlot` enumera `WEAPON`, `HELMET`, `CHESTPLATE`, `LEGGINGS`, `BOOTS`, `TOOL`, `BOW` y `ANY`. `EnchantTrigger` enumera `ON_KILL`, `ON_HIT`, `EQUIPPED` y `MANUAL`.

### Eventos Bukkit

Regístralos como eventos Bukkit normales con `@EventHandler`. Los eventos cancelables implementan `Cancellable`: `isCancelled()` consulta y `setCancelled(boolean)` cambia el estado; cancelar un evento previo impide la operación indicada.

- `BetterEnchantsApplyEvent` — antes de guardar un encantamiento. Getters: `getPlayer()`, `getItem()`, `getEnchant()`, `getTier()`; puede cancelarse.
- `BetterEnchantsRemoveEvent` — antes de retirar un encantamiento. Getters: `getPlayer()`, `getItem()`, `getEnchant()`; `getPlayer()` puede ser `null` en llamadas API sin jugador; puede cancelarse.
- `BetterEnchantsTriggerEvent` — antes de ejecutar el efecto. Getters: `getPlayer()`, `getVictim()`, `getItem()`, `getEnchant()`, `getTier()`, `getTrigger()`, `getContext()`; cancelar suprime el efecto. `getContext()` es un mapa mutable de contexto.
- `BetterEnchantsLanguageChangeEvent` — antes de cambiar el idioma. Getters `getPlayer()`, `getOldLanguage()`, `getNewLanguage()`; `setNewLanguage(String)` permite sustituir el idioma propuesto y también puede cancelarse.
- `BetterEnchantsItemRefreshEvent` — evento informativo después de que el renderizador informa una actualización desde una operación del servicio de objetos. Getters: `getPlayer()`, `getItem()` y `getReason()`; las razones documentadas son `apply`, `remove`, `clear`, `applyBook` y `refresh`. No es cancelable.

Todos los eventos exponen además `getHandlers()` y el método estático Bukkit `getHandlerList()` requeridos para registrar eventos.

### `platform.Platform`

Contrato de bajo nivel para operaciones específicas de versión, normalmente utilizado por la implementación del plugin principal:

- `getName()` — nombre de la plataforma.
- `isModern()` — indica si usa la plataforma moderna (1.13 o posterior).
- `resolveMaterial(String key)` — resuelve el nombre de material.
- `createItem(String key, int amount)` — crea un objeto; la clave puede incluir un dato legacy, por ejemplo `STAINED_GLASS_PANE:10`.
- `isMainHand(PlayerInteractEvent event)` — indica si la interacción fue con la mano principal (siempre `true` antes de 1.9).
- `resolvePotionEffect(String name)` — resuelve un tipo de efecto de poción.
- `applyGlow(ItemStack item, boolean glow)` — aplica o retira el brillo.
- `setUnbreakable(ItemStack item, boolean unbreakable)` — establece si el objeto es irrompible.
- `getItemInMainHand(Player player)` / `setItemInMainHand(Player player, ItemStack item)` — obtiene o cambia el objeto en la mano principal.
- `sendParticle(Player viewer, Location location, String particle, int count, double offsetX, double offsetY, double offsetZ, double speed)` — envía partículas a un jugador.
- `playSound(Player player, String sound, float volume, float pitch)` — reproduce un sonido.
- `supportsCustomModelData()` — indica si la versión soporta Custom Model Data.
- `setCustomModelData(ItemStack item, int data)` — establece ese valor de plataforma en el objeto.

## .gitignore

Se excluyen los directorios generados por Gradle/Maven (`build/`, `.gradle/`, `target/`) y archivos compilados o locales del IDE/sistema. No se ignoran los fuentes Java ni los archivos de configuración del proyecto.