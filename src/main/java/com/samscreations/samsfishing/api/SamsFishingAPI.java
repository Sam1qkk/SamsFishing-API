package com.samscreations.samsfishing.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Set;
import java.util.UUID;

/**
 * The SamsFishing developer API. Get it with {@link SamsFishingProvider#get()} once SamsFishing is enabled
 * (add {@code softdepend: [SamsFishing]} or {@code depend} to your plugin.yml).
 *
 * <p>Ids are the keys used in SamsFishing's files: catch ids from {@code catches/*.yml}, gear ids from
 * {@code gear/*.yml} (rods, baits, hooks, lines and totems).
 */
public interface SamsFishingAPI {

    // ------------------------------------------------------------------ catches

    /** Every catch id currently loaded. */
    Set<String> catchIds();

    /** A catch item as players get it, with its size (cm), rarity lore and tag. Null for an unknown id. */
    ItemStack createCatch(String catchId, double size, Player catcher);

    /** The catch id of a SamsFishing catch item, or null for any other item. */
    String catchId(ItemStack item);

    /** The size (cm) of a SamsFishing catch item, or 0 for any other item. */
    double catchSize(ItemStack item);

    /** The rarity id (bronze, silver, gold, diamond, platinum, mythic, ...) of a catch, or null for an unknown id. */
    String rarity(String catchId);

    /** What the market pays for this stack (all of it), or 0 when it is not a fish or the market is off. */
    double worth(ItemStack item);

    // ------------------------------------------------------------------ gear

    /** Every rod, bait, hook, line and totem id. */
    Set<String> gearIds();

    /** A rod, bait, hook, line or totem item; null for an unknown id. */
    ItemStack createGear(String gearId, int amount);

    /** The gear id of a SamsFishing rod, bait, hook, line or totem item, or null. */
    String gearId(ItemStack item);

    // ------------------------------------------------------------------ players

    /** Fish caught in all (online players). */
    int totalCaught(Player player);

    /** Different species caught (online players). */
    int speciesCaught(Player player);

    /** The biggest fish of one catch the player landed (cm), or 0. */
    double personalBest(Player player, String catchId);

    /** The player's fishing level (1 and up). */
    int level(Player player);

    /** The player's fishing XP in total. */
    long xp(Player player);

    /** Gives fishing XP (level ups, rewards and messages happen as for a catch). */
    void addXp(Player player, long amount);

    // ------------------------------------------------------------------ competitions

    /** The id of the running competition, or null. */
    String runningCompetition();

    /** Starts a competition from gameplay/competitions.yml; false when the id is unknown or one is already running. */
    boolean startCompetition(String id, int minutes);

    // ------------------------------------------------------------------ pearls

    /** The player's pearls (online players). */
    long pearls(Player player);

    /** Gives (or with a negative amount takes) pearls, without any bonus. */
    void addPearls(Player player, long amount);

    /** Takes pearls if the player has enough; false (and nothing taken) otherwise. */
    boolean takePearls(Player player, long amount);

    // ------------------------------------------------------------------ skill tree

    /** Skill points the player can still spend. */
    long skillPoints(Player player);

    /** The level the player learned in one skill branch, or 0 (also for an unknown branch id). */
    int skillLevel(Player player, String branchId);

    // ------------------------------------------------------------------ events and parties

    /** The ids of the seasonal events running now (gameplay/events.yml). */
    Set<String> runningEvents();

    /** Everyone in the player's party, the player included; empty when they are in none. */
    Set<UUID> partyMembers(Player player);
}
