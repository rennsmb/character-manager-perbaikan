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
[08](https://docs.google.com/document/d/1HUeWjLftskILc-ugDS0gc9JHdNEDlhJl/edit?usp=drive_link&ouid=112205440563882970961&rtpof=true&sd=true)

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


# TP12 — Character Manager Sprint #5
Pada sprint ini MainWindow naik dari v0.4 ke v0.5 dengan tata letak BorderLayout yang tetap rapi saat jendela diubah ukurannya. Empat wilayah terisi: header dan panel statistik (NORTH), daftar karakter berscroll (CENTER), legenda role (EAST), dan bar status (SOUTH). Package model tidak berubah sama sekali.


# Wireframe

!(WIREFRAME.png)

# Jendela dilebarkan:

![LEBAR](LEBAR.png)

# Jendela dikecilkan sampai scrollbar tampak:

![KECIL](DIKECILKAN.png)

# GANTI WARNA

![WARNA](<GANTI WARNA.png>)


## Tabel pengamatan resize (prediksi vs hasil)
| Aksi | Prediksi (berdasarkan aturan BorderLayout) | Hasil pengamatan |
| :--- | :--- | :--- |
| **Jendela dilebarkan** | Hanya wilayah **CENTER** yang ikut melebar. Legenda (EAST) tetap selebar isinya, sedangkan header dan bar status memanjang mengikuti lebar jendela. | Jendela dapat ditarik melebar ke kanan dan ke kiri, serta dapat di-maximize. Daftar kartu di tengah ikut melebar mengisi ruang tambahan, sementara legenda tetap berukuran sama dan header serta bar status memanjang. Hasilnya sesuai prediksi. |
| **Jendela ditinggikan** | Wilayah **CENTER** bertambah tinggi. Kartu tidak melar karena grid kartu berada di NORTH panel `holder`, dan legenda tetap menempel di atas. | Jendela dapat ditarik ke atas dan ke bawah. Area daftar bertambah tinggi, kartu tetap pada tinggi alaminya dengan ruang kosong di bawahnya, dan legenda tetap di bagian atas. Hasilnya sesuai prediksi. |
| **Tinggi dikecilkan** | Scrollbar muncul atau bertambah panjang di area daftar, sedangkan header dan bar status tetap terlihat. | Ketika tinggi dikecilkan, daftar karakter dapat digeser naik-turun dengan scrollbar sehingga seluruh karakter tetap bisa dilihat, dan header serta bar status tetap tampil. Hasilnya sesuai prediksi. |
| **Disempitkan sampai batas** | Jendela berhenti mengecil pada ukuran 560 x 380 karena `setMinimumSize`. | Jendela berhenti mengecil pada ukuran minimum dan tidak bisa diperkecil lagi, sehingga tampilan tidak terpotong. Hasilnya sesuai prediksi.

Kesimpulannya, tata letak BorderLayout bekerja sesuai rancangan: hanya CENTER yang menyerap perubahan ukuran, area lain mempertahankan ukurannya, dan JScrollPane menjaga seluruh karakter tetap dapat diakses ketika ruang tidak cukup.|

## Struktur panel bersarang
MainWindow memakai BorderLayout dengan empat wilayah, dan setiap wilayah berisi panel yang tersusun bersarang. NORTH berisi panel pembungkus top yang memuat header (judul di kiri, jumlah karakter di kanan) dan panel statistik GridLayout 2x2. CENTER berisi JScrollPane yang membungkus panel holder, dan di NORTH holder ada panel cards ber- GridLayout yang menampung kartu karakter. EAST berisi legenda BoxLayout vertikal yang diturunkan dari CharacterType.values(), dan SOUTH berisi bar status dengan teks di kiri dan versi di kanan.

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
├── WIREFRAME.png
├── LEBAR.png
├── DIKECILKAN.png
├──GANTI WARNA.png
└── README.md

## Panel tambahan: statistik GridLayout 2x2
Panel statistik (total karakter, rata-rata level, level tertinggi, jumlah karakter level tinggi) saya taruh di bawah header. Saya memilih GridLayout 2x2 karena keempat statistik setara dan sebaiknya berukuran seragam, serta tetap tersusun dua kolom saat jendela dilebarkan. Layout yang saya tolak:

- FlowLayout: sel berukuran sesuai isi (tidak seragam), dan bisa pindah baris sendiri ketika jendela menyempit sehingga susunan 2x2 tidak stabil.
- BoxLayout: hanya menyusun pada satu sumbu, sehingga 2x2 membutuhkan panel bersarang tambahan.
- GridBagLayout: terlalu rumit untuk empat sel yang ukurannya sama.

Bar status awalnya memakai FlowLayout, lalu saya ganti ke BorderLayout agar teks status menempel kiri dan versi menempel kanan, karena FlowLayout tidak bisa menempelkan elemen ke sisi kanan.

Catatan: statistik dihitung di MainWindow dari list yang diterima. Idealnya perhitungan seperti itu berada di Model atau Controller, dan ini saya catat sebagai perbaikan untuk sprint berikutnya.

## Bukti git diff: package model tidak berubah
```text
git diff HEAD~1 HEAD --stat -- src/com/unpri/charactermanager/model
```

Output perintah di atas kosong, artinya tidak ada perubahan di Character.java, CharacterType.java, maupun CharacterManager.java.



## Analisis Bagian D TP12 (Google Docs)
[12] (https://drive.google.com/file/d/1opbcdrxmuxVT-N2Gv8sZAClrZf9WNlP7/view?usp=drive_link)


# CHARACTER MANAGER
## TP14 · AP19 — Character Manager Sprint #6
### Form Input, Validasi & Analisis MVC

**Mata Kuliah:** Java Visual (SIH-6406)  
**Universitas:** Universitas Prima Indonesia  
**Fakultas:** Sains dan Teknologi  
**Program Studi:** Sistem Informasi  
**CPMK:** 2  
**SCPMK:** 6  
**Sprint:** 6  
**Versi Aplikasi:** v0.6  

---

## 1. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk mengelola data karakter berdasarkan nama, tipe karakter (role), dan level.

Pada Sprint #6, aplikasi dikembangkan dengan menambahkan fitur form input karakter, validasi data, serta integrasi antara komponen View dan Model menggunakan konsep Model-View-Controller (MVC).

Pengembangan ini bertujuan untuk memastikan bahwa data yang dimasukkan pengguna telah memenuhi ketentuan sebelum disimpan ke dalam daftar karakter.

Selain itu, validasi juga diterapkan pada Model agar aturan bisnis tetap terlindungi meskipun data berasal dari luar tampilan aplikasi.

## 2. Fitur yang Dikembangkan

### 2.1 Form Input Karakter

Form input dibuat menggunakan Java Swing dengan tiga komponen utama:

| Komponen | Fungsi |
|---|---|
| JTextField | Memasukkan nama karakter |
| JComboBox | Memilih tipe karakter |
| JSpinner | Menentukan level karakter dari 1–99 |
| JButton | Menambahkan karakter |
| JLabel | Menampilkan pesan validasi |

Form dirancang agar pengguna dapat memasukkan data karakter dengan lebih mudah dan mengurangi kemungkinan kesalahan input.

### 2.2 Validasi Nama

Validasi nama dilakukan secara berurutan melalui empat tahap:

1. **Kelengkapan:** Memastikan nama tidak kosong.
2. **Panjang:** Memastikan nama tidak melebihi batas karakter yang ditentukan.
3. **Format:** Memastikan nama sesuai aturan penulisan.
4. **Keunikan:** Memastikan nama belum digunakan oleh karakter lain.

Input nama dibersihkan menggunakan `trim()` sebelum diperiksa dan disimpan.

### 2.3 Validasi Level

Komponen JSpinner digunakan untuk membatasi level karakter dari 1 sampai 99.

Sebelum nilai dibaca, aplikasi menjalankan `commitEdit()` agar nilai yang sedang diedit diproses terlebih dahulu.

### 2.4 Validasi pada Model

Model bertanggung jawab menjaga aturan bisnis agar data yang tidak valid tidak dapat dibuat.

Ketentuan validasi pada constructor Character meliputi:

- Nama tidak boleh kosong.
- Role tidak boleh bernilai null.
- Level harus berada pada rentang 1–99.
- Karakter dengan role MAGE tidak boleh memiliki level lebih dari 60.

Jika data tidak memenuhi ketentuan, Model akan menghasilkan `IllegalArgumentException`.

### 2.5 Mini-Challenge: Batas Level MAGE

Pada Sprint #6 ditambahkan aturan khusus bahwa karakter dengan role MAGE hanya diperbolehkan memiliki level maksimal 60.

Aturan ini diletakkan pada package Model karena merupakan aturan bisnis, bukan sekadar aturan tampilan.

Dengan demikian, validasi tetap berlaku meskipun karakter dibuat melalui sumber data lain, seperti file JSON.

## 3. Struktur Project

```text
CharacterManager/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               │
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               │
│               ├── view/
│               │   ├── AppTheme.java
│               │   ├── MainWindow.java
│               │   └── CharacterFormPanel.java
│               │
│               └── Main.java
│
├── OUTPUT.03.png
├── OUTPUT_TP05.png
├── SEBELUM_TP08.png
├── SESUDAH_TP08.png
├── SEBELUM.TP08.png
├── SESUDAH_10.png
├── WIREFRAME.png
├── LEBAR.png
├── DIKECILKAN.png
├──GANTI WARNA.png
└── README.md
```

## 4. Implementasi MVC

Aplikasi menggunakan pemisahan tanggung jawab berdasarkan konsep MVC.

| Lapisan | Class | Tanggung Jawab |
|---|---|---|
| Model | Character.java | Menyimpan data dan memvalidasi aturan karakter |
| Model | CharacterManager.java | Mengelola daftar karakter dan memeriksa nama duplikat |
| Model | CharacterType.java | Menentukan tipe karakter |
| View | CharacterFormPanel.java | Menyediakan form input dan menampilkan pesan validasi |
| View | MainWindow.java | Menampilkan daftar karakter dan memperbarui tampilan |
| View | AppTheme.java | Mengatur warna, font, dan tampilan aplikasi |
| Controller | ActionListener | Menangani aksi pengguna dan proses penambahan karakter |
| Main | Main.java | Membuat objek Model dan menjalankan aplikasi |

Pemisahan ini membuat kode lebih terstruktur dan memudahkan pengembangan fitur berikutnya.

5. Aturan Validasi Tambahan

Selain ketentuan utama, dikembangkan dua aturan validasi tambahan.

No.

Aturan

Lapisan

Alasan

1

Nama tidak boleh mengandung spasi berulang

View

Berhubungan dengan format input pengguna

2

Jumlah karakter dibatasi maksimal 20

Model

Menjadi aturan bisnis yang harus berlaku untuk semua sumber input

Kedua aturan tersebut merupakan aturan tambahan yang diterapkan untuk meningkatkan konsistensi data dan menjaga pengelolaan karakter.

6. Tabel Pengujian Validasi

Pengujian dilakukan untuk mengetahui apakah sistem mampu menerima data valid dan menolak data yang tidak sesuai aturan.

No.

Input

Hasil Diharapkan

Hasil Nyata

Lapisan

1

Nama kosong

Ditolak

Isi setelah pengujian

View

2

Nama terlalu panjang

Ditolak

Isi setelah pengujian

View

3

Nama mengandung format tidak valid

Ditolak

Isi setelah pengujian

View

4

Nama sudah digunakan

Ditolak

Isi setelah pengujian

View

5

Role tidak dipilih

Ditolak

Isi setelah pengujian

Model

6

Level 0

Ditolak

Isi setelah pengujian

Model

7

MAGE level 61

Ditolak

Isi setelah pengujian

Model

8

Nama valid dan unik

Karakter berhasil ditambahkan

Isi setelah pengujian

View dan Model

9

Jumlah karakter melebihi 20

Ditolak

Isi setelah pengujian

Model

10

Nama memiliki spasi berulang

Ditolak

Isi setelah pengujian

View

Catatan: Kolom hasil nyata harus diisi berdasarkan pengujian aplikasi yang benar-benar dilakukan. Jika hasil berbeda dari harapan, lakukan pemeriksaan pada aturan validasi dan dokumentasikan tindakan perbaikannya.

# 7. Screenshot Implementasi

7.1 Error Nama Kosong

Menunjukkan pesan validasi ketika pengguna mencoba menambahkan karakter tanpa mengisi nama.
![ERROR](error.png)


7.2 Error Nama Duplikat

Menunjukkan pesan ketika pengguna memasukkan nama karakter yang sudah terdapat dalam daftar.
![NAMA](<NAMA ERROR.png>)


7.3 Berhasil Menambahkan Karakter

Menunjukkan tampilan aplikasi setelah karakter berhasil ditambahkan dan daftar karakter diperbarui.
![DITAMBAHKAN](<CHARACTER DITAMBAHKAN.png>)


# 8. Pembaruan Tampilan dengan refreshList()

Setelah karakter berhasil ditambahkan, daftar karakter diperbarui menggunakan method refreshList().

Method tersebut bertugas mengambil data terbaru dari CharacterManager dan menampilkan kembali kartu karakter pada MainWindow.

Setelah komponen diperbarui, aplikasi memanggil:

cardsPanel.revalidate();
cardsPanel.repaint();

revalidate() digunakan untuk memperbarui tata letak komponen, sedangkan repaint() digunakan untuk menggambar ulang tampilan agar karakter baru langsung terlihat.

# 9. Analisis Kompromi Sementara

Pada Sprint #6, implementasi masih menggunakan ActionListener secara sederhana untuk menangani interaksi pengguna. Pemanggilan manager.addCharacter() juga masih dilakukan langsung dari View setelah input divalidasi. Pendekatan ini digunakan agar integrasi form dan Model dapat berjalan dengan baik selama tahap pembelajaran. Namun, cara tersebut belum sepenuhnya memisahkan tanggung jawab berdasarkan MVC. Pada Pertemuan 9, pemisahan proses melalui Controller diharapkan dapat membuat alur komunikasi antara View dan Model menjadi lebih terstruktur.

# 10. Dokumentasi Analisis Google Docs
[TP14] (https://docs.google.com/document/d/1HWI3337VprMgirrWta0_twFVFQPSeiR6KLDP8boiOAs/edit?usp=drive_link)

## 11. Riwayat Pengembangan (Conventional Commits)

Pengembangan Sprint #6 dilakukan secara bertahap agar setiap perubahan dapat diperiksa melalui riwayat Git.

Contoh urutan commit:

git add src/com/unpri/charactermanager/model/
git commit -m "feat(model): add character validation rules"

git add src/com/unpri/charactermanager/model/CharacterManager.java
git commit -m "feat(model): add duplicate name checking"

git add src/com/unpri/charactermanager/view/AppTheme.java
git commit -m "style(view): update application theme"

git add src/com/unpri/charactermanager/view/CharacterFormPanel.java
git commit -m "feat(view): implement character input form"

git add src/com/unpri/charactermanager/view/MainWindow.java src/com/unpri/charactermanager/Main.java
git commit -m "feat(view): integrate form and refresh character list"

git add README.md Screenshot/
git commit -m "docs: document sprint 6 validation and testing"

Perintah tersebut merupakan contoh tahapan commit. Sesuaikan dengan file dan perubahan yang benar-benar sudah dikerjakan.

## 12. Kesimpulan

Pada Sprint #6, Character Manager dikembangkan dengan menambahkan form input, validasi berlapis, serta integrasi antara View dan Model.

Validasi pada View membantu pengguna memasukkan data dengan benar, sedangkan validasi pada Model memastikan aturan bisnis tetap diterapkan pada seluruh sumber data.

Penambahan aturan khusus MAGE, pemeriksaan nama duplikat, dan pembaruan daftar karakter melalui refreshList() menjadi bagian dari peningkatan kualitas aplikasi.

Melalui pengembangan ini, pemahaman mengenai pemilihan komponen Swing, validasi input, penanganan kesalahan, serta pemisahan tanggung jawab MVC dapat diterapkan secara langsung pada project Character Manager.

Character Manager — Sprint #6
Java Visual (SIH-6406)
Universitas Prima Indonesia
Fakultas Sains dan Teknologi