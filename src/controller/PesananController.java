package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Pesanan;
import util.Koneksi;

public class PesananController {

    public List<Pesanan> getAll() throws SQLException {
        List<Pesanan> list = new ArrayList<>();
        String sql = "SELECT p.*, pl.nama FROM pesanan p "
                   + "JOIN pelanggan pl ON p.id_pelanggan = pl.id ORDER BY p.id DESC";
        try (Statement st = Koneksi.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Pesanan(rs.getInt("id"), rs.getInt("id_pelanggan"),
                        rs.getString("nama"), rs.getString("jenis_layanan"),
                        rs.getDouble("berat"), rs.getDouble("total"),
                        rs.getString("status"), rs.getString("tgl_masuk")));
            }
        }
        return list;
    }

    public void tambah(Pesanan p) throws SQLException {
        String sql = "INSERT INTO pesanan(id_pelanggan, jenis_layanan, berat, total, status, tgl_masuk) "
                   + "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, p.getIdPelanggan());
            ps.setString(2, p.getJenisLayanan());
            ps.setDouble(3, p.getBerat());
            ps.setDouble(4, p.getTotal());
            ps.setString(5, p.getStatus());
            ps.setString(6, p.getTglMasuk());
            ps.executeUpdate();
        }
    }

    public void ubah(Pesanan p) throws SQLException {
        String sql = "UPDATE pesanan SET id_pelanggan=?, jenis_layanan=?, berat=?, total=?, "
                   + "status=?, tgl_masuk=? WHERE id=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, p.getIdPelanggan());
            ps.setString(2, p.getJenisLayanan());
            ps.setDouble(3, p.getBerat());
            ps.setDouble(4, p.getTotal());
            ps.setString(5, p.getStatus());
            ps.setString(6, p.getTglMasuk());
            ps.setInt(7, p.getId());
            ps.executeUpdate();
        }
    }

    public void hapus(int id) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement("DELETE FROM pesanan WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
