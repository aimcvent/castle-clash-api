package fr.aimcvent.castleclash.api.serializer;

import com.google.gson.JsonObject;
import fr.aimcvent.kernel.api.settings.Setting;

import java.util.Collection;
import java.util.Optional;

public interface SettingSerializers {

    Collection<SettingSerializer<?>> all();

    Optional<SettingSerializer<?>> of(String key);

    boolean contains(Setting<?> setting);

    <T> SettingSerializers register(SettingSerializer<T> serializer);

    SettingSerialized create(String name);

    void load(SettingSerialized serialized);
}
