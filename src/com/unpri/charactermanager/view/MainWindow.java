
package com.unpri.charactermanager.view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;

import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.Locale;

import com.unpri.charactermanager.model.Character;

public class MainWindow extends JFrame {

    private final ArrayList<Character> characterList;

    private JPanel mainPanel;
    private JLabel averageLabel;

    public MainWindow(ArrayList<Character> characterList) {

        super("Character Manager v0.3");

        this.characterList = characterList;

        initComponents();

        setSize(380, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {

        mainPanel = new JPanel();

        mainPanel.setLayout(
            new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );

        mainPanel.setBackground(Color.WHITE);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Judul
        JLabel titleLabel = new JLabel("=== Daftar Karakter ===");

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        titleLabel.setAlignmentX(LEFT_ALIGNMENT);

        mainPanel.add(titleLabel);

        mainPanel.add(
            javax.swing.Box.createVerticalStrut(12)
        );

        // Daftar karakter
        for (Character character : characterList) {

            String text =
                character.getName()
                + " (" + character.getType() + ")"
                + " - Level " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | ATK: " + character.getAttackPower();

            JLabel characterLabel = new JLabel(text);

            characterLabel.setFont(
                new Font("Arial", Font.PLAIN, 12)
            );

            characterLabel.setAlignmentX(LEFT_ALIGNMENT);

            mainPanel.add(characterLabel);

            mainPanel.add(
                javax.swing.Box.createVerticalStrut(10)
            );
        }

        // Rata-rata level
        double average = 0;

        if (!characterList.isEmpty()) {

            int total = 0;

            for (Character character : characterList) {
                total += character.getLevel();
            }

            average = (double) total / characterList.size();
        }

        averageLabel = new JLabel(
            "Rata-rata Level: "
            + String.format(Locale.forLanguageTag("id-ID"), "%.2f", average)
        );

        averageLabel.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        averageLabel.setAlignmentX(LEFT_ALIGNMENT);

        mainPanel.add(averageLabel);

        add(mainPanel);
    }
}
