package fr.aimcvent.castleclash.api.utils;

import org.bukkit.ChatColor;

public enum BukkitColor {
    DARK_BLUE(ChatColor.DARK_BLUE, (short) 11, (short) 4),
    DARK_GREEN(ChatColor.DARK_GREEN, (short) 13, (short) 2),
    DARK_AQUA(ChatColor.DARK_AQUA, (short) 9, (short) 6),
    DARK_RED(ChatColor.DARK_RED, (short) 14, (short) 1),
    DARK_PURPLE(ChatColor.DARK_PURPLE, (short) 10, (short) 5),
    GOLD(ChatColor.GOLD, (short) 1, (short) 14),
    GRAY(ChatColor.GRAY, (short) 8, (short) 7),
    DARK_GRAY(ChatColor.DARK_GRAY, (short) 7, (short) 8),
    BLUE(ChatColor.BLUE, (short) 11, (short) 4),
    GREEN(ChatColor.GREEN, (short) 5, (short) 10),
    AQUA(ChatColor.AQUA, (short) 3, (short) 12),
    RED(ChatColor.RED, (short) 14, (short) 1),
    LIGHT_PURPLE(ChatColor.LIGHT_PURPLE, (short) 2, (short) 13),
    YELLOW(ChatColor.YELLOW, (short) 4, (short) 11),
    WHITE(ChatColor.WHITE, (short) 0, (short) 15),
    BLACK(ChatColor.BLACK, (short) 15, (short) 0);

    private final ChatColor chatColor;
    private final short blockData, bannerData;

    BukkitColor(ChatColor chatColor, short blockData, short bannerData) {
        this.chatColor = chatColor;
        this.blockData = blockData;
        this.bannerData = bannerData;
    }

    public ChatColor chatColor() {
        return chatColor;
    }

    public short blockData() {
        return blockData;
    }

    public short bannerData() {
        return bannerData;
    }

    public static BukkitColor fromBlockData(short blockData) {
        for (final BukkitColor bukkitColor : BukkitColor.values()) {
            if (bukkitColor.blockData == blockData) {
                return bukkitColor;
            }
        }
        return BukkitColor.WHITE;
    }
}
