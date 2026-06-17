import view.MainGuiApplication;
import javax.swing.SwingUtilities;

/**
 * Main application executable entry point.
 */
public class Main {
    public static void main(String[] args) {
        // Instantiate and hand over execution control to the Swing Java GUI interface thread window
        SwingUtilities.invokeLater(() -> {
            MainGuiApplication app = new MainGuiApplication();
            app.setVisible(true);
        });
    }
}