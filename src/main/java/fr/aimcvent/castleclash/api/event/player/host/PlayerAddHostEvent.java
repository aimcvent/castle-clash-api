package fr.aimcvent.castleclash.api.event.player.host;

import fr.aimcvent.castleclash.api.player.Player;
import fr.aimcvent.castleclash.api.player.host.Host;

public class PlayerAddHostEvent extends HostEvent {
    public PlayerAddHostEvent(Player player, Host host) {
        super(player, host);
    }
}
