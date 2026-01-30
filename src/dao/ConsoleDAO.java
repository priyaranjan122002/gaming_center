package dao;

import model.Console;
import java.sql.*;

public class ConsoleDAO {

    public void addConsole(Console c) {

        String sql =
                "INSERT INTO console " +
                        "(console_variant_id, console_no, serial_no, storage_gb, old_or_new, " +
                        "purchase_amount, jailbreaked, purchased_date, invoice_copy) " +
                        "VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getConsoleVariantId());
            ps.setString(2, c.getConsoleNo());
            ps.setString(3, c.getConsoleSerialNo());
            ps.setInt(4, c.getConsoleStorageInGb());
            ps.setString(5, c.getOldOrNew());
            ps.setDouble(6, c.getPurchaseAmount());
            ps.setString(7, c.getJailbreaked());
            ps.setDate(8,
                    new java.sql.Date(c.getPurchasedDate().getTime()));
            ps.setByte(9, c.getInvoiceCopy());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
