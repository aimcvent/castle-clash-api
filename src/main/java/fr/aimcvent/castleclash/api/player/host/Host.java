package fr.aimcvent.castleclash.api.player.host;

import fr.aimcvent.castleclash.api.player.Player;

import java.util.Optional;
import java.util.UUID;

public interface Host {
    UUID id();

    String name();

    Optional<Player> player();

    boolean owner();
}
