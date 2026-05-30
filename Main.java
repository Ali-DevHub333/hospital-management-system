import services.HospitalService;
import ui.MainFrame;
import ui.auth.LoginDialog;
import javax.swing.*;
import javax.swing.UIManager.*;

public class Main {
    public static void main(String[] args) {
        // Enable anti-aliasing for text
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> {
            try {
                // Try FlatLaf if available, fall back to Nimbus, then system
                try {
                    UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf");
                } catch (Exception e1) {
                    try {
                        for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                            if ("Nimbus".equals(info.getName())) {
                                UIManager.setLookAndFeel(info.getClassName()); break;
                            }
                        }
                    } catch (Exception e2) {
                        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                    }
                }
            } catch (Exception ignored) {}

            HospitalService service = new HospitalService();
            JFrame dummy = new JFrame();
            LoginDialog login = new LoginDialog(dummy);
            login.setVisible(true);
            if (login.isAuthenticated()) {
                new MainFrame(service, login.getUsername());
            } else {
                System.exit(0);
            }
        });
    }
}
