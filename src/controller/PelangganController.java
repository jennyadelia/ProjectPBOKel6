package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Pelanggan;
import util.Koneksi;

public class PelangganController {

    public List<Pelanggan> getAll() throws SQLException {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan ORDER BY id DESC";
        try (Statement st = Koneksi.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Pelanggan(rs.getInt("id"), rs.getString("nama"),
                        rs.getString("alamat"), rs.getString("no_hp")));
            }
        }
        return list;
    }

    public void tambah(Pelanggan p) throws SQLException {
        String sql = "INSERT INTO pelanggan(nama, alamat, no_hp) VALUES (?,?,?)";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getAlamat());
            ps.setString(3, p.getNoHp());
            ps.executeUpdate();
        }
    }

    public void ubah(Pelanggan p) throws SQLException {
        String sql = "UPDATE pelanggan SET nama=?, alamat=?, no_hp=? WHERE id=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getAlamat());
            ps.setString(3, p.getNoHp());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        }
    }

    public void hapus(int id) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement("DELETE FROM pelanggan WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
