package fr.aimcvent.castleclash.api.event.player.host;

import fr.aimcvent.castleclash.api.player.Player;
import fr.aimcvent.castleclash.api.player.host.Host;

public class PlayerRemoveHostEvent extends HostEvent {
    private final boolean stillHasHosts;

    public PlayerRemoveHostEvent(Player player, Host host, boolean stillHasHosts) {
        super(player, host);
        this.stillHasHosts = stillHasHosts;
    }

    public boolean stillHasHosts() {
        return this.stillHasHosts;
    }
}
