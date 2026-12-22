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

[TP3] (https://drive.google.com/file/d/1a5pzSZgiHmdTFMs5o29KIncLWAodGXss/view?usp=drive_link)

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

# TP8 — Character Manager Sprint #3
Pada sprint ini aplikasi berpindah dari console ke GUI. Ditambahkan class MainWindow (package view, extends JFrame) yang menampilkan daftar karakter secara dinamis lewat loop, ditambah statistik "Rata-rata Level" di bawah daftar. Main.java menjalankan jendela lewat SwingUtilities.invokeLater().

## Screenshot MainWindow
Sebelum data diubah

![SEBELUM](SEBELUM_TP08.png)

Sesudah data diubah 

![SESUDAH](SESUDAH_TP08.png)

Kedua screenshot memuat 5 karakter dan membuktikan bahwa statistik ikut berubah saat data diubah.

## Aliran data: Main → CharacterManager → MainWindow
Main.java membuat CharacterManager dan mengisinya dengan lima karakter (Model). Data diambil lewat manager.getAllCharacters(), yang mengembalikan salinan list, lalu diteruskan ke constructor MainWindow. MainWindow (View) hanya menerima list itu, membuat satu JLabel untuk setiap karakter lewat loop, dan menampilkan rata-rata level, tanpa mengetahui cara data disimpan. Dalam MVC, Main untuk sementara berperan sebagai penghubung (pengganti Controller yang dibangun pada pertemuan berikutnya): Model tidak mengenal View, dan View tidak mengubah data Model.

. Penambahan Karakter Baru

Pada versi sebelumnya, aplikasi memiliki tiga karakter:

1. Arjuna (WARRIOR)

2. Merlin (MAGE)

3. Athena (ARCHER)

Pada pengembangan v0.3, ditambahkan dua karakter baru:

1. Miya (ARCHER)

2. Ling (MAGE)
## Struktur folder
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
├── SEBELUM_TP08.png
├── SESUDAH_TP08.png
└── README.md

## Analisis Bagian D TP8 (Google Docs)
[08] (https://docs.google.com/document/d/1HUeWjLftskILc-ugDS0gc9JHdNEDlhJl/edit?usp=drive_link&ouid=112205440563882970961&rtpof=true&sd=true)

## TP10 — Character Manager Sprint #4
Pada sprint ini MainWindow naik dari v0.3 ke v0.4. Ditambahkan class AppTheme (package view) yang menjadi pusat warna, font, dan border, sehingga daftar karakter tampil sebagai kartu berwarna menurut role. Package model tidak berubah sama sekali.

## Screenshot sebelum (v0.3) dan sesudah (v0.4)

![SEBELUM](SEBELUM.TP08.png)

![SESUDAH](SESUDAH_10.png)

## Mengapa warna disimpan di AppTheme, bukan di Character
Warna adalah urusan tampilan, bukan data karakter, sehingga pemetaannya saya letakkan di AppTheme.colorFor(CharacterType) pada package view. Jika Character menyimpan java.awt.Color, class Model akan bergantung pada library GUI sehingga tidak bisa dipakai di aplikasi konsol atau unit test tanpa GUI, dan sulit dimigrasi ke JavaFX yang punya class Color sendiri. Dengan rancangan ini arah ketergantungan hanya satu arah (View mengenal Model lewat enum, Model tidak mengenal View), dan mengganti tema cukup dengan mengedit AppTheme.java. Bukti Model tidak berubah ada di bagian "Bukti git diff" di bawah.

## Mini-Challenge: highlight level tinggi
Karakter dengan level ≥ 5 tampil dengan teks emas dan tebal. Batasnya disimpan sebagai konstanta bernama HIGH_LEVEL_THRESHOLD = 5 di AppTheme, bukan angka tertulis di dalam if. Saya menaruhnya di View karena "level tinggi" di sini hanya aturan tampilan (kapan sebuah kartu disorot), bukan aturan permainan, dan Model memang tidak boleh diubah.


## Dua properti tambahan

### Properti Komponen Tambahan

| Properti | Penerapan | Alasan |
| :--- | :--- | :--- |
| **Tooltip berisi detail HP/ATK** | `setToolTipText(describe(role) + " \| HP .., ATK ..")` | Detail statistik tersedia saat kursor diam di kartu tanpa membuat teks kartu terlalu panjang |
| **`setEnabled(false)` untuk karakter level 1** | Kartu Morgana tampil redup | Menandai karakter yang belum siap tanpa menyembunyikannya, sehingga pengguna tetap tahu karakternya ada |

Batas level 1 juga disimpan sebagai konstanta bernama (DISABLED_LEVEL).

## Bukti git diff: package model tidak berubah
```text
git diff HEAD~1 HEAD --stat -- src/com/unpri/charactermanager/model
```

Output perintah di atas kosong, artinya tidak ada perubahan di Character.java, CharacterType.java, maupun CharacterManager.java.

## Struktur folder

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
├── SEBELUM_TP08.png
├── SESUDAH_TP08.png
├── SEBELUM.TP08.png
├── SESUDAH_10.png
└── README.md

## Analisis Bagian D TP10 (Google Docs)
[TP10] (https://docs.google.com/document/d/10lwclQN3oqATZ8MMgYahcrJN3mVpS72FOpSf6rK1uUg/edit?usp=drive_link)

