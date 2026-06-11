-- 1. Membuat Database
CREATE DATABASE IF NOT EXISTS db_game_space;
USE db_game_space;

-- 2. Membuat Tabel tbenefit
-- Tabel ini menyimpan data statistik pemain sesuai spesifikasi tugas
CREATE TABLE IF NOT EXISTS tbenefit (
    -- Username sebagai Primary Key agar tidak ada duplikasi user
    username VARCHAR(50) NOT NULL,
    
    -- Skor total yang didapat dari mengalahkan musuh
    score INT DEFAULT 0,
    
    -- Jumlah peluru musuh yang meleset (statistik pencapaian)
    missed_bullets INT DEFAULT 0,
    
    -- Sisa peluru yang dimiliki pemain saat permainan berakhir
    remaining_ammo INT DEFAULT 0,
    
    -- Level terakhir yang dicapai pemain (Opsional, untuk melengkapi data)
    last_level INT DEFAULT 1,
    
    PRIMARY KEY (username)
) ENGINE=InnoDB;

-- 3. Data Contoh (Opsional)
-- Menambahkan data awal agar tabel tidak kosong saat pertama kali dijalankan
INSERT INTO tbenefit (username, score, missed_bullets, remaining_ammo, last_level) 
VALUES 
('Starship_Luke', 1200, 15, 5, 2),
('Space_Ranger', 2500, 30, 10, 3),
('Alien_Destroyer', 500, 5, 2, 1);