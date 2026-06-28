-- LabPC Database Schema
-- Jalankan script ini jika tabel belum ada

CREATE DATABASE IF NOT EXISTS labpc_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE labpc_db;

-- Tabel PC
CREATE TABLE IF NOT EXISTS pc (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kode_pc VARCHAR(20) NOT NULL UNIQUE,
    status ENUM('TERSEDIA','DIPINJAM','MAINTENANCE') NOT NULL DEFAULT 'TERSEDIA',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel Peminjam
CREATE TABLE IF NOT EXISTS peminjam (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nim VARCHAR(20) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel Peminjaman
CREATE TABLE IF NOT EXISTS peminjaman (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pc_id INT NOT NULL,
    peminjam_id INT NOT NULL,
    waktu_mulai DATETIME NOT NULL,
    durasi_jam INT NOT NULL,
    keperluan VARCHAR(255),
    waktu_selesai DATETIME,
    status ENUM('AKTIF','SELESAI') NOT NULL DEFAULT 'AKTIF',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pc FOREIGN KEY (pc_id) REFERENCES pc(id),
    CONSTRAINT fk_peminjam FOREIGN KEY (peminjam_id) REFERENCES peminjam(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Contoh data awal
INSERT IGNORE INTO pc (kode_pc, status) VALUES
    ('PC-01', 'TERSEDIA'),
    ('PC-02', 'TERSEDIA'),
    ('PC-03', 'MAINTENANCE');

INSERT IGNORE INTO peminjam (nim, nama) VALUES
    ('12345001', 'Budi Santoso'),
    ('12345002', 'Siti Rahayu');
