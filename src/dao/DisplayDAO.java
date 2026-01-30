package dao;

import model.Display;
import java.sql.*;

public class DisplayDAO {

    public void addDisplay(Display d) {

        String sql =
                "INSERT INTO display " +
                        "(brand_id, display_size, resolution_a, resolution_b, refresh_rate, category, old_or_new, purchase_amount) " +
                        "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getBrandId());
            ps.setInt(2, d.getDisplaySize());
            ps.setInt(3, d.getResolutionA());
            ps.setInt(4, d.getResolutionB());
            ps.setInt(5, d.getRefreshRate());
            ps.setString(6, d.getCategory());
            ps.setString(7, d.getOldOrNew());
            ps.setDouble(8, d.getPurchaseAmount());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
