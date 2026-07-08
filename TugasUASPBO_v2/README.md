# Tugas UAS PBO - Aplikasi Klinik

Project NetBeans (Java Swing + MySQL) untuk tugas UAS Pemrograman Berbasis Objek.
Tabel: dokter, pasien, pemeriksaan (pemeriksaan berelasi ke pasien & dokter).

## Cara membuka di NetBeans

1. Buka NetBeans -> File -> Open Project -> pilih folder `TugasUASPBO` ini
   (folder yang berisi file `build.xml`, jangan pilih folder `src` saja).
2. Download MySQL Connector/J, taruh file jar-nya di folder `lib/`
   dengan nama `mysql-connector-j.jar` (lihat `lib/BACA_INI.txt`).
3. Buka MySQL (XAMPP/Laragon/dll), jalankan file `database/db_klinik.sql`
   untuk membuat database dan tabelnya (sudah termasuk contoh data).
4. Klik kanan project -> Properties -> Run -> pastikan Main Class = `Main`.
5. Jalankan project (F6). MainMenu akan terbuka, dari situ bisa ke
   Data Dokter, Data Pasien, dan Data Pemeriksaan.

## Struktur package

- (default package) -> `Main.java` (entry point aplikasi)
- `koneksi` -> `Koneksi.java` (koneksi ke database, method `getKoneksi()`, sudah termasuk
  perbaikan bug "connection closed")
- `menu` -> `MainMenu.java` (dashboard/menu utama, tampilan sidebar + kartu menu)
- `dokter` -> `TampilDokterFrame.java`, `TambahDokterFrame.java`
- `pasien` -> `TampilPasienFrame.java`, `TambahPasienFrame.java`
- `pemeriksaan` -> `TampilPemeriksaanFrame.java`, `TambahPemeriksaanFrame.java`
- `util` -> **package baru** berisi kelas bantu untuk tampilan:
  - `Warna.java` — palet warna terpusat (ubah di sini untuk ganti tema seluruh aplikasi)
  - `ModernButton.java` — tombol custom pojok membulat + efek hover, tanpa library tambahan
  - `TabelStyle.java` — mempercantik JTable (header berwarna + baris belang/zebra)

## Tentang tampilan baru (v2)

Versi ini sudah didesain ulang supaya lebih modern, tanpa menambah library/jar apapun:

- **Nimbus Look and Feel** diaktifkan di `Main.java` (built-in JDK, bukan tema
  default Windows/Metal yang terlihat lawas).
- **MainMenu** didesain ulang jadi sidebar gelap + kartu menu dengan ikon emoji
  dan efek hover (border kartu berubah warna saat mouse diarahkan).
- Semua tombol di seluruh frame memakai `ModernButton` (pojok membulat, warna
  flat, efek hover) — dipakai lewat satu kelas, jadi konsisten di semua frame.
- Semua JTable memakai `TabelStyle.terapkan(table)` — header biru + baris
  belang (zebra striping) supaya lebih mudah dibaca.
- Skema warna terpusat di `util/Warna.java`, jadi kalau mau ganti warna tema
  aplikasi, cukup ubah di satu file itu saja.

## Catatan

- Password MySQL di `Koneksi.java` diset kosong (`root` tanpa password).
  Sesuaikan dengan konfigurasi MySQL di komputer masing-masing.
- Saat submit tugas, upload folder ini ke GitHub/Google Drive dalam
  keadaan TIDAK dikompres/zip, sesuai instruksi soal.
