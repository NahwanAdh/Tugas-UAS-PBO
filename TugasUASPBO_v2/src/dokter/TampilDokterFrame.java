package dokter;

import koneksi.Koneksi;
import util.ModernButton;
import util.TabelStyle;
import util.Warna;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TampilDokterFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField txtCari;

    public TampilDokterFrame() {
        setTitle("Data Dokter");
        setSize(680, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        JLabel lblJudul = new JLabel("\uD83E\uDE7A  Data Dokter");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(20, 15, 300, 30);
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
        btnTambah.setBounds(420, 55, 110, 32);
        add(btnTambah);

        ModernButton btnRefresh = new ModernButton("Refresh", Warna.TEXT_MUTED);
        btnRefresh.setBounds(540, 55, 110, 32);
        add(btnRefresh);

        model = new DefaultTableModel(new Object[]{"ID Dokter", "Nama Dokter", "Spesialis", "No. HP"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(model);
        TabelStyle.terapkan(table);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 100, 620, 220);
        add(scroll);

        ModernButton btnEdit = new ModernButton("Edit Data Terpilih", Warna.PRIMARY);
        btnEdit.setBounds(20, 335, 190, 34);
        add(btnEdit);

        ModernButton btnHapus = new ModernButton("Hapus Data Terpilih", Warna.DANGER);
        btnHapus.setBounds(220, 335, 190, 34);
        add(btnHapus);

        btnTambah.addActionListener(e -> new TambahDokterFrame(this, -1).setVisible(true));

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
            int idDokter = (int) model.getValueAt(row, 0);
            new TambahDokterFrame(this, idDokter).setVisible(true);
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus terlebih dahulu!");
                return;
            }
            int idDokter = (int) model.getValueAt(row, 0);
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                hapusData(idDokter);
            }
        });

        muatData("");
    }

    public void muatData(String keyword) {
        model.setRowCount(0);
        String sql = "SELECT * FROM dokter WHERE nama_dokter LIKE ? OR spesialis LIKE ? ORDER BY id_dokter";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_dokter"),
                        rs.getString("nama_dokter"),
                        rs.getString("spesialis"),
                        rs.getString("no_hp")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data dokter: " + e.getMessage());
        }
    }

    private void hapusData(int idDokter) {
        String sql = "DELETE FROM dokter WHERE id_dokter=?";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDokter);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            muatData("");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus. Kemungkinan dokter ini masih dipakai di data pemeriksaan.\n" + e.getMessage());
        }
    }
}
