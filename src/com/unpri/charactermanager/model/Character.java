
package com.unpri.charactermanager.model;

public class Character {

    // Atribut private
    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    // Constructor pertama
    public Character(String name, CharacterType type, int level) {

        // Validasi nama
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama tidak boleh kosong"
            );
        }

        // Validasi tipe
        if (type == null) {
            throw new IllegalArgumentException(
                "Role wajib dipilih"
            );
        }

        // Validasi level
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level harus 1-99"
            );
        }

        // Inisialisasi atribut
        this.id = 0;
        this.name = name;
        this.type = type;
        this.level = level;
        this.mana = 0;

        // Menghitung statistik berdasarkan level
        this.hitPoints = 100 + (level * 10);
        this.attackPower = 10 + (level * 5);
    }

    // Constructor kedua
    public Character(String name, CharacterType type) {
        this(name, type, 1);
    }

    // Getter dan setter ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter dan setter nama
    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama tidak boleh kosong"
            );
        }

        this.name = name;
    }

    // Getter dan setter tipe
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {

        if (type == null) {
            throw new IllegalArgumentException(
                "Tipe tidak boleh null"
            );
        }

        this.type = type;
    }

    // Getter dan setter level
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level harus antara 1 sampai 99"
            );
        }

        this.level = level;

        // Menghitung ulang statistik
        this.hitPoints = 100 + (level * 10);
        this.attackPower = 10 + (level * 5);
    }

    // Getter dan setter HP
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    // Getter dan setter attack
    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    // Getter dan setter mana
    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {

        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif"
            );
        }

        this.mana = mana;
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Menampilkan informasi karakter
    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hp=" + hitPoints +
                ", atk=" + attackPower +
                ", mana=" + mana +
                '}';
    }
}
