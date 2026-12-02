package fr.aimcvent.castleclash.api.event.player.host;

import fr.aimcvent.castleclash.api.player.Player;
import fr.aimcvent.castleclash.api.player.host.Host;

public class PlayerUpgradeHostEvent extends HostEvent {
    public PlayerUpgradeHostEvent(Player player, Host host) {
        super(player, host);
    }
}
