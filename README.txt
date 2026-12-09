APLIKASI MANAJEMEN LAUNDRY  (Java Swing + MySQL, arsitektur MVC)

STRUKTUR
  src/model       -> Pelanggan, Pesanan
  src/view        -> MainView, PelangganView, PesananView
  src/controller  -> PelangganController, PesananController (logika CRUD)
  src/util        -> Koneksi (JDBC, buat DB & tabel otomatis)

CARA MENJALANKAN
1. Install JDK 11+ dan XAMPP. Start MySQL di XAMPP.
2. Download MySQL Connector/J, taruh di folder lib/ dengan nama mysql-connector-j.jar
3. Jalankan:
     Windows : klik dua kali run.bat
     Linux/Mac: ./run.sh
   ATAU lewat NetBeans: File > Open Project > pilih folder LaundryApp > tekan F6.

Database db_laundry dan tabelnya dibuat otomatis. Jika MySQL punya password,
ubah USER/PASS di src/util/Koneksi.java.
