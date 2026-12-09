package model;

public class Pesanan {
    private int id, idPelanggan;
    private String namaPelanggan, jenisLayanan, status, tglMasuk;
    private double berat, total;

    public Pesanan() {}

    public Pesanan(int id, int idPelanggan, String namaPelanggan, String jenisLayanan,
                   double berat, double total, String status, String tglMasuk) {
        this.id = id; this.idPelanggan = idPelanggan; this.namaPelanggan = namaPelanggan;
        this.jenisLayanan = jenisLayanan; this.berat = berat; this.total = total;
        this.status = status; this.tglMasuk = tglMasuk;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdPelanggan() { return idPelanggan; }
    public void setIdPelanggan(int idPelanggan) { this.idPelanggan = idPelanggan; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }
    public String getJenisLayanan() { return jenisLayanan; }
    public void setJenisLayanan(String jenisLayanan) { this.jenisLayanan = jenisLayanan; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTglMasuk() { return tglMasuk; }
    public void setTglMasuk(String tglMasuk) { this.tglMasuk = tglMasuk; }
    public double getBerat() { return berat; }
    public void setBerat(double berat) { this.berat = berat; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
