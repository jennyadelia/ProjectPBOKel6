-- Opsional: aplikasi sudah membuat database & tabel otomatis saat pertama dijalankan.
CREATE DATABASE IF NOT EXISTS db_laundry;
USE db_laundry;

CREATE TABLE IF NOT EXISTS pelanggan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(100) NOT NULL,
  alamat VARCHAR(200),
  no_hp VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS pesanan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  id_pelanggan INT NOT NULL,
  jenis_layanan VARCHAR(50),
  berat DOUBLE,
  total DOUBLE,
  status VARCHAR(20) DEFAULT 'Proses',
  tgl_masuk DATE,
  FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id) ON DELETE CASCADE
);
