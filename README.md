# SamsFishing API

The developer API of [SamsFishing](https://samscreations.eu/docs/samsfishing), the custom fishing plugin by
SamsCreations: read and change players' fishing progress, pearls, skill points, parties and seasonal events, create catches and gear, start competitions and listen
to fishing events.

The plugin itself is sold on BuiltByBit; this repository only contains the API your plugin compiles against.

## Adding it

Gradle (through [JitPack](https://jitpack.io)):

```groovy
repositories {
    maven { url = 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Sam1qkk:SamsFishing-API:1.1.0'
}
```

Maven:

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.Sam1qkk</groupId>
    <artifactId>SamsFishing-API</artifactId>
    <version>1.1.0</version>
    <scope>provided</scope>
</dependency>
```

And in your `plugin.yml`:

```yaml
softdepend: [SamsFishing]
```

## Using it

```java
SamsFishingAPI fishing = SamsFishingProvider.get();   // null when SamsFishing is not installed
if (fishing != null) {
    int level = fishing.level(player);
    fishing.addXp(player, 50);
    ItemStack pike = fishing.createCatch("pike", 92.5, player);
    ItemStack rod = fishing.createGear("carbon_rod", 1);
}
```

| Method | What it does |
| --- | --- |
| `catchIds()`, `gearIds()` | Every catch / rod, bait, hook, line and totem id |
| `createCatch(id, size, catcher)`, `createGear(id, amount)` | Items exactly as players get them |
| `catchId(item)`, `catchSize(item)`, `gearId(item)` | Read a SamsFishing item |
| `rarity(catchId)`, `worth(item)` | Rarity id, market value |
| `totalCaught(player)`, `speciesCaught(player)`, `personalBest(player, catchId)` | Records |
| `level(player)`, `xp(player)`, `addXp(player, amount)` | Fishing levels |
| `pearls(player)`, `addPearls(player, amount)`, `takePearls(player, amount)` | Pearls, SamsFishing's own currency |
| `skillPoints(player)`, `skillLevel(player, branchId)` | The skill tree |
| `runningEvents()` | Seasonal events running now |
| `partyMembers(player)` | Everyone in the player's fishing party |
| `runningCompetition()`, `startCompetition(id, minutes)` | Competitions |

## Events

| Event | When |
| --- | --- |
| `FishHookedEvent` | A catch was picked for a bite, before the minigame. Cancellable. |
| `FishCaughtEvent` | A catch was landed (with its size, item, new species / new record). |
| `FishEatenEvent` | A player ate a SamsFishing fish. |
| `SeaCreatureKilledEvent` | A player beat a sea creature (for a boss: every player who hit it). |
| `FishingLevelUpEvent` | A player reached a new fishing level. |
| `CompetitionStartEvent` | A competition started. |
| `CompetitionEndEvent` | A competition ended (standings, rewarded or not). |

```java
@EventHandler
public void onCatch(FishCaughtEvent event) {
    if (event.getRarity().equals("mythic")) {
        Bukkit.broadcast(Component.text(event.getPlayer().getName() + " caught a legend!"));
    }
}
```

## Addons

SamsFishing also loads addon jars from `plugins/SamsFishing/addons/` (like its in-game editor). See
[Addons](https://samscreations.eu/docs/samsfishing/addons/what-is-an-addon) in the wiki.

## Works with

SamsFishing runs on its own; these plugins are optional (`softdepend`) and switch extra features on when they are installed.

| Plugin | What it adds |
| --- | --- |
| [Vault](https://samscreations.eu/docs/samsfishing/integrations/vault) + an economy plugin | The market pays real money |
| [PlaceholderAPI](https://samscreations.eu/docs/samsfishing/integrations/placeholderapi) | `%samsfishing_...%` placeholders, and placeholder conditions on catches |
| [WorldGuard](https://samscreations.eu/docs/samsfishing/integrations/worldguard) | Region conditions on catches, totems only where players may build |
| [SamsSeasons](https://samscreations.eu/docs/samsfishing/integrations/samsseasons) | Seasonal fish and events tied to seasons |
| [AuraSkills / mcMMO](https://samscreations.eu/docs/samsfishing/integrations/auraskills-and-mcmmo) | Skill-level conditions, XP for their fishing skill |
| [Jobs Reborn](https://samscreations.eu/docs/samsfishing/integrations/jobs-reborn) | Job pay for SamsFishing catches |
| [ItemsAdder / Nexo / CraftEngine](https://samscreations.eu/docs/samsfishing/integrations/itemsadder-and-nexo) | The resource pack is merged into theirs, their items as fish and gear |
| [MythicMobs / EcoItems / MMOItems](https://samscreations.eu/docs/samsfishing/integrations/mythicmobs-ecoitems-mmoitems) | Their items as catches, rods, baits, hooks, lines and totems |

## Support

Questions or ideas: [Discord](https://discord.gg/KrvMkMDE2W).
