package view;

import controller.PelangganController;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Pelanggan;

public class PelangganView extends JFrame {
    private final PelangganController ctrl = new PelangganController();
    private final JTextField txtNama = new JTextField(20);
    private final JTextField txtAlamat = new JTextField(20);
    private final JTextField txtHp = new JTextField(20);
    private final JTable tblPelanggan = new JTable();
    private int selectedId = -1;

    public PelangganView() {
        setTitle("Data Pelanggan");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Pelanggan"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.anchor = GridBagConstraints.WEST;
        String[] lbl = {"Nama", "Alamat", "No HP"};
        JTextField[] fld = {txtNama, txtAlamat, txtHp};
        for (int i = 0; i < 3; i++) {
            g.gridx = 0; g.gridy = i; form.add(new JLabel(lbl[i]), g);
            g.gridx = 1; form.add(fld[i], g);
        }

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btns.add(btnTambah); btns.add(btnUbah); btns.add(btnHapus); btns.add(btnBersih);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2; form.add(btns, g);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblPelanggan), BorderLayout.CENTER);

        btnTambah.addActionListener(e -> {
            if (!valid()) return;
            try {
                ctrl.tambah(new Pelanggan(0, txtNama.getText().trim(), txtAlamat.getText().trim(), txtHp.getText().trim()));
                loadTable(); bersih();
            } catch (Exception ex) { error(ex); }
        });
        btnUbah.addActionListener(e -> {
            if (selectedId < 0) { info("Pilih data di tabel dulu."); return; }
            if (!valid()) return;
            try {
                ctrl.ubah(new Pelanggan(selectedId, txtNama.getText().trim(), txtAlamat.getText().trim(), txtHp.getText().trim()));
                loadTable(); bersih();
            } catch (Exception ex) { error(ex); }
        });
        btnHapus.addActionListener(e -> {
            if (selectedId < 0) { info("Pilih data di tabel dulu."); return; }
            if (JOptionPane.showConfirmDialog(this,
                    "Hapus pelanggan ini? Pesanannya ikut terhapus.", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try { ctrl.hapus(selectedId); loadTable(); bersih(); }
                catch (Exception ex) { error(ex); }
            }
        });
        btnBersih.addActionListener(e -> bersih());

        tblPelanggan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPelanggan.getSelectionModel().addListSelectionListener(e -> {
            int r = tblPelanggan.getSelectedRow();
            if (e.getValueIsAdjusting() || r < 0) return;
            selectedId = (int) tblPelanggan.getValueAt(r, 0);
            txtNama.setText(str(tblPelanggan.getValueAt(r, 1)));
            txtAlamat.setText(str(tblPelanggan.getValueAt(r, 2)));
            txtHp.setText(str(tblPelanggan.getValueAt(r, 3)));
        });

        loadTable();
    }

    private String str(Object o) { return o == null ? "" : o.toString(); }

    private boolean valid() {
        if (txtNama.getText().trim().isEmpty()) { info("Nama wajib diisi."); return false; }
        return true;
    }

    private void loadTable() {
        DefaultTableModel m = new DefaultTableModel(new String[]{"ID", "Nama", "Alamat", "No HP"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        try {
            for (Pelanggan p : ctrl.getAll())
                m.addRow(new Object[]{p.getId(), p.getNama(), p.getAlamat(), p.getNoHp()});
        } catch (Exception ex) { error(ex); }
        tblPelanggan.setModel(m);
    }

    private void bersih() {
        txtNama.setText(""); txtAlamat.setText(""); txtHp.setText("");
        selectedId = -1;
        tblPelanggan.clearSelection();
    }

    private void info(String s) { JOptionPane.showMessageDialog(this, s); }
    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
