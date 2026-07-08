import menu.MainMenu;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        // Nimbus Look and Feel: sudah bawaan JDK (tidak perlu library tambahan),
        // tampilannya lebih modern dibanding tema default Windows/Metal.
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Gagal memuat Nimbus Look and Feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            new MainMenu().setVisible(true);
        });
    }
}
