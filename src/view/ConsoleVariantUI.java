package view;

import dao.ConsoleVariantDAO;
import model.ConsoleVariant;

import javax.swing.*;
import java.awt.*;

public class ConsoleVariantUI extends JFrame {

    public ConsoleVariantUI() {
        setTitle("Add Console Variant");
        setSize(350,250);
        setLayout(new GridLayout(4,2,5,5));

        JTextField txtBrandId = new JTextField();
        JTextField txtVariant = new JTextField();
        JTextField txtDesc = new JTextField();

        JButton btnSave = new JButton("Save");

        add(new JLabel("Brand ID"));
        add(txtBrandId);
        add(new JLabel("Variant Name"));
        add(txtVariant);
        add(new JLabel("Description"));
        add(txtDesc);
        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            ConsoleVariant cv = new ConsoleVariant();
            cv.setBrandId(Integer.parseInt(txtBrandId.getText()));
            cv.setConsoleVariant(txtVariant.getText());
            cv.setDescription(txtDesc.getText());

            new ConsoleVariantDAO().addConsoleVariant(cv);
            JOptionPane.showMessageDialog(this, "Console Variant Saved");
            dispose();
        });

        setVisible(true);
    }
}
