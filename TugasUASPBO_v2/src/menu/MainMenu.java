package menu;

import dokter.TampilDokterFrame;
import pasien.TampilPasienFrame;
import pemeriksaan.TampilPemeriksaanFrame;
import util.ModernButton;
import util.Warna;
import java.awt.*;
import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Aplikasi Klinik - Menu Utama");
        setSize(720, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Warna.BACKGROUND);

        // ===== Sidebar gelap di kiri =====
        JPanel sidebar = new JPanel();
        sidebar.setLayout(null);
        sidebar.setBackground(Warna.SIDEBAR);
        sidebar.setBounds(0, 0, 220, 460);
        add(sidebar);

        JLabel lblLogo = new JLabel("\uD83C\uDFE5", SwingConstants.CENTER); // emoji rumah sakit
        lblLogo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBounds(0, 35, 220, 60);
        sidebar.add(lblLogo);

        JLabel lblAppName = new JLabel("KLINIK APP", SwingConstants.CENTER);
        lblAppName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblAppName.setForeground(Color.WHITE);
        lblAppName.setBounds(0, 100, 220, 25);
        sidebar.add(lblAppName);

        JLabel lblTagline = new JLabel("Sistem Data Klinik", SwingConstants.CENTER);
        lblTagline.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTagline.setForeground(new Color(189, 195, 199));
        lblTagline.setBounds(0, 122, 220, 20);
        sidebar.add(lblTagline);

        ModernButton btnKeluarSidebar = new ModernButton("Keluar Aplikasi", Warna.DANGER, Warna.DANGER_DARK);
        btnKeluarSidebar.setBounds(20, 390, 180, 40);
        sidebar.add(btnKeluarSidebar);
        btnKeluarSidebar.addActionListener(e -> System.exit(0));

        // ===== Area konten kanan =====
        JLabel lblSelamat = new JLabel("Selamat Datang \uD83D\uDC4B");
        lblSelamat.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblSelamat.setForeground(Warna.TEXT_DARK);
        lblSelamat.setBounds(250, 35, 400, 35);
        add(lblSelamat);

        JLabel lblSub = new JLabel("Pilih menu di bawah untuk mengelola data klinik");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(Warna.TEXT_MUTED);
        lblSub.setBounds(250, 70, 400, 20);
        add(lblSub);

        add(buatKartuMenu("\uD83E\uDE7A", "Data Dokter", "Kelola data dokter klinik",
                250, 120, Warna.PRIMARY, e -> new TampilDokterFrame().setVisible(true)));

        add(buatKartuMenu("\uD83E\uDE7B", "Data Pasien", "Kelola data pasien terdaftar",
                460, 120, Warna.SUCCESS, e -> new TampilPasienFrame().setVisible(true)));

        add(buatKartuMenu("\uD83D\uDCCB", "Data Pemeriksaan", "Kelola riwayat pemeriksaan",
                250, 260, Warna.WARNING, e -> new TampilPemeriksaanFrame().setVisible(true)));
    }

    /**
     * Membuat satu "kartu" menu berbentuk panel dengan ikon, judul, deskripsi,
     * dan efek hover (border menyala saat mouse di atasnya). Dibuat sebagai
     * method supaya tidak perlu menulis kode yang sama berulang-ulang untuk
     * setiap menu.
     */
    private JPanel buatKartuMenu(String emoji, String judul, String deskripsi,
            int x, int y, Color warnaAksen, java.awt.event.ActionListener aksi) {

        JPanel kartu = new JPanel();
        kartu.setLayout(null);
        kartu.setBackground(Warna.CARD);
        kartu.setBounds(x, y, 190, 110);
        kartu.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 228), 1, true));
        kartu.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblEmoji = new JLabel(emoji);
        lblEmoji.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        lblEmoji.setBounds(15, 12, 50, 40);
        kartu.add(lblEmoji);

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudul.setForeground(Warna.TEXT_DARK);
        lblJudul.setBounds(15, 55, 160, 20);
        kartu.add(lblJudul);

        JLabel lblDeskripsi = new JLabel("<html>" + deskripsi + "</html>");
        lblDeskripsi.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDeskripsi.setForeground(Warna.TEXT_MUTED);
        lblDeskripsi.setBounds(15, 76, 165, 30);
        kartu.add(lblDeskripsi);

        // Efek hover: border kartu berubah warna sesuai warna aksen menu ini
        java.awt.event.MouseAdapter mouseAdapter = new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                kartu.setBorder(BorderFactory.createLineBorder(warnaAksen, 2, true));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                kartu.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 228), 1, true));
            }

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                aksi.actionPerformed(null);
            }
        };
        kartu.addMouseListener(mouseAdapter);
        lblEmoji.addMouseListener(mouseAdapter);
        lblJudul.addMouseListener(mouseAdapter);
        lblDeskripsi.addMouseListener(mouseAdapter);

        return kartu;
    }
}
