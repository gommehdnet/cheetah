package net.gommehd.cheetah.event.entity;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jspecify.annotations.NullMarked;

/**
 * Called after {@link Player#setFreezeTicks(int)} sets a player's freeze ticks.
 * This event also fires if the value is unchanged, but not for natural freezing or thawing.
 */
@NullMarked
public class PlayerFreezeEvent extends PlayerEvent {

    private static final HandlerList HANDLERS = new HandlerList();
    private final int previousFreezeTicks;
    private final int freezeTicks;

    /**
     * Creates an event for an explicit update to a player's freeze ticks.
     *
     * @param player              the affected player
     * @param previousFreezeTicks the freeze ticks before the update
     * @param freezeTicks         the freeze ticks set by the update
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
     * Gets the freeze ticks set by the update.
     *
     * @return the updated freeze ticks
     */
    public int getFreezeTicks() {
        return this.freezeTicks;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
