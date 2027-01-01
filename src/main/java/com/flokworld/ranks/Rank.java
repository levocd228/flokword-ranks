package com.flokworld.ranks;

import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public enum Rank {
    // ---- ДОНАТЫ ----
    ИГРОК("Игрок", 0xAAAAAA, Formatting.GRAY),
    GRIEFER("Griefer", 0x000000, Formatting.BLACK),
    MUSTANG("Mustang", 0xFFA500, Formatting.GOLD),
    GHAST("Ghast", 0xADD8E6, Formatting.AQUA),
    WITHER("Wither", 0xFFFF00, Formatting.YELLOW),
    KRAKEN("Kraken", 0x00FF00, Formatting.GREEN),
    DRAGON("Dragon", 0xFF0000, Formatting.RED),
    STINGER("Stinger", 0x0000FF, Formatting.BLUE),
    ETERNITY("Eternity", 0x800080, Formatting.DARK_PURPLE),

    // ---- АДМИНСКИЕ ----
    ХЕЛПЕР("Хелпер", 0xFFFF00, Formatting.YELLOW),
    МОДЕРАТОР("Модератор", 0x00FFFF, Formatting.AQUA),
    TIKTOK("TikTok", 0xFF0050, Formatting.RED),
    ТВИЧЕР("Твичер", 0x9146FF, Formatting.DARK_PURPLE),
    АДМИН("Админ", 0xFF5555, Formatting.RED),
    OWNER("Owner", 0xFF0000, Formatting.DARK_RED);

    private final String displayName;
    private final int colorHex;
    private final Formatting formatting;

    Rank(String displayName, int colorHex, Formatting formatting) {
        this.displayName = displayName;
        this.colorHex = colorHex;
        this.formatting = formatting;
    }

    public String getDisplayName() { return displayName; }
    public int getColorHex() { return colorHex; }
    public Formatting getFormatting() { return formatting; }

    public TextColor getTextColor() {
        return TextColor.fromRgb(colorHex);
    }

    public static Rank fromString(String name) {
        for (Rank r : values()) {
            if (r.name().equalsIgnoreCase(name) || r.displayName.equalsIgnoreCase(name)) {
                return r;
            }
        }
        return null;
    }
}
