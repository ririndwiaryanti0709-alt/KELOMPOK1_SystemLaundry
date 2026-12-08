package SystemLaundryMVCController;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class AppSystemLaundry {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
            new SystemLaundryMVCView.AppSystemLaundry().setVisible(true);
        });
    }
}
