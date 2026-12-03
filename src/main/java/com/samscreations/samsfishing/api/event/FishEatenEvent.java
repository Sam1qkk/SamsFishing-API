package com.samscreations.samsfishing.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

/** A player ate a SamsFishing catch (after its food effects, before its {@code food: commands} run). */
public final class FishEatenEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final String catchId;
    private final double size;
    private final ItemStack item;

    public FishEatenEvent(Player player, String catchId, double size, ItemStack item) {
        this.player = player;
        this.catchId = catchId;
        this.size = size;
        this.item = item;
    }

    public Player getPlayer() {
        return player;
    }

    /** Its id in catches/*.yml. */
    public String getCatchId() {
        return catchId;
    }

    /** Its size in cm. */
    public double getSize() {
        return size;
    }

    /** A copy of the eaten item. */
    public ItemStack getItem() {
        return item.clone();
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
