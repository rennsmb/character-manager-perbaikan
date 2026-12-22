
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CHARACTER MANAGER ===");
        System.out.println();

        // Membuat objek karakter
        Character arjuna = new Character("Arjuna", CharacterType.WARRIOR, 5);
        Character merlin = new Character("Merlin", CharacterType.MAGE, 3);
        Character athena = new Character("Athena", CharacterType.ARCHER, 4);

        // Menampilkan data karakter
        System.out.println("Character 1: " + arjuna.getName());
        System.out.println("Type: " + arjuna.getType());
        System.out.println("Level: " + arjuna.getLevel());
        System.out.println();

        System.out.println("Character 2: " + merlin.getName());
        System.out.println("Type: " + merlin.getType());
        System.out.println("Level: " + merlin.getLevel());
        System.out.println();

        System.out.println("Character 3: " + athena.getName());
        System.out.println("Type: " + athena.getType());
        System.out.println("Level: " + athena.getLevel());

        // Memeriksa kondisi karakter
        System.out.println();
        System.out.println("=== IS ALIVE CHECK ===");

        System.out.println("Arjuna is alive: " + arjuna.isAlive());
        System.out.println("Merlin is alive: " + merlin.isAlive());
        System.out.println("Athena is alive: " + athena.isAlive());
    }
}
