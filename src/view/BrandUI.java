package view;

import dao.BrandDAO;
import model.Brand;

import javax.swing.*;
import java.awt.*;

public class BrandUI extends JFrame {

    public BrandUI() {
        setTitle("Add Brand");
        setSize(400,300);
        setLayout(new GridLayout(6,2,5,5));

        JTextField txtName = new JTextField();
        JTextField txtWebsite = new JTextField();
        JTextField txtCareNo = new JTextField();
        JTextField txtEmail = new JTextField();

        JButton btnSave = new JButton("Save Brand");

        add(new JLabel("Brand Name"));
        add(txtName);
        add(new JLabel("Website"));
        add(txtWebsite);
        add(new JLabel("Customer Care No"));
        add(txtCareNo);
        add(new JLabel("Customer Care Email"));
        add(txtEmail);
        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            Brand b = new Brand();
            b.setBrandName(txtName.getText());
            b.setBrandWebsite(txtWebsite.getText());
            b.setCustomerCareNo(txtCareNo.getText());
            b.setCustomerCareEmail(txtEmail.getText());

            new BrandDAO().addBrand(b);
            JOptionPane.showMessageDialog(this, "Brand Saved");
            dispose();
        });

        setVisible(true);
    }
}
