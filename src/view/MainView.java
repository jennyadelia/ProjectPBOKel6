package view;

import java.awt.*;
import javax.swing.*;

public class MainView extends JFrame {

    public MainView() {
        setTitle("Aplikasi Manajemen Laundry");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("MANAJEMEN LAUNDRY", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 22));
        judul.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(judul, BorderLayout.NORTH);

        JButton btnPelanggan = new JButton("Data Pelanggan");
        JButton btnPesanan = new JButton("Data Pesanan");
        JButton btnKeluar = new JButton("Keluar");
        JPanel p = new JPanel(new GridLayout(3, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 80, 20, 80));
        p.add(btnPelanggan); p.add(btnPesanan); p.add(btnKeluar);
        add(p, BorderLayout.CENTER);

        btnPelanggan.addActionListener(e -> new PelangganView().setVisible(true));
        btnPesanan.addActionListener(e -> new PesananView().setVisible(true));
        btnKeluar.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainView().setVisible(true));
    }
}
