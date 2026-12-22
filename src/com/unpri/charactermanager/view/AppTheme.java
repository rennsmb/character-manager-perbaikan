package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    // Palet warna utama
    public static final Color BG_MAIN = Color.decode("#2B123C");
    public static final Color BG_STATUS = Color.decode("#1A0B26");

    public static final Color TEXT_MAIN = Color.decode("#FFF0F7");
    public static final Color TEXT_MUTED = Color.decode("#D8B8D0");
    public static final Color TEXT_LIGHT = Color.WHITE;

    public static final Color GOLD = Color.decode("#FF70B8");

    // Warna statistik
    public static final Color STAT_CARD_BG = Color.decode("#51265F");
    public static final Color STAT_LABEL = Color.decode("#E8BBD8");

    // Font
    public static final Font FONT_TITLE =
            new Font("SansSerif", Font.BOLD, 24);

    public static final Font FONT_BODY =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_MONO =
            new Font("Monospaced", Font.PLAIN, 13);

    public static final Font STAT_VALUE_FONT =
            new Font("SansSerif", Font.BOLD, 23);

    public static final Font LEGEND_TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 17);

    // Border
    public static final Color BORDER_COLOR = Color.decode("#A65391");

    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_COLOR),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)
            );

    private AppTheme() {
    }

    public static Color colorFor(CharacterType type) {
        switch (type) {
            case WARRIOR:
                return Color.decode("#E85D9E");
            case MAGE:
                return Color.decode("#A66BE0");
            case ARCHER:
                return Color.decode("#D982C4");
            default:
                return Color.decode("#B58ABF");
        }
    }

    public static String describe(CharacterType type) {
        switch (type) {
            case WARRIOR:
                return "Warrior: jarak dekat, HP tinggi";
            case MAGE:
                return "Mage: serangan sihir, HP rendah";
            case ARCHER:
                return "Archer: jarak jauh, seimbang";
            default:
                return "Role belum terdaftar";
        }
    }
}