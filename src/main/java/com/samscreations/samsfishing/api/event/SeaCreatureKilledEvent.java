package com.samscreations.samsfishing.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * A player beat a sea creature and got its rewards. For a boss it is called once for every player who hit it.
 */
public final class SeaCreatureKilledEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final String creatureId;
    private final boolean boss;

    public SeaCreatureKilledEvent(Player player, String creatureId, boolean boss) {
        this.player = player;
        this.creatureId = creatureId;
        this.boss = boss;
    }

    public Player getPlayer() {
        return player;
    }

    /** Its id in gameplay/creatures.yml. */
    public String getCreatureId() {
        return creatureId;
    }

    public boolean isBoss() {
        return boss;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
