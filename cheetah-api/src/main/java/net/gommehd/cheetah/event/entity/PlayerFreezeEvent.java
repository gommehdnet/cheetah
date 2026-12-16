package net.gommehd.cheetah.event.entity;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jspecify.annotations.NullMarked;

/**
 * Called before an explicit {@link Player#setFreezeTicks(int)} update or the first freeze attempt
 * during a player's powder snow exposure. Cancelling a powder snow event prevents freeze ticks
 * from increasing from powder snow until the player leaves it. Natural thawing does not fire this event.
 */
@NullMarked
public class PlayerFreezeEvent extends PlayerEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();
    private final int previousFreezeTicks;
    private final int freezeTicks;
    private final Cause cause;
    private boolean cancelled;

    /**
     * Creates an event for an explicit update to a player's freeze ticks.
     *
     * @param player              the affected player
     * @param previousFreezeTicks the freeze ticks before the update
     * @param freezeTicks         the requested freeze ticks
     */
    public PlayerFreezeEvent(Player player, int previousFreezeTicks, int freezeTicks) {
        this(player, previousFreezeTicks, freezeTicks, Cause.PLUGIN);
    }

    /**
     * Creates a freeze event with its cause.
     *
     * @param player              the affected player
     * @param previousFreezeTicks the freeze ticks before the update
     * @param freezeTicks         the requested freeze ticks
     * @param cause               what caused the freeze tick update
     */
    public PlayerFreezeEvent(Player player, int previousFreezeTicks, int freezeTicks, Cause cause) {
        super(player);
        this.previousFreezeTicks = previousFreezeTicks;
        this.freezeTicks = freezeTicks;
        this.cause = cause;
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

    /**
     * Gets what triggered this event.
     *
     * @return the cause of the freeze tick update
     */
    public Cause getCause() {
        return this.cause;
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

    /**
     * Which code path requested the freeze tick update.
     */
    public enum Cause {
        /** An explicit Bukkit API call. */
        PLUGIN,
        /** The first freeze attempt during a powder snow exposure. */
        POWDER_SNOW
    }
}
