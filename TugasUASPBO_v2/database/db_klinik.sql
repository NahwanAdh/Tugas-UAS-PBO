-- =========================================================
-- Database : db_klinik
-- Project  : Tugas UAS PBO
-- Tabel    : dokter, pasien, pemeriksaan
-- =========================================================

CREATE DATABASE IF NOT EXISTS db_klinik;
USE db_klinik;

CREATE TABLE dokter (
    id_dokter INT AUTO_INCREMENT PRIMARY KEY,
    nama_dokter VARCHAR(100),
    spesialis VARCHAR(100),
    no_hp VARCHAR(20)
);

CREATE TABLE pasien (
    id_pasien INT AUTO_INCREMENT PRIMARY KEY,
    nama_pasien VARCHAR(100),
    jenis_kelamin VARCHAR(20),
    alamat VARCHAR(150),
    no_hp VARCHAR(20)
);

CREATE TABLE pemeriksaan (
    id_periksa INT AUTO_INCREMENT PRIMARY KEY,
    id_pasien INT,
    id_dokter INT,
    tanggal DATE,
    keluhan VARCHAR(200),
    diagnosa VARCHAR(200),

    FOREIGN KEY (id_pasien) REFERENCES pasien(id_pasien),
    FOREIGN KEY (id_dokter) REFERENCES dokter(id_dokter)
);

-- Contoh data supaya aplikasi tidak kosong saat pertama dicoba
INSERT INTO dokter (nama_dokter, spesialis, no_hp) VALUES
('dr. Andi Saputra', 'Umum', '081234567890'),
('dr. Siti Rahma, Sp.A', 'Anak', '081234567891');

INSERT INTO pasien (nama_pasien, jenis_kelamin, alamat, no_hp) VALUES
('Rina Wijaya', 'Perempuan', 'Jl. Mawar No. 10, Banjarmasin', '081211112222'),
('Fajar Nugroho', 'Laki-laki', 'Jl. Melati No. 5, Banjarmasin', '081233334444');

INSERT INTO pemeriksaan (id_pasien, id_dokter, tanggal, keluhan, diagnosa) VALUES
(1, 1, '2026-07-01', 'Demam dan batuk', 'Flu ringan'),
(2, 2, '2026-07-03', 'Sakit perut', 'Gastritis');
