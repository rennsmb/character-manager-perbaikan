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
Deskripsi Project

Character Manager merupakan aplikasi berbasis Java yang dikembangkan menggunakan konsep Object-Oriented Programming (OOP). Pada TP5, program dikembangkan dengan menambahkan fitur pengelolaan karakter menggunakan class CharacterManager, pencarian karakter, penghapusan karakter, perhitungan rata-rata level, serta pencarian berdasarkan jenis karakter.

Pengembangan ini juga menerapkan method equals() untuk membandingkan objek berdasarkan nama, serta method tambahan findStrongest() untuk mencari karakter dengan nilai attack tertinggi.

## Fitur baru
1. Berikut fitur yang telah diimplementasikan:

2. () — Menambahkan karakter ke dalam daftar.

3. findByName() — Mencari karakter berdasarkan nama.

4. removeCharacter() — Menghapus karakter berdasarkan nama.

5. getTotalCharacters() — Menghitung jumlah karakter.

6. getAllCharacters() — Mengambil seluruh karakter dalam bentuk salinan daftar.

7. getAverageLevel() — Menghitung rata-rata level karakter.

8. findByType() — Mencari karakter berdasarkan jenis.

9. equals() — Membandingkan dua karakter berdasarkan nama.

10. findStrongest() — Mencari karakter dengan attack tertinggi.

## Screenshot output (CRUD dan eksperimen reference)

![tp_05](output_tp5.png)

Screenshot memperlihatkan nama duplikat ditolak, getAverageLevel() pada list kosong menghasilkan 0.0 tanpa error, serta eksperimen reference: asli == duplikatReferensi bernilai true, sedangkan menambah karakter ke salinan list tidak mengubah total di manager (manager tetap 2, salinan menjadi 3).

## Fitur mandiri (Bagian C): getTypeSummary()
getTypeSummary() merangkum jumlah karakter untuk setiap tipe (WARRIOR, MAGE, ARCHER, HEALER) dalam satu String, misalnya untuk ditampilkan di GUI pada sprint berikutnya. Method ini mengembalikan String, bukan characterList atau salinannya, karena String tidak dapat diubah dari luar. Pemanggil hanya menerima hasil hitungan dan tidak pernah memegang reference ke list internal, sehingga Encapsulation terjaga dan perubahan data hanya bisa lewat addCharacter() dan removeCharacter(). Method memakai CharacterType.values(), sehingga jika kelak ditambah tipe baru seperti NECROMANCER, method ini otomatis ikut menghitungnya tanpa perlu diubah.


## Pengujian Program

Pengujian dilakukan menggunakan beberapa karakter dengan tipe, level, dan attack yang berbeda untuk memastikan seluruh fitur Character Manager berjalan dengan baik.

### 1. Data Karakter

| No. | Nama | Type | Level | Attack |
|---:|---|---|---:|---:|
| 1 | Arjuna | WARRIOR | 5 | 35 |
| 2 | Merlin | MAGE | 3 | 25 |
| 3 | Athena | ARCHER | 4 | 30 |

### 2. Hasil Pengujian

| No. | Pengujian | Hasil yang Diharapkan |
|---:|---|---|
| 1 | Total karakter | 3 |
| 2 | Average level | 4.0 |
| 3 | Empty average level | 0.0 |
| 4 | `findByType(MAGE)` | Merlin |
| 5 | `findStrongest()` | Arjuna |
| 6 | `equals(Arjuna, Arjuna)` | `true` |
| 7 | `equals(Arjuna, Merlin)` | `false` |
| 8 | `removeCharacter(Athena)` | `true` |



## 📁 Struktur Folder Proyek (Sprint 2 - AP5 / TP5)

## Struktur Folder Project

```text
character-manager-perbaikan/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               │
│               ├── Main.java
│               │
│               └── model/
│                   ├── Character.java
│                   └── CharacterType.java
│
├── OUTPUT.03.png
├── output_tp5.png
│
└── README.md
```

readme
## Analisis Bagian D TP5 (Google Docs)
[TP05] (https://drive.google.com/file/d/1lgrbDsuZ1SNDt5Mzoey_uO7kUBmcxiTZ/view?usp=drive_link)

## Kesimpulan

Melalui pengerjaan TP5, saya memahami bagaimana mengembangkan program Java menggunakan konsep OOP. Penggunaan CharacterManager membantu mengelola kumpulan objek karakter, sedangkan equals() memungkinkan perbandingan objek berdasarkan nama. Program juga dilengkapi fitur pencarian, penghapusan, perhitungan rata-rata level, dan pencarian karakter terkuat.

Pengembangan ini membantu meningkatkan pemahaman mengenai enkapsulasi, pengelolaan objek, penggunaan ArrayList, serta penerapan method dalam pemrograman Java.

Universitas Prima Indonesia
Fakultas Sains dan Teknologi
Program Studi Sistem Informasi
Tahun Akademik 2026