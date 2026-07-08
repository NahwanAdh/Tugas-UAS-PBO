package util;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

/**
 * Tombol modern: pojok membulat + berubah warna sedikit lebih gelap saat
 * mouse diarahkan ke atasnya (hover effect). Dipakai berulang di semua
 * frame supaya tampilan konsisten, tanpa perlu desain manual satu-satu
 * dan tanpa library tambahan.
 */
public class ModernButton extends JButton {

    private Color warnaDasar;
    private Color warnaHover;
    private boolean hover = false;

    public ModernButton(String teks, Color warnaDasar, Color warnaHover) {
        super(teks);
        this.warnaDasar = warnaDasar;
        this.warnaHover = warnaHover;

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                repaint();
            }
        });
    }

    // Konstruktor pendek: pakai warna dasar saja, hover otomatis sedikit lebih gelap
    public ModernButton(String teks, Color warnaDasar) {
        this(teks, warnaDasar, warnaDasar.darker());
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(hover ? warnaHover : warnaDasar);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

        g2.dispose();
        super.paintComponent(g);
    }
}
