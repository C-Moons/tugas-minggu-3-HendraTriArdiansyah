# Proyek Uji Otomasi Selenium - Ujian Minggu 03

Proyek ini berisi skrip uji UI otomatis untuk aplikasi web, yang dikembangkan menggunakan Selenium dan Java.

## Deskripsi

Tujuan utama dari proyek ini adalah untuk mendemonstrasikan kerangka kerja dasar untuk otomasi pengujian UI. Proyek ini menggunakan pola desain _Page Object Model_ (POM) untuk menciptakan _test suite_ yang terukur dan mudah dipelihara. Pengujian ini mencakup fungsionalitas login pada aplikasi target.

## Prasyarat

Sebelum memulai, pastikan Anda telah menginstal perangkat lunak berikut:
- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) (Versi 21 atau lebih tinggi, sesuai yang tertera di `pom.xml`)
- [Apache Maven](https://maven.apache.org/download.cgi)

## Instalasi

1. **_Clone_ repositori:**
   ```bash
   git clone <url-repositori-anda>
   cd ujian-minggu03
   ```

2. **Instal dependensi:**
   Maven akan menangani instalasi semua dependensi proyek. Anda dapat memicunya secara manual dengan menjalankan:
   ```bash
   mvn install
   ```

## Cara Menjalankan Tes

Proyek ini dikonfigurasi untuk menjalankan tes menggunakan _plugin_ Maven Surefire, yang mengeksekusi _test suite_ yang didefinisikan di `src/test/resources/testng.xml`.

Untuk menjalankan seluruh rangkaian tes, jalankan perintah berikut dari direktori utama proyek:
```bash
mvn test
```
Laporan hasil tes akan dibuat di dalam direktori `target/surefire-reports`.

## Kerangka Kerja dan Alat

- **Selenium WebDriver:** Untuk otomasi peramban (_browser_).
- **TestNG:** Sebagai kerangka kerja pengujian untuk mengelola kasus uji, _suite_, dan _assertion_.
- **Apache Maven:** Untuk manajemen _build_ dan dependensi proyek.
- **Page Object Model (POM):** Pola desain yang digunakan untuk menyusun kode pengujian. Setiap halaman aplikasi diwakili oleh kelas Java yang sesuai (`LoginPage`, `InventoryPage`), yang mengenkapsulasi elemen dan interaksi pengguna di halaman tersebut. Hal ini membuat pengujian lebih bersih dan mudah dipelihara.

### Struktur Proyek

- `src/main/java`: Berisi kode utama aplikasi (jika ada).
- `src/test/java`: Berisi semua kode yang terkait dengan pengujian.
  - `com/juaracoding/hendra/labs/`: _Package_ dasar untuk pengujian.
    - `LoginTest.java`: Kelas pengujian untuk fungsionalitas login.
    - `InventoryTest.java`: Kelas pengujian untuk fungsionalitas inventaris.
    - `pages/`: Berisi kelas-kelas _Page Object_.
    - `BaseTest.java`: Kelas dasar untuk pengaturan dan penutupan (_setup_ dan _teardown_) pengujian yang umum, seperti inisialisasi WebDriver.
- `src/test/resources/testng.xml`: File konfigurasi TestNG _suite_, yang mendefinisikan tes mana yang akan dijalankan.
- `pom.xml`: File Maven _Project Object Model_, yang mendefinisikan dependensi proyek, _plugin_, dan pengaturan _build_.
