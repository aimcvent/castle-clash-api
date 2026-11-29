package fr.aimcvent.castleclash.api.event.player;

import fr.aimcvent.castleclash.api.player.Player;

public class PlayerFriendlyFireEvent extends PlayerEvent {
    private final Player killed;
    public PlayerFriendlyFireEvent(Player player, Player killed) {
        super(player);
        this.killed = killed;
    }

    public Player killed() {
        return this.killed;
    }
}
