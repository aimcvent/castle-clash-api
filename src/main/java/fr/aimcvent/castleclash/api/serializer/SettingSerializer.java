package fr.aimcvent.castleclash.api.serializer;

import fr.aimcvent.kernel.api.settings.Setting;
import fr.aimcvent.player.api.rank.Permission;

public interface SettingSerializer<T> {
    Setting<T> setting();

    boolean hasPermission();

    Permission permission();

    String serialize();

    void deserialize(String value);
}
