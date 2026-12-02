package fr.aimcvent.castleclash.api.utils;

import fr.aimcvent.castleclash.api.role.model.RoleModel;
import fr.aimcvent.kernel.api.translation.Translation;
import org.bukkit.entity.Player;

public interface Inventories {
    void openTeamMenu(Player player, Translation translation);

    void openSettingsMenu(Player player, Translation translation, boolean interactive);

    void openGameSettingsMenu(Player player, Translation translation, boolean interactive);

    void openTimeSettingsMenu(Player player, Translation translation, boolean interactive);

    void openChestSettingsMenu(Player player, Translation translation, boolean interactive);

    void openSerializedSettingsMenu(Player player, Translation translation);

    void openStatisticsMenu(Player player, Translation translation);

    void openItemStatisticsMenu(Player player, Translation translation, boolean ranked);

    void openRoleStatisticsMenu(Player player, Translation translation, boolean ranked);

    void openRoleSettingsMenu(Player player, Translation translation, boolean interactive);

    void openRoleMenu(Player player, Translation translation);

    void openSettingsRoleMenu(Player player, Translation translation, RoleModel model, boolean interactive);
}
