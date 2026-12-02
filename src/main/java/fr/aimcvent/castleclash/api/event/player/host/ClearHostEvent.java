package fr.aimcvent.castleclash.api.event.player.host;

import fr.aimcvent.castleclash.api.player.host.Host;
import fr.aimcvent.kernel.api.event.Event;

import java.util.List;

public class ClearHostEvent implements Event {
    private final List<Host> hosts;

    public ClearHostEvent(List<Host> hosts) {
        this.hosts = hosts;
    }

    public List<Host> hosts() {
        return this.hosts;
    }
}
