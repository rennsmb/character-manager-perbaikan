
package com.unpri.charactermanager;

import java.util.ArrayList;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   CHARACTER MANAGER v0.2");
        System.out.println("================================");

        // Membuat objek CharacterManager
        CharacterManager manager = new CharacterManager();

        // Membuat tiga karakter
        Character arjuna = new Character(
            "Arjuna", CharacterType.WARRIOR, 5
        );

        Character merlin = new Character(
            "Merlin", CharacterType.MAGE, 3
        );

        Character athena = new Character(
            "Athena", CharacterType.ARCHER, 4
        );

        // Menambahkan karakter
        System.out.println("\n=== ADD CHARACTER ===");

        manager.addCharacter(arjuna);
        manager.addCharacter(merlin);
        manager.addCharacter(athena);

        // Menampilkan seluruh karakter
        System.out.println("\n=== ALL CHARACTERS ===");

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        // Menguji jumlah karakter
        System.out.println("\n=== TOTAL CHARACTERS ===");

        System.out.println(
            "Total: " + manager.getTotalCharacters()
        );

        // Menguji pencarian berdasarkan nama
        System.out.println("\n=== FIND BY NAME ===");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Character found: " + found);
        } else {
            System.out.println("Character not found.");
        }

        // Menguji rata-rata level
        System.out.println("\n=== AVERAGE LEVEL CHECK ===");

        System.out.println(
            "Average Level: " + manager.getAverageLevel()
        );

        // Menguji rata-rata saat daftar kosong
        CharacterManager emptyManager = new CharacterManager();

        System.out.println(
            "Empty Average Level: "
            + emptyManager.getAverageLevel()
        );

        // Menguji pencarian berdasarkan tipe
        System.out.println("\n=== FIND BY TYPE ===");

        ArrayList<Character> mages =
            manager.findByType(CharacterType.MAGE);

        System.out.println("Characters with type MAGE:");

        for (Character character : mages) {
            System.out.println(character.getName());
        }

        // Menguji method rancangan sendiri
        System.out.println("\n=== FIND STRONGEST ===");

        Character strongest = manager.findStrongest();

        if (strongest != null) {
            System.out.println(
                "Strongest Character: " + strongest.getName()
            );

            System.out.println(
                "Attack Power: " + strongest.getAttackPower()
            );
        }

        // Menguji equals()
        System.out.println("\n=== EQUALS CHECK ===");

        Character test1 = new Character(
            "Arjuna", CharacterType.WARRIOR, 5
        );

        Character test2 = new Character(
            "Arjuna", CharacterType.MAGE, 3
        );

        Character test3 = new Character(
            "Merlin", CharacterType.MAGE, 3
        );

        System.out.println(
            "Arjuna vs Arjuna: " + test1.equals(test2)
        );

        System.out.println(
            "Arjuna vs Merlin: " + test1.equals(test3)
        );

        // Menguji penghapusan karakter
        System.out.println("\n=== REMOVE CHARACTER ===");

        System.out.println(
            "Remove Athena: " + manager.removeCharacter("Athena")
        );

        System.out.println(
            "Total after remove: " + manager.getTotalCharacters()
        );

        // Menguji isAlive()
        System.out.println("\n=== IS ALIVE CHECK ===");

        System.out.println(
            "Arjuna is alive: " + arjuna.isAlive()
        );

        System.out.println(
            "Merlin is alive: " + merlin.isAlive()
        );

        System.out.println(
            "Athena is alive: " + athena.isAlive()
        );

        System.out.println("\n=== PROGRAM FINISHED ===");
    }
}
