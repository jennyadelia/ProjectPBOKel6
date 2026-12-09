package model;

public class Pelanggan {
    private int id;
    private String nama, alamat, noHp;

    public Pelanggan() {}

    public Pelanggan(int id, String nama, String alamat, String noHp) {
        this.id = id; this.nama = nama; this.alamat = alamat; this.noHp = noHp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    @Override
    public String toString() { return nama; } // tampil di ComboBox
}
