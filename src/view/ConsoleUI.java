package view;

import dao.ConsoleDAO;
import model.Console;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ConsoleUI extends JFrame {

    public ConsoleUI() {

        setTitle("Add Console");
        setSize(450, 500);
        setLayout(new GridLayout(10, 2, 5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ----------- Fields -----------
        JTextField txtVariantId = new JTextField();
        JTextField txtConsoleNo = new JTextField();
        JTextField txtSerialNo = new JTextField();
        JTextField txtStorage = new JTextField();
        JTextField txtAmount = new JTextField();
        JTextField txtDate = new JTextField("yyyy-mm-dd");

        // ----------- Dropdowns -----------
        JComboBox<String> cmbOldNew =
                new JComboBox<>(new String[]{"New", "Old"});

        JComboBox<String> cmbJailbreak =
                new JComboBox<>(new String[]{"No", "Yes"});

        JComboBox<String> cmbInvoice =
                new JComboBox<>(new String[]{"No", "Yes"});

        JButton btnSave = new JButton("Save Console");

        // ----------- UI Layout -----------
        add(new JLabel("Console Variant ID"));
        add(txtVariantId);

        add(new JLabel("Console No"));
        add(txtConsoleNo);

        add(new JLabel("Console Serial No"));
        add(txtSerialNo);

        add(new JLabel("Storage (GB)"));
        add(txtStorage);

        add(new JLabel("Old / New"));
        add(cmbOldNew);

        add(new JLabel("Jailbreaked"));
        add(cmbJailbreak);

        add(new JLabel("Purchase Amount"));
        add(txtAmount);

        add(new JLabel("Purchase Date"));
        add(txtDate);

        add(new JLabel("Invoice Copy"));
        add(cmbInvoice);

        add(new JLabel());
        add(btnSave);

        // ----------- Save Action -----------
        btnSave.addActionListener(e -> {
            try {
                Console c = new Console();

                c.setConsoleVariantId(
                        Integer.parseInt(txtVariantId.getText())
                );
                c.setConsoleNo(txtConsoleNo.getText());
                c.setConsoleSerialNo(txtSerialNo.getText());
                c.setConsoleStorageInGb(
                        Integer.parseInt(txtStorage.getText())
                );
                c.setOldOrNew(cmbOldNew.getSelectedItem().toString());
                c.setJailbreaked(cmbJailbreak.getSelectedItem().toString());
                c.setPurchaseAmount(
                        Double.parseDouble(txtAmount.getText())
                );

                // Date parse
                Date d = new SimpleDateFormat("yyyy-MM-dd")
                        .parse(txtDate.getText());
                c.setPurchasedDate(d);

                // Invoice copy → Byte
                byte invoice =
                        (byte) (cmbInvoice.getSelectedItem().equals("Yes") ? 1 : 0);
                c.setInvoiceCopy(invoice);

                new ConsoleDAO().addConsole(c);

                JOptionPane.showMessageDialog(this, "Console Saved");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid data! Please check inputs");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
