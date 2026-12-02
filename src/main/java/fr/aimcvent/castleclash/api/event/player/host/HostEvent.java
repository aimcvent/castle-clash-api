package fr.aimcvent.castleclash.api.event.player.host;

import fr.aimcvent.castleclash.api.event.player.PlayerEvent;
import fr.aimcvent.castleclash.api.player.Player;
import fr.aimcvent.castleclash.api.player.host.Host;

public abstract class HostEvent extends PlayerEvent {
    private final Host host;
    protected HostEvent(Player player, Host host) {
        super(player);
        this.host = host;
    }

    public Host host() {
        return this.host;
    }
}
