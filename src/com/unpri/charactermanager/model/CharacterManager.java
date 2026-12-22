
package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * Class CharacterManager digunakan untuk mengelola
 * kumpulan objek Character.
 *
 * Fitur yang tersedia meliputi menambah, mencari,
 * menghapus, menghitung, dan mengelompokkan karakter.
 *
 * @author Louren Kristin br Brahmana
 */
public class CharacterManager {

    private ArrayList<Character> characterList = new ArrayList<>();

    /**
     * Menambahkan karakter ke dalam daftar.
     *
     * @param character objek karakter yang akan ditambahkan
     */
    public void addCharacter(Character character) {
        if (character == null) {
            System.out.println("Karakter tidak boleh null.");
            return;
        }

        if (findByName(character.getName()) != null) {
            System.out.println("Karakter sudah ada.");
            return;
        }

        characterList.add(character);
        System.out.println("Karakter berhasil ditambahkan.");
    }

    /**
     * Mencari karakter berdasarkan nama.
     *
     * @param name nama karakter yang dicari
     * @return objek Character jika ditemukan, null jika tidak ditemukan
     */
    public Character findByName(String name) {
        for (Character character : characterList) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }
        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character != null) {
            characterList.remove(character);
            return true;
        }

        return false;
    }

    /**
     * Menghitung jumlah seluruh karakter.
     *
     * @return jumlah karakter dalam daftar
     */
    public int getTotalCharacters() {
        return characterList.size();
    }

    /**
     * Mengambil seluruh karakter dalam bentuk salinan daftar.
     *
     * @return salinan ArrayList berisi seluruh karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level, atau 0 jika daftar kosong
     */
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character character : characterList) {
            total += character.getLevel();
        }

        return (double) total / characterList.size();
    }

    /**
     * Mencari seluruh karakter berdasarkan jenisnya.
     *
     * @param type jenis karakter yang dicari
     * @return daftar karakter dengan jenis yang sesuai
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characterList) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * METHOD TAMBAHAN / RANCANGAN SENDIRI
     * Mencari karakter dengan attackPower tertinggi.
     *
     * @return karakter terkuat berdasarkan attackPower,
     *         atau null jika daftar kosong
     */
    public Character findStrongest() {
        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);

        for (Character character : characterList) {
            if (character.getAttackPower()
                    > strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
