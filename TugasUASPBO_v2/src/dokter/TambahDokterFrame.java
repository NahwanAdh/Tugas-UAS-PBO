package dokter;

import koneksi.Koneksi;
import util.ModernButton;
import util.Warna;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class TambahDokterFrame extends JFrame {

    private JTextField txtNama, txtNoHp;
    private JComboBox<String> cbSpesialis;
    private final TampilDokterFrame parent;
    private final int idDokterEdit; // -1 jika mode tambah data baru

    public TambahDokterFrame(TampilDokterFrame parent, int idDokterEdit) {
        this.parent = parent;
        this.idDokterEdit = idDokterEdit;

        boolean modeEdit = idDokterEdit != -1;

        setTitle(modeEdit ? "Edit Data Dokter" : "Tambah Data Dokter");
        setSize(420, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        JLabel lblJudul = new JLabel((modeEdit ? "\u270F\uFE0F  EDIT" : "\u2795  TAMBAH") + " DOKTER");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(20, 15, 320, 28);
        add(lblJudul);

        JLabel lblNama = new JLabel("Nama Dokter");
        lblNama.setForeground(Warna.TEXT_MUTED);
        lblNama.setBounds(20, 65, 120, 25);
        add(lblNama);
        txtNama = buatTextField();
        txtNama.setBounds(150, 63, 230, 30);
        add(txtNama);

        JLabel lblSpesialis = new JLabel("Spesialis");
        lblSpesialis.setForeground(Warna.TEXT_MUTED);
        lblSpesialis.setBounds(20, 105, 120, 25);
        add(lblSpesialis);
        cbSpesialis = new JComboBox<>(new String[]{"Umum", "Anak", "Penyakit Dalam", "Gigi", "Kandungan", "Mata"});
        cbSpesialis.setEditable(true);
        cbSpesialis.setBounds(150, 103, 230, 30);
        add(cbSpesialis);

        JLabel lblNoHp = new JLabel("No. HP");
        lblNoHp.setForeground(Warna.TEXT_MUTED);
        lblNoHp.setBounds(20, 145, 120, 25);
        add(lblNoHp);
        txtNoHp = buatTextField();
        txtNoHp.setBounds(150, 143, 230, 30);
        add(txtNoHp);

        ModernButton btnSimpan = new ModernButton(modeEdit ? "Update" : "Simpan", Warna.PRIMARY);
        btnSimpan.setBounds(150, 210, 105, 36);
        add(btnSimpan);

        ModernButton btnBatal = new ModernButton("Batal", Warna.TEXT_MUTED);
        btnBatal.setBounds(265, 210, 105, 36);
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
        String sql = "SELECT * FROM dokter WHERE id_dokter=?";
        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDokterEdit);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    txtNama.setText(rs.getString("nama_dokter"));
                    cbSpesialis.setSelectedItem(rs.getString("spesialis"));
                    txtNoHp.setText(rs.getString("no_hp"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void simpanData() {
        String nama = txtNama.getText().trim();
        String spesialis = (String) cbSpesialis.getSelectedItem();
        String noHp = txtNoHp.getText().trim();

        if (nama.isEmpty() || noHp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan No. HP wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql;
        if (idDokterEdit == -1) {
            sql = "INSERT INTO dokter (nama_dokter, spesialis, no_hp) VALUES (?, ?, ?)";
        } else {
            sql = "UPDATE dokter SET nama_dokter=?, spesialis=?, no_hp=? WHERE id_dokter=?";
        }

        try (Connection conn = Koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, spesialis);
            ps.setString(3, noHp);
            if (idDokterEdit != -1) {
                ps.setInt(4, idDokterEdit);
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
