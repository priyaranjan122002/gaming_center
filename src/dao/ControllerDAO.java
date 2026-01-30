package dao;

import model.Controller;
import java.sql.*;

public class ControllerDAO {

    public void addController(Controller c) {

        String sql =
                "INSERT INTO controller " +
                        "(controller_name, serial_no, controller_no, seperately_purchased, purchase_amount, brand_id) " +
                        "VALUES (?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getControllerName());
            ps.setString(2, c.getSerialNo());
            ps.setString(3, c.getControllerNo());
            ps.setString(4, c.getSeperatelyPurchased());
            ps.setDouble(5, c.getPurchaseAmount());
            ps.setInt(6, c.getBrandId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
