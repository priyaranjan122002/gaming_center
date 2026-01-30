import view.DashboardUI;


import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Set system look & feel (optional but recommended)
        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start Swing UI safely
        SwingUtilities.invokeLater(() -> {
            new DashboardUI();
        });
    }
}
