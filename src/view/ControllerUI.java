package view;

import dao.ControllerDAO;
import model.Controller;

import javax.swing.*;
import java.awt.*;

public class ControllerUI extends JFrame {

    public ControllerUI() {

        setTitle("Add Controller");
        setSize(400, 350);
        setLayout(new GridLayout(7, 2, 5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField txtName = new JTextField();
        JTextField txtSerial = new JTextField();
        JTextField txtControllerNo = new JTextField();
        JTextField txtAmount = new JTextField();
        JTextField txtBrandId = new JTextField();

        JComboBox<String> cmbSeparate =
                new JComboBox<>(new String[]{"Yes", "No"});

        JButton btnSave = new JButton("Save Controller");

        add(new JLabel("Controller Name"));
        add(txtName);

        add(new JLabel("Serial No"));
        add(txtSerial);

        add(new JLabel("Controller No"));
        add(txtControllerNo);

        add(new JLabel("Separately Purchased"));
        add(cmbSeparate);

        add(new JLabel("Purchase Amount"));
        add(txtAmount);

        add(new JLabel("Brand ID"));
        add(txtBrandId);

        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            try {
                Controller c = new Controller();
                c.setControllerName(txtName.getText());
                c.setSerialNo(txtSerial.getText());
                c.setControllerNo(txtControllerNo.getText());
                c.setSeperatelyPurchased(
                        cmbSeparate.getSelectedItem().toString()
                );
                c.setPurchaseAmount(
                        Double.parseDouble(txtAmount.getText())
                );
                c.setBrandId(Integer.parseInt(txtBrandId.getText()));

                new ControllerDAO().addController(c);
                JOptionPane.showMessageDialog(this, "Controller Added");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
