package pemeriksaan;

import koneksi.Koneksi;
import util.ModernButton;
import util.Warna;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class TambahPemeriksaanFrame extends JFrame {

    private JComboBox<ItemPasien> cbPasien;
    private JComboBox<ItemDokter> cbDokter;
    private JSpinner spTanggal;
    private JTextField txtKeluhan, txtDiagnosa;
    private final TampilPemeriksaanFrame parent;
    private final int idPeriksaEdit; // -1 jika mode tambah data baru
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public TambahPemeriksaanFrame(TampilPemeriksaanFrame parent, int idPeriksaEdit) {
        this.parent = parent;
        this.idPeriksaEdit = idPeriksaEdit;

        boolean modeEdit = idPeriksaEdit != -1;

        setTitle(modeEdit ? "Edit Data Pemeriksaan" : "Tambah Data Pemeriksaan");
        setSize(440, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        JLabel lblJudul = new JLabel((modeEdit ? "\u270F\uFE0F  EDIT" : "\u2795  TAMBAH") + " PEMERIKSAAN");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(20, 15, 340, 28);
        add(lblJudul);

        JLabel lblPasien = new JLabel("Pasien");
        lblPasien.setForeground(Warna.TEXT_MUTED);
        lblPasien.setBounds(20, 65, 120, 25);
        add(lblPasien);
        cbPasien = new JComboBox<>();
        cbPasien.setBounds(150, 63, 250, 30);
        add(cbPasien);
        muatComboPasien();

        JLabel lblDokter = new JLabel("Dokter");
        lblDokter.setForeground(Warna.TEXT_MUTED);
        lblDokter.setBounds(20, 105, 120, 25);
        add(lblDokter);
        cbDokter = new JComboBox<>();
        cbDokter.setBounds(150, 103, 250, 30);
        add(cbDokter);
        muatComboDokter();

        JLabel lblTanggal = new JLabel("Tanggal Periksa");
        lblTanggal.setForeground(Warna.TEXT_MUTED);
        lblTanggal.setBounds(20, 145, 120, 25);
        add(lblTanggal);
        spTanggal = new JSpinner(new SpinnerDateModel());
        spTanggal.setEditor(new JSpinner.DateEditor(spTanggal, "yyyy-MM-dd"));
        spTanggal.setBounds(150, 143, 250, 30);
        add(spTanggal);

        JLabel lblKeluhan = new JLabel("Keluhan");
        lblKeluhan.setForeground(Warna.TEXT_MUTED);
        lblKeluhan.setBounds(20, 185, 120, 25);
        add(lblKeluhan);
        txtKeluhan = buatTextField();
        txtKeluhan.setBounds(150, 183, 250, 30);
        add(txtKeluhan);

        JLabel lblDiagnosa = new JLabel("Diagnosa");
        lblDiagnosa.setForeground(Warna.TEXT_MUTED);
        lblDiagnosa.setBounds(20, 225, 120, 25);
        add(lblDiagnosa);
        txtDiagnosa = buatTextField();
        txtDiagnosa.setBounds(150, 223, 250, 30);
        add(txtDiagnosa);

        ModernButton btnSimpan = new ModernButton(modeEdit ? "Update" : "Simpan", Warna.PRIMARY);
        btnSimpan.setBounds(150, 285, 105, 36);
        add(btnSimpan);

        ModernButton btnBatal = new ModernButton("Batal", Warna.TEXT_MUTED);
        btnBatal.setBounds(265, 285, 105, 36);
        add(btnBatal);

        if (modeEdit) {
            muatDataLama();
        }

        btnSimpan.addActionListener(e -> simpanData());
        btnBatal.addActionListener(e -> dispose());
    }

    private JTextField buatTextField() {
        JTextField tf = new JTextField();
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 205, 210)),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        return tf;
    }

    private static class ItemPasien {
        int id;
        String nama;
        ItemPasien(int id, String nama) { this.id = id; this.nama = nama; }
        @Override public String toString() { return nama; }
    }

    private static class ItemDokter {
        int id;
        String nama;
        ItemDokter(int id, String nama) { this.id = id; this.nama = nama; }
        @Override public String toString() { return nama; }
    }

    private void muatComboPasien() {
        String sql = "SELECT id_pasien, nama_pasien FROM pasien ORDER BY nama_pasien";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cbPasien.addItem(new ItemPasien(rs.getInt("id_pasien"), rs.getString("nama_pasien")));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat daftar pasien: " + e.getMessage());
        }
    }

    private void muatComboDokter() {
        String sql = "SELECT id_dokter, nama_dokter FROM dokter ORDER BY nama_dokter";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cbDokter.addItem(new ItemDokter(rs.getInt("id_dokter"), rs.getString("nama_dokter")));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat daftar dokter: " + e.getMessage());
        }
    }

    private void muatDataLama() {
        String sql = "SELECT * FROM pemeriksaan WHERE id_periksa=?";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPeriksaEdit);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int idPasien = rs.getInt("id_pasien");
                    int idDokter = rs.getInt("id_dokter");
                    for (int i = 0; i < cbPasien.getItemCount(); i++) {
                        if (cbPasien.getItemAt(i).id == idPasien) {
                            cbPasien.setSelectedIndex(i);
                            break;
                        }
                    }
                    for (int i = 0; i < cbDokter.getItemCount(); i++) {
                        if (cbDokter.getItemAt(i).id == idDokter) {
                            cbDokter.setSelectedIndex(i);
                            break;
                        }
                    }
                    Date tgl = rs.getDate("tanggal");
                    if (tgl != null) {
                        spTanggal.setValue(tgl);
                    }
                    txtKeluhan.setText(rs.getString("keluhan"));
                    txtDiagnosa.setText(rs.getString("diagnosa"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void simpanData() {
        ItemPasien pasienTerpilih = (ItemPasien) cbPasien.getSelectedItem();
        ItemDokter dokterTerpilih = (ItemDokter) cbDokter.getSelectedItem();
        String tanggal = sdf.format((Date) spTanggal.getValue());
        String keluhan = txtKeluhan.getText().trim();
        String diagnosa = txtDiagnosa.getText().trim();

        if (pasienTerpilih == null || dokterTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Data pasien/dokter belum ada. Tambahkan data pasien dan dokter terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keluhan wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql;
        if (idPeriksaEdit == -1) {
            sql = "INSERT INTO pemeriksaan (id_pasien, id_dokter, tanggal, keluhan, diagnosa) "
                    + "VALUES (?, ?, ?, ?, ?)";
        } else {
            sql = "UPDATE pemeriksaan SET id_pasien=?, id_dokter=?, tanggal=?, keluhan=?, diagnosa=? "
                    + "WHERE id_periksa=?";
        }

        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pasienTerpilih.id);
            ps.setInt(2, dokterTerpilih.id);
            ps.setString(3, tanggal);
            ps.setString(4, keluhan);
            ps.setString(5, diagnosa);
            if (idPeriksaEdit != -1) {
                ps.setInt(6, idPeriksaEdit);
            }
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            parent.muatData("");
            dispose();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
