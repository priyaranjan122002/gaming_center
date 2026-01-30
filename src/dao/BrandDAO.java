package dao;

import model.Brand;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BrandDAO {

    // SAVE (Wrapper method)
    public void save(Brand b) {
        addBrand(b);
    }

    // INSERT
    public void addBrand(Brand b) {
        String sql = "INSERT INTO brand " +
                "(brand_name, brand_website, customer_care_no, customer_care_email) " +
                "VALUES (?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, b.getBrandName());
            ps.setString(2, b.getBrandWebsite());
            ps.setString(3, b.getCustomerCareNo());
            ps.setString(4, b.getCustomerCareEmail());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT ALL
    public List<Brand> getAllBrands() {
        List<Brand> list = new ArrayList<>();
        String sql = "SELECT * FROM brand";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Brand b = new Brand();
                b.setId(rs.getInt("id"));
                b.setBrandName(rs.getString("brand_name"));
                b.setBrandWebsite(rs.getString("brand_website"));
                b.setCustomerCareNo(rs.getString("customer_care_no"));
                b.setCustomerCareEmail(rs.getString("customer_care_email"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // DELETE
    public void deleteBrand(int id) {
        String sql = "DELETE FROM brand WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
