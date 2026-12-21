
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CHARACTER MANAGER v0.1 ===");

        // Membuat tiga karakter
        Character arjuna = new Character("Arjuna", CharacterType.WARRIOR, 5);
        Character merlin = new Character("Merlin", CharacterType.MAGE, 3);
        Character athena = new Character("Athena", CharacterType.ARCHER, 4);

        // Menampilkan karakter
        System.out.println(arjuna);
        System.out.println(merlin);
        System.out.println(athena);

        // Demo level up
        System.out.println("\n>> Arjuna level up!");

        arjuna.setLevel(arjuna.getLevel() + 1);

        System.out.println("After level up: " + arjuna);

        // Mini Challenge
        System.out.println("\n=== MINI CHALLENGE ===");

        Character gandalf = new Character(
            "Gandalf",
            CharacterType.MAGE,
            8
        );

        gandalf.setMana(100);

        System.out.println("Karakter: " + gandalf);
        System.out.println("Mana: " + gandalf.getMana());
        System.out.println("Apakah masih hidup? " + gandalf.isAlive());

        // Pengujian validasi
        System.out.println("\n=== VALIDASI MANA ===");

        try {
            gandalf.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi berhasil: " + e.getMessage());
        }
    }
}
