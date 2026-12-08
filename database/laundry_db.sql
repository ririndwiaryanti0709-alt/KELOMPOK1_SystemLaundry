CREATE DATABASE IF NOT EXISTS laundry_db;
USE laundry_db;

DROP TABLE IF EXISTS tb_transaksi;
DROP TABLE IF EXISTS tb_layanan;
DROP TABLE IF EXISTS tb_pelanggan;

CREATE TABLE tb_pelanggan (
    id_pelanggan INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    alamat TEXT NOT NULL,
    no_telp VARCHAR(20) NOT NULL
);

CREATE TABLE tb_layanan (
    id_layanan INT AUTO_INCREMENT PRIMARY KEY,
    nama_layanan VARCHAR(60) NOT NULL UNIQUE,
    harga_per_kg DECIMAL(12,2) NOT NULL CHECK (harga_per_kg >= 0)
);

CREATE TABLE tb_transaksi (
    id_transaksi INT AUTO_INCREMENT PRIMARY KEY,
    id_pelanggan INT NOT NULL,
    id_layanan INT NOT NULL,
    tanggal DATE NOT NULL,
    berat_kg DECIMAL(8,2) NOT NULL CHECK (berat_kg > 0),
    harga_per_kg DECIMAL(12,2) NOT NULL,
    status ENUM('Diproses','Dicuci','Siap Diambil','Selesai') NOT NULL DEFAULT 'Diproses',
    CONSTRAINT fk_transaksi_pelanggan FOREIGN KEY (id_pelanggan)
        REFERENCES tb_pelanggan(id_pelanggan) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_transaksi_layanan FOREIGN KEY (id_layanan)
        REFERENCES tb_layanan(id_layanan) ON UPDATE CASCADE ON DELETE RESTRICT
);

INSERT INTO tb_layanan (nama_layanan, harga_per_kg) VALUES
('Cuci Kering', 6000),
('Cuci Setrika', 7000),
('Express', 10000);

INSERT INTO tb_pelanggan (nama, alamat, no_telp) VALUES
('Alya Putri', 'Jl. Melati No. 10', '081234567890'),
('Bima Pratama', 'Jl. Mawar No. 5', '082345678901');

INSERT INTO tb_transaksi (id_pelanggan, id_layanan, tanggal, berat_kg, harga_per_kg, status) VALUES
(1, 2, CURDATE(), 3.00, 7000, 'Diproses'),
(2, 1, CURDATE(), 2.50, 6000, 'Siap Diambil');
