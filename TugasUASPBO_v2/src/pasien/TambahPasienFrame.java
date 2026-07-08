package pasien;

import koneksi.Koneksi;
import util.ModernButton;
import util.Warna;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class TambahPasienFrame extends JFrame {

    private JTextField txtNama, txtAlamat, txtNoHp;
    private JComboBox<String> cbJenisKelamin;
    private final TampilPasienFrame parent;
    private final int idPasienEdit; // -1 jika mode tambah data baru

    public TambahPasienFrame(TampilPasienFrame parent, int idPasienEdit) {
        this.parent = parent;
        this.idPasienEdit = idPasienEdit;

        boolean modeEdit = idPasienEdit != -1;

        setTitle(modeEdit ? "Edit Data Pasien" : "Tambah Data Pasien");
        setSize(420, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        JLabel lblJudul = new JLabel((modeEdit ? "\u270F\uFE0F  EDIT" : "\u2795  TAMBAH") + " PASIEN");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(20, 15, 320, 28);
        add(lblJudul);

        JLabel lblNama = new JLabel("Nama Pasien");
        lblNama.setForeground(Warna.TEXT_MUTED);
        lblNama.setBounds(20, 65, 120, 25);
        add(lblNama);
        txtNama = buatTextField();
        txtNama.setBounds(150, 63, 230, 30);
        add(txtNama);

        JLabel lblJk = new JLabel("Jenis Kelamin");
        lblJk.setForeground(Warna.TEXT_MUTED);
        lblJk.setBounds(20, 105, 120, 25);
        add(lblJk);
        cbJenisKelamin = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
        cbJenisKelamin.setBounds(150, 103, 230, 30);
        add(cbJenisKelamin);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setForeground(Warna.TEXT_MUTED);
        lblAlamat.setBounds(20, 145, 120, 25);
        add(lblAlamat);
        txtAlamat = buatTextField();
        txtAlamat.setBounds(150, 143, 230, 30);
        add(txtAlamat);

        JLabel lblNoHp = new JLabel("No. HP");
        lblNoHp.setForeground(Warna.TEXT_MUTED);
        lblNoHp.setBounds(20, 185, 120, 25);
        add(lblNoHp);
        txtNoHp = buatTextField();
        txtNoHp.setBounds(150, 183, 230, 30);
        add(txtNoHp);

        ModernButton btnSimpan = new ModernButton(modeEdit ? "Update" : "Simpan", Warna.PRIMARY);
        btnSimpan.setBounds(150, 240, 105, 36);
        add(btnSimpan);

        ModernButton btnBatal = new ModernButton("Batal", Warna.TEXT_MUTED);
        btnBatal.setBounds(265, 240, 105, 36);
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

    private void muatDataLama() {
        String sql = "SELECT * FROM pasien WHERE id_pasien=?";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPasienEdit);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    txtNama.setText(rs.getString("nama_pasien"));
                    cbJenisKelamin.setSelectedItem(rs.getString("jenis_kelamin"));
                    txtAlamat.setText(rs.getString("alamat"));
                    txtNoHp.setText(rs.getString("no_hp"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void simpanData() {
        String nama = txtNama.getText().trim();
        String jk = (String) cbJenisKelamin.getSelectedItem();
        String alamat = txtAlamat.getText().trim();
        String noHp = txtNoHp.getText().trim();

        if (nama.isEmpty() || noHp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan No. HP wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql;
        if (idPasienEdit == -1) {
            sql = "INSERT INTO pasien (nama_pasien, jenis_kelamin, alamat, no_hp) VALUES (?, ?, ?, ?)";
        } else {
            sql = "UPDATE pasien SET nama_pasien=?, jenis_kelamin=?, alamat=?, no_hp=? WHERE id_pasien=?";
        }

        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, jk);
            ps.setString(3, alamat);
            ps.setString(4, noHp);
            if (idPasienEdit != -1) {
                ps.setInt(5, idPasienEdit);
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
