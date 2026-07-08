package util;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Helper untuk mempercantik JTable: header berwarna + baris belang
 * (zebra striping) supaya lebih mudah dibaca. Tinggal panggil
 * TabelStyle.terapkan(table) setelah tabel dibuat.
 */
public class TabelStyle {

    public static void terapkan(JTable table) {
        table.setRowHeight(28);
        table.setShowGrid(false);
        table.setIntercellSpacing(new java.awt.Dimension(0, 0));
        table.setSelectionBackground(Warna.PRIMARY);
        table.setSelectionForeground(Color.WHITE);
        table.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));

        table.getTableHeader().setBackground(Warna.TABLE_HEADER);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new java.awt.Dimension(100, 32));

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : Warna.TABLE_ROW_ALT);
                }
                setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return c;
            }
        });
    }
}
