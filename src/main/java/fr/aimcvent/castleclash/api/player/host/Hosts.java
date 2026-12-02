package fr.aimcvent.castleclash.api.player.host;

import fr.aimcvent.castleclash.api.player.Player;

import java.util.Collection;
import java.util.Optional;

public interface Hosts {
    Collection<Host> all();

    Optional<Host> owner();

    boolean has(Player player);

    Optional<Host> of(Player player);

    Host add(Player player);

    boolean remove(Player player);

    boolean clear();
}
