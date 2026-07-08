package pemeriksaan;

import koneksi.Koneksi;
import util.ModernButton;
import util.TabelStyle;
import util.Warna;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TampilPemeriksaanFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField txtCari;

    public TampilPemeriksaanFrame() {
        setTitle("Data Pemeriksaan");
        setSize(880, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        JLabel lblJudul = new JLabel("\uD83D\uDCCB  Data Pemeriksaan");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(20, 15, 320, 30);
        add(lblJudul);

        txtCari = new JTextField();
        txtCari.setBounds(20, 55, 250, 32);
        txtCari.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 205, 210)),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        add(txtCari);

        ModernButton btnCari = new ModernButton("Cari", Warna.PRIMARY);
        btnCari.setBounds(280, 55, 80, 32);
        add(btnCari);

        ModernButton btnTambah = new ModernButton("+ Tambah", Warna.SUCCESS);
        btnTambah.setBounds(620, 55, 110, 32);
        add(btnTambah);

        ModernButton btnRefresh = new ModernButton("Refresh", Warna.TEXT_MUTED);
        btnRefresh.setBounds(740, 55, 110, 32);
        add(btnRefresh);

        model = new DefaultTableModel(new Object[]{"ID Periksa", "Nama Pasien", "Nama Dokter",
            "Tanggal", "Keluhan", "Diagnosa"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(model);
        TabelStyle.terapkan(table);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 100, 830, 230);
        add(scroll);

        ModernButton btnEdit = new ModernButton("Edit Data Terpilih", Warna.PRIMARY);
        btnEdit.setBounds(20, 345, 190, 34);
        add(btnEdit);

        ModernButton btnHapus = new ModernButton("Hapus Data Terpilih", Warna.DANGER);
        btnHapus.setBounds(220, 345, 190, 34);
        add(btnHapus);

        btnTambah.addActionListener(e -> new TambahPemeriksaanFrame(this, -1).setVisible(true));

        btnCari.addActionListener(e -> muatData(txtCari.getText().trim()));
        txtCari.addActionListener(e -> muatData(txtCari.getText().trim()));

        btnRefresh.addActionListener(e -> {
            txtCari.setText("");
            muatData("");
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit terlebih dahulu!");
                return;
            }
            int idPeriksa = (int) model.getValueAt(row, 0);
            new TambahPemeriksaanFrame(this, idPeriksa).setVisible(true);
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus terlebih dahulu!");
                return;
            }
            int idPeriksa = (int) model.getValueAt(row, 0);
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                hapusData(idPeriksa);
            }
        });

        muatData("");
    }

    public void muatData(String keyword) {
        model.setRowCount(0);
        String sql = "SELECT pm.id_periksa, ps.nama_pasien, dk.nama_dokter, pm.tanggal, pm.keluhan, pm.diagnosa "
                + "FROM pemeriksaan pm "
                + "JOIN pasien ps ON pm.id_pasien = ps.id_pasien "
                + "JOIN dokter dk ON pm.id_dokter = dk.id_dokter "
                + "WHERE ps.nama_pasien LIKE ? OR dk.nama_dokter LIKE ? "
                + "ORDER BY pm.id_periksa";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_periksa"),
                        rs.getString("nama_pasien"),
                        rs.getString("nama_dokter"),
                        rs.getDate("tanggal"),
                        rs.getString("keluhan"),
                        rs.getString("diagnosa")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data pemeriksaan: " + e.getMessage());
        }
    }

    private void hapusData(int idPeriksa) {
        String sql = "DELETE FROM pemeriksaan WHERE id_periksa=?";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPeriksa);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            muatData("");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
        }
    }
}
