package view;

import dao.StationDAO;
import model.Station;

import javax.swing.*;
import java.awt.*;

public class StationUI extends JFrame {

    public StationUI() {
        setTitle("Create Station");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField txtCapacity = new JTextField();
        JTextField txtConsoleId = new JTextField();
        JTextField txtRate = new JTextField();

        JButton btnSave = new JButton("Save Station");

        add(new JLabel("Station Capacity"));
        add(txtCapacity);
        add(new JLabel("Console ID"));
        add(txtConsoleId);
        add(new JLabel("Per Hour Rate"));
        add(txtRate);
        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            try {
                Station s = new Station();
                s.setStationCapacity(Integer.parseInt(txtCapacity.getText()));
                s.setConsoleId(Integer.parseInt(txtConsoleId.getText()));
                s.setPerHourRate(Double.parseDouble(txtRate.getText()));
                s.setPerMinuteRate(s.getPerHourRate() / 60);

                new StationDAO().addStation(s);
                JOptionPane.showMessageDialog(this, "Station Created");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input! Please enter numbers correctly");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
