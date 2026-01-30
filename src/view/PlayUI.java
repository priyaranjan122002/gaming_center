package view;

import javax.swing.*;
import java.awt.*;
import controller.PlayController;

public class PlayUI extends JFrame {

    private int stationId = 1; // test ke liye
    private PlayController controller = new PlayController();

    public PlayUI() {

        setTitle("Play Station");
        setSize(300, 150);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");

        start.addActionListener(e -> {
            int sessionId = controller.start(stationId);
            JOptionPane.showMessageDialog(this,
                    "Station Started. Session ID: " + sessionId);
        });

        stop.addActionListener(e -> {
            controller.stop(stationId);   // ✅ FIXED
            JOptionPane.showMessageDialog(this,
                    "Station Stopped");
        });

        add(start);
        add(stop);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
