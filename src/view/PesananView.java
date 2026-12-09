package view;

import controller.PelangganController;
import controller.PesananController;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Pelanggan;
import model.Pesanan;

public class PesananView extends JFrame {
    private static final String[] LAYANAN = {"Cuci Kering", "Cuci Setrika", "Setrika Saja"};
    private static final double[] HARGA = {6000, 8000, 5000}; // per kg

    private final PesananController ctrl = new PesananController();
    private final PelangganController pelCtrl = new PelangganController();

    private final JComboBox<Pelanggan> cmbPelanggan = new JComboBox<>();
    private final JComboBox<String> cmbLayanan = new JComboBox<>(LAYANAN);
    private final JTextField txtBerat = new JTextField(10);
    private final JTextField txtTotal = new JTextField(10);
    private final JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"Proses", "Selesai", "Diambil"});
    private final JTextField txtTanggal = new JTextField(LocalDate.now().toString(), 10);
    private final JTable tblPesanan = new JTable();
    private int selectedId = -1;

    public PesananView() {
        setTitle("Data Pesanan");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(850, 540);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        txtTotal.setEditable(false);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Pesanan"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.WEST;
        String[] lbl = {"Pelanggan", "Layanan", "Berat (kg)", "Total (Rp)", "Status", "Tanggal (yyyy-mm-dd)"};
        JComponent[] cmp = {cmbPelanggan, cmbLayanan, txtBerat, txtTotal, cmbStatus, txtTanggal};
        for (int i = 0; i < lbl.length; i++) {
            g.gridx = 0; g.gridy = i; form.add(new JLabel(lbl[i]), g);
            g.gridx = 1; form.add(cmp[i], g);
        }

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JButton btnMuat = new JButton("Muat Ulang Pelanggan");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btns.add(btnTambah); btns.add(btnUbah); btns.add(btnHapus); btns.add(btnBersih); btns.add(btnMuat);
        g.gridx = 0; g.gridy = lbl.length; g.gridwidth = 2; form.add(btns, g);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblPesanan), BorderLayout.CENTER);

        // hitung total otomatis
        cmbLayanan.addActionListener(e -> hitung());
        txtBerat.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override public void keyReleased(java.awt.event.KeyEvent e) { hitung(); }
        });

        btnTambah.addActionListener(e -> {
            Pesanan p = ambilForm();
            if (p == null) return;
            try { ctrl.tambah(p); loadTable(); bersih(); } catch (Exception ex) { error(ex); }
        });
        btnUbah.addActionListener(e -> {
            if (selectedId < 0) { info("Pilih data di tabel dulu."); return; }
            Pesanan p = ambilForm();
            if (p == null) return;
            p.setId(selectedId);
            try { ctrl.ubah(p); loadTable(); bersih(); } catch (Exception ex) { error(ex); }
        });
        btnHapus.addActionListener(e -> {
            if (selectedId < 0) { info("Pilih data di tabel dulu."); return; }
            if (JOptionPane.showConfirmDialog(this, "Hapus pesanan ini?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try { ctrl.hapus(selectedId); loadTable(); bersih(); } catch (Exception ex) { error(ex); }
            }
        });
        btnBersih.addActionListener(e -> bersih());
        btnMuat.addActionListener(e -> loadPelanggan());

        tblPesanan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPesanan.getSelectionModel().addListSelectionListener(e -> {
            int r = tblPesanan.getSelectedRow();
            if (e.getValueIsAdjusting() || r < 0) return;
            selectedId = (int) tblPesanan.getValueAt(r, 0);
            String nama = tblPesanan.getValueAt(r, 1).toString();
            for (int i = 0; i < cmbPelanggan.getItemCount(); i++)
                if (cmbPelanggan.getItemAt(i).getNama().equals(nama)) { cmbPelanggan.setSelectedIndex(i); break; }
            cmbLayanan.setSelectedItem(tblPesanan.getValueAt(r, 2).toString());
            txtBerat.setText(tblPesanan.getValueAt(r, 3).toString());
            txtTotal.setText(tblPesanan.getValueAt(r, 4).toString());
            cmbStatus.setSelectedItem(tblPesanan.getValueAt(r, 5).toString());
            txtTanggal.setText(String.valueOf(tblPesanan.getValueAt(r, 6)));
        });

        loadPelanggan();
        loadTable();
    }

    private void hitung() {
        try {
            double berat = Double.parseDouble(txtBerat.getText().trim().replace(',', '.'));
            txtTotal.setText(String.valueOf(berat * HARGA[cmbLayanan.getSelectedIndex()]));
        } catch (NumberFormatException ex) {
            txtTotal.setText("");
        }
    }

    private Pesanan ambilForm() {
        Pelanggan pl = (Pelanggan) cmbPelanggan.getSelectedItem();
        if (pl == null) { info("Belum ada pelanggan. Isi data pelanggan dulu."); return null; }
        double berat;
        try {
            berat = Double.parseDouble(txtBerat.getText().trim().replace(',', '.'));
            if (berat <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) { info("Berat harus berupa angka lebih dari 0."); return null; }
        try { LocalDate.parse(txtTanggal.getText().trim()); }
        catch (Exception ex) { info("Format tanggal harus yyyy-mm-dd."); return null; }
        double total = berat * HARGA[cmbLayanan.getSelectedIndex()];
        return new Pesanan(0, pl.getId(), pl.getNama(), (String) cmbLayanan.getSelectedItem(),
                berat, total, (String) cmbStatus.getSelectedItem(), txtTanggal.getText().trim());
    }

    private void loadPelanggan() {
        cmbPelanggan.removeAllItems();
        try { for (Pelanggan p : pelCtrl.getAll()) cmbPelanggan.addItem(p); }
        catch (Exception ex) { error(ex); }
    }

    private void loadTable() {
        DefaultTableModel m = new DefaultTableModel(
                new String[]{"ID", "Pelanggan", "Layanan", "Berat", "Total", "Status", "Tanggal"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        try {
            for (Pesanan p : ctrl.getAll())
                m.addRow(new Object[]{p.getId(), p.getNamaPelanggan(), p.getJenisLayanan(),
                        p.getBerat(), p.getTotal(), p.getStatus(), p.getTglMasuk()});
        } catch (Exception ex) { error(ex); }
        tblPesanan.setModel(m);
    }

    private void bersih() {
        txtBerat.setText(""); txtTotal.setText("");
        txtTanggal.setText(LocalDate.now().toString());
        cmbStatus.setSelectedIndex(0);
        selectedId = -1;
        tblPesanan.clearSelection();
    }

    private void info(String s) { JOptionPane.showMessageDialog(this, s); }
    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
