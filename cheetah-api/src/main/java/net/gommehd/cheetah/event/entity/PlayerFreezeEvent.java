package net.gommehd.cheetah.event.entity;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jspecify.annotations.NullMarked;

/**
 * Called before {@link Player#setFreezeTicks(int)} sets a player's freeze ticks.
 * Cancelling this event prevents the requested update.
 * This event also fires if the value is unchanged, but not for natural freezing or thawing.
 */
@NullMarked
public class PlayerFreezeEvent extends PlayerEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();
    private final int previousFreezeTicks;
    private final int freezeTicks;
    private boolean cancelled;

    /**
     * Creates an event for an explicit update to a player's freeze ticks.
     *
     * @param player              the affected player
     * @param previousFreezeTicks the freeze ticks before the update
     * @param freezeTicks         the requested freeze ticks
     */
    public PlayerFreezeEvent(Player player, int previousFreezeTicks, int freezeTicks) {
        super(player);
        this.previousFreezeTicks = previousFreezeTicks;
        this.freezeTicks = freezeTicks;
    }

    /**
     * Gets the freeze ticks before the update.
     *
     * @return the previous freeze ticks
     */
    public int getPreviousFreezeTicks() {
        return this.previousFreezeTicks;
    }

    /**
     * Gets the requested freeze ticks.
     *
     * @return the requested freeze ticks
     */
    public int getFreezeTicks() {
        return this.freezeTicks;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
