package dao;

import model.ConsoleVariant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsoleVariantDAO {

    // INSERT
    public void addConsoleVariant(ConsoleVariant cv) {

        String sql =
                "INSERT INTO console_variant " +
                        "(brand_id, console_variant, description) " +
                        "VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cv.getBrandId());
            ps.setString(2, cv.getConsoleVariant());
            ps.setString(3, cv.getDescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT ALL
    public List<ConsoleVariant> getAllConsoleVariants() {

        List<ConsoleVariant> list = new ArrayList<>();
        String sql = "SELECT * FROM console_variant";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                ConsoleVariant cv = new ConsoleVariant();
                cv.setId(rs.getInt("id"));
                cv.setBrandId(rs.getInt("brand_id"));
                cv.setConsoleVariant(rs.getString("console_variant"));
                cv.setDescription(rs.getString("description"));
                list.add(cv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE
    public void deleteConsoleVariant(int id) {

        String sql = "DELETE FROM console_variant WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
