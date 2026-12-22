
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class MainWindow extends JFrame {

    private final ArrayList<Character> characterList;

    public MainWindow(ArrayList<Character> characterList) {
        super("Character Manager v0.5");

        this.characterList = characterList;

        initComponents();

        setSize(740, 680);
        setMinimumSize(new Dimension(650, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    // =====================================
    // LAYOUT UTAMA
    // =====================================

    private void initComponents() {

        JPanel main = new JPanel(new BorderLayout(0, 10));

        main.setBackground(AppTheme.BG_MAIN);
        main.setBorder(
                BorderFactory.createEmptyBorder(16, 16, 8, 16)
        );

        main.add(createTopPanel(), BorderLayout.NORTH);
        main.add(createContentPanel(), BorderLayout.CENTER);
        main.add(createLegendPanel(), BorderLayout.EAST);
        main.add(createStatusPanel(), BorderLayout.SOUTH);

        setContentPane(main);
    }

    // =====================================
    // HEADER DAN STATISTIK
    // =====================================

    private JPanel createTopPanel() {

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(AppTheme.BG_MAIN);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_MAIN);

        JLabel title = new JLabel("Character Manager");
        title.setFont(AppTheme.FONT_TITLE);
        title.setForeground(AppTheme.TEXT_MAIN);

        JLabel count = new JLabel(
                characterList.size() + " karakter"
        );

        count.setFont(AppTheme.FONT_BODY);
        count.setForeground(AppTheme.GOLD);

        header.add(title, BorderLayout.WEST);
        header.add(count, BorderLayout.EAST);

        header.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        top.add(header);
        top.add(Box.createVerticalStrut(12));
        top.add(createStatisticsPanel());

        return top;
    }

    // =====================================
    // PANEL STATISTIK GRIDLAYOUT 2 X 2
    // =====================================

    private JPanel createStatisticsPanel() {

        JPanel stats = new JPanel(
                new GridLayout(2, 2, 8, 8)
        );

        stats.setBackground(AppTheme.BG_MAIN);

        int total = characterList.size();
        int highest = 0;
        int highLevel = 0;
        double average = 0;

        for (Character c : characterList) {

            average += c.getLevel();

            if (c.getLevel() > highest) {
                highest = c.getLevel();
            }

            if (c.getLevel() >= 5) {
                highLevel++;
            }
        }

        if (total > 0) {
            average /= total;
        }

        stats.add(createStatCard(
                "Total karakter",
                String.valueOf(total)
        ));

        stats.add(createStatCard(
                "Rata-rata level",
                String.format(Locale.US, "%.2f", average)
        ));

        stats.add(createStatCard(
                "Level tertinggi",
                String.valueOf(highest)
        ));

        stats.add(createStatCard(
                "Level tinggi (>= 5)",
                String.valueOf(highLevel)
        ));

        return stats;
    }

    // =====================================
    // KARTU STATISTIK
    // =====================================

    private JPanel createStatCard(String label, String value) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(AppTheme.STAT_CARD_BG);

        card.setBorder(
                BorderFactory.createEmptyBorder(12, 14, 10, 14)
        );

        JLabel name = new JLabel(label);
        name.setFont(AppTheme.FONT_BODY);
        name.setForeground(AppTheme.STAT_LABEL);

        JLabel number = new JLabel(value);
        number.setFont(AppTheme.STAT_VALUE_FONT);
        number.setForeground(AppTheme.GOLD);

        card.add(name);
        card.add(Box.createVerticalStrut(3));
        card.add(number);

        return card;
    }

    // =====================================
    // CONTENT DAFTAR KARAKTER
    // =====================================

    private JPanel createContentPanel() {

        JPanel content = new JPanel(
                new BorderLayout(10, 0)
        );

        content.setBackground(AppTheme.BG_MAIN);

        content.add(
                createListArea(),
                BorderLayout.CENTER
        );

        return content;
    }

    // =====================================
    // DAFTAR KARAKTER DENGAN SCROLLPANE
    // =====================================

    private JScrollPane createListArea() {

        JPanel cards = new JPanel(
                new GridLayout(0, 1, 0, 8)
        );

        cards.setBackground(AppTheme.BG_MAIN);

        for (Character c : characterList) {
            cards.add(createCharacterLabel(c));
        }

        JPanel holder = new JPanel(new BorderLayout());

        holder.setBackground(AppTheme.BG_MAIN);

        holder.setBorder(
                BorderFactory.createEmptyBorder(8, 0, 8, 0)
        );

        holder.add(cards, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(holder);

        scroll.setPreferredSize(
                new Dimension(480, 400)
        );

        scroll.setBorder(null);

        scroll.getViewport().setBackground(
                AppTheme.BG_MAIN
        );

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    // =====================================
    // KARTU KARAKTER
    // =====================================

    private JLabel createCharacterLabel(Character c) {

        String info = c.getName()
                + " | " + c.getType()
                + " | Lv." + c.getLevel()
                + " | HP:" + c.getHitPoints()
                + " | ATK:" + c.getAttackPower();

        JLabel lbl = new JLabel(info);

        lbl.setFont(AppTheme.FONT_BODY);
        lbl.setForeground(AppTheme.TEXT_LIGHT);
        lbl.setBackground(
                AppTheme.colorFor(c.getType())
        );

        lbl.setOpaque(true);
        lbl.setBorder(AppTheme.CARD_BORDER);

        lbl.setToolTipText(
                AppTheme.describe(c.getType())
        );

        lbl.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return lbl;
    }

    // =====================================
    // LEGENDA ROLE
    // =====================================

    private JPanel createLegendPanel() {

        JPanel legend = new JPanel();

        legend.setLayout(
                new BoxLayout(legend, BoxLayout.Y_AXIS)
        );

        legend.setBackground(AppTheme.BG_MAIN);

        legend.setBorder(
                BorderFactory.createEmptyBorder(8, 0, 8, 0)
        );

        JLabel head = new JLabel("Legenda Role");

        head.setFont(AppTheme.LEGEND_TITLE_FONT);
        head.setForeground(AppTheme.TEXT_MAIN);

        legend.add(head);
        legend.add(Box.createVerticalStrut(12));

        for (CharacterType type : CharacterType.values()) {

            JLabel chip = new JLabel(type.name());

            chip.setOpaque(true);
            chip.setBackground(AppTheme.colorFor(type));
            chip.setForeground(AppTheme.TEXT_LIGHT);
            chip.setFont(AppTheme.FONT_MONO);
            chip.setBorder(AppTheme.CARD_BORDER);

            chip.setToolTipText(
                    AppTheme.describe(type)
            );

            legend.add(chip);
            legend.add(Box.createVerticalStrut(7));
        }

        legend.add(Box.createVerticalGlue());

        return legend;
    }

    // =====================================
    // STATUS BAR
    // =====================================

    private JPanel createStatusPanel() {

        JPanel status = new JPanel(new BorderLayout());

        status.setBackground(AppTheme.BG_STATUS);

        status.setBorder(
                BorderFactory.createEmptyBorder(7, 12, 7, 12)
        );

        JLabel left = new JLabel(
                "Total: " + characterList.size()
                + " karakter  |  Siap"
        );

        left.setFont(AppTheme.FONT_MONO);
        left.setForeground(AppTheme.TEXT_MUTED);

        JLabel version = new JLabel("v0.5");

        version.setFont(AppTheme.FONT_MONO);
        version.setForeground(AppTheme.TEXT_MUTED);

        status.add(left, BorderLayout.WEST);
        status.add(version, BorderLayout.EAST);

        return status;
    }
}
