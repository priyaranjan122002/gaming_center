package view;

import dao.DisplayDAO;
import model.Display;

import javax.swing.*;
import java.awt.*;

public class DisplayUI extends JFrame {

    public DisplayUI() {

        setTitle("Add Display");
        setSize(420, 400);
        setLayout(new GridLayout(9, 2, 5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField txtBrandId = new JTextField();
        JTextField txtSize = new JTextField();
        JTextField txtResA = new JTextField();
        JTextField txtResB = new JTextField();
        JTextField txtAmount = new JTextField();

        JComboBox<Integer> cmbRefresh =
                new JComboBox<>(new Integer[]{60, 120, 144});

        JComboBox<String> cmbCategory =
                new JComboBox<>(new String[]{"TV", "Gaming Monitor"});

        JComboBox<String> cmbOldNew =
                new JComboBox<>(new String[]{"New", "Old"});

        JButton btnSave = new JButton("Save Display");

        add(new JLabel("Brand ID"));
        add(txtBrandId);

        add(new JLabel("Display Size (inch)"));
        add(txtSize);

        add(new JLabel("Resolution Width"));
        add(txtResA);

        add(new JLabel("Resolution Height"));
        add(txtResB);

        add(new JLabel("Refresh Rate"));
        add(cmbRefresh);

        add(new JLabel("Category"));
        add(cmbCategory);

        add(new JLabel("Old / New"));
        add(cmbOldNew);

        add(new JLabel("Purchase Amount"));
        add(txtAmount);

        add(new JLabel());
        add(btnSave);

        btnSave.addActionListener(e -> {
            try {
                Display d = new Display();
                d.setBrandId(Integer.parseInt(txtBrandId.getText()));
                d.setDisplaySize(Integer.parseInt(txtSize.getText()));
                d.setResolutionA(Integer.parseInt(txtResA.getText()));
                d.setResolutionB(Integer.parseInt(txtResB.getText()));
                d.setRefreshRate((Integer) cmbRefresh.getSelectedItem());
                d.setCategory(cmbCategory.getSelectedItem().toString());
                d.setOldOrNew(cmbOldNew.getSelectedItem().toString());
                d.setPurchaseAmount(Double.parseDouble(txtAmount.getText()));

                new DisplayDAO().addDisplay(d);
                JOptionPane.showMessageDialog(this, "Display Added");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
