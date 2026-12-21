# Character Manager — TP3 (Java Visual SIH-6406)

## Deskripsi

Deskripsi Project
Character Manager merupakan project Java yang dikembangkan untuk memenuhi tugas TP3 mata kuliah Java Visual SIH-6406 di Universitas Prima Indonesia.

Project ini menerapkan konsep Object-Oriented Programming (OOP), khususnya Encapsulation, Constructor, Getter, Setter, dan Enum. Program digunakan untuk membuat dan mengelola karakter dengan atribut nama, jenis karakter, level, HP, attack, dan mana.

Selain itu, program memiliki fitur level up untuk meningkatkan level karakter serta method isAlive() untuk memeriksa kondisi karakter berdasarkan jumlah HP.
## Informasi Project

| Keterangan | Detail |
|:---|:---|
| Nama Project | Character Manager |
| Mata Kuliah | Java Visual SIH-6406 |
| Tugas | TP3 - Character Manager |
| Bahasa Pemrograman | Java |
| Versi Java | JDK 17 (Target Kompilasi) |
| IDE | Visual Studio Code |
| Universitas | Universitas Prima Indonesia |

## Fitur Program
1. Membuat objek karakter menggunakan constructor.
2. Menggunakan enum CharacterType.
3. Memiliki empat jenis karakter:
   - WARRIOR
   - MAGE
   - ARCHER
   - HEALER
4. Menggunakan atribut private untuk menerapkan Encapsulation.
5. Menggunakan getter dan setter.
6. Menghitung HP dan attack berdasarkan level.
7. Melakukan peningkatan level karakter (Level Up).
8. Memiliki atribut mana dengan validasi nilai negatif.
9. Memiliki method isAlive() untuk memeriksa kondisi karakter.
10. Menampilkan informasi karakter menggunakan toString().

## Teknologi

- Bahasa pemrograman: Java
- Target kompatibilitas: Java 17
- IDE: Visual Studio Code
- Version Control: Git dan GitHub

## Screenshot Output Program

Screenshot berikut menunjukkan hasil eksekusi program, termasuk tiga karakter, demo level up, dan pengujian isAlive().

![TP03](OUTPUT.03.png)
## Struktur Folder

```text
character-manager-perbaikan/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── Main.java
│               └── model/
│                   ├── Character.java
│                   └── CharacterType.java
│
├── OUTPUT.03.png
│   
│
└── README.md
```


## Identitas Mahasiswa

- Nama Lengkap: LOUREN KRISTIN BR BRAHMANA
- NIM: 25303621270
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual SIH-6406
- Universitas: Universitas Prima Indonesia

## Dokumentasi Analisis Desain

Dokumen analisis Bagian D:

[TP3](https://drive.google.com/file/d/1a5pzSZgiHmdTFMs5o29KIncLWAodGXss/view?usp=drive_link)

---

Tugas TP3 — Character Manager  
Java Visual SIH-6406

## TP5 — Character Manager Sprint #2
Pada sprint ini ditambahkan class CharacterManager yang mengelola koleksi Character memakai ArrayList, dengan penolakan nama duplikat lewat equals(), getAllCharacters() yang mengembalikan salinan (defensive copy), serta counter static untuk jumlah objek yang dibuat.

## Fitur baru
equals() pada Character membandingkan nama, sehingga nama duplikat ditolak
totalCharacterCreated (static) menghitung jumlah objek Character yang dibuat
CharacterManager: addCharacter(), findByName(), removeCharacter(), getTotalCharacters(), getAllCharacters()
Mini-Challenge: getAverageLevel() (mengembalikan 0 jika list kosong) dan findByType()
Fitur mandiri: getTypeSummary()
## Screenshot output (CRUD dan eksperimen reference)

![TP05](OUTPUT_TP05.png)

Screenshot memperlihatkan nama duplikat ditolak, getAverageLevel() pada list kosong menghasilkan 0.0 tanpa error, serta eksperimen reference: asli == duplikatReferensi bernilai true, sedangkan menambah karakter ke salinan list tidak mengubah total di manager (manager tetap 2, salinan menjadi 3).

## Fitur mandiri (Bagian C): getTypeSummary()
getTypeSummary() merangkum jumlah karakter untuk setiap tipe (WARRIOR, MAGE, ARCHER, HEALER) dalam satu String, misalnya untuk ditampilkan di GUI pada sprint berikutnya. Method ini mengembalikan String, bukan characterList atau salinannya, karena String tidak dapat diubah dari luar. Pemanggil hanya menerima hasil hitungan dan tidak pernah memegang reference ke list internal, sehingga Encapsulation terjaga dan perubahan data hanya bisa lewat addCharacter() dan removeCharacter(). Method memakai CharacterType.values(), sehingga jika kelak ditambah tipe baru seperti NECROMANCER, method ini otomatis ikut menghitungnya tanpa perlu diubah.

## 📁 Struktur Folder Proyek (Sprint 2 - AP5 / TP5)
CharacterManager/
│
├── src/
│   ├── com/
│   │   └── unpri/
│   │       └── charactermanager/
│   │           └── model/
│   │               ├── Character.java
│   │               ├── CharacterManager.java
│   │               └── CharacterType.java
│   │
│   └── Main.java
│
├── OUTPUT.03.png
├── OUTPUT_TP05.png
└── README.md

## Analisis Bagian D TP5 (Google Docs)
[TP05](https://drive.google.com/file/d/1lgrbDsuZ1SNDt5Mzoey_uO7kUBmcxiTZ/view?usp=drive_link)