package com.unpri.charactermanager.view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

import com.unpri.charactermanager.model.CharacterType;

/**
 * Pusat gaya tampilan Character Manager.
 * Mengubah tema aplikasi cukup dengan mengedit file ini.
 */
public final class AppTheme {

    // ---------- Palet warna ----------
    public static final Color BG_MAIN = Color.decode("#480e39");
    public static final Color BG_STATUS = Color.decode("#1e1e2e");
    public static final Color ERROR   = Color.decode("#ff7675"); // merah terang: terbaca di latar gelap
    public static final Color SUCCESS = Color.decode("#55efc4");

    public static final Color TEXT_MAIN = Color.decode("#e4e1e3");
    public static final Color TEXT_MUTED = Color.decode("#a0a0b0");
    public static final Color TEXT_LIGHT = Color.WHITE;

    public static final Color GOLD = Color.decode("#e92250");

    // ---------- Font ----------
    public static final Font FONT_TITLE =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font FONT_BODY =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_MONO =
            new Font("Monospaced", Font.PLAIN, 13);

    // ---------- Border ----------
    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(8, 12, 8, 12);

    private AppTheme() { }

    /** Menerjemahkan role menjadi warna kartu. */
    public static Color colorFor(CharacterType type) {
        return switch (type) {
            case WARRIOR -> Color.decode("#d63031");
            case MAGE -> Color.decode("#0984e3");
            case ARCHER -> Color.decode("#00b894");
            default -> Color.GRAY;
        };
    }

    /** Teks tooltip per role. */
    public static String describe(CharacterType type) {
        return switch (type) {
            case WARRIOR -> "Warrior: jarak dekat, HP tinggi";
            case MAGE -> "Mage: serangan sihir, HP rendah";
            case ARCHER -> "Archer: jarak jauh, seimbang";
            default -> "Role belum terdaftar";
        };
    }
}
