package dao;

import java.sql.*;
import model.Station;

public class StationDAO {

    // ================= INSERT STATION =================
    public void addStation(Station s) {

        String sql =
                "INSERT INTO station " +
                        "(station_capacity, console_id, per_hour_rate, per_minute_rate, status) " +
                        "VALUES (?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStationCapacity());
            ps.setInt(2, s.getConsoleId());
            ps.setDouble(3, s.getPerHourRate());
            ps.setDouble(4, s.getPerMinuteRate());
            ps.setString(5, "IDLE");

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET PER-MINUTE RATE =================
    public double getRate(int stationId) {

        String sql = "SELECT per_minute_rate FROM station WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, stationId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("per_minute_rate");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ================= FETCH LIVE STATION DATA =================
    public ResultSet getStationLiveData() {

        String sql =
                "SELECT s.id AS station_id, " +
                        "COALESCE(d.display_name,'N/A') AS display_name, " +
                        "COALESCE(d.refresh_rate,0) AS refresh_rate, " +
                        "COALESCE(cv.variant_name,'N/A') AS variant_name, " +
                        "COALESCE(c.storage_gb,0) AS storage_gb, " +
                        "COALESCE(c.console_no,'N/A') AS console_no, " +
                        "ps.start_time, ps.status, s.per_hour_rate " +
                        "FROM station s " +
                        "LEFT JOIN console c ON s.console_id = c.id " +
                        "LEFT JOIN console_variant cv ON c.console_variant_id = cv.id " +
                        "LEFT JOIN display d ON c.display_id = d.id " +
                        "LEFT JOIN play_session ps " +
                        "ON s.id = ps.station_id AND ps.status='ACTIVE' " +
                        "ORDER BY s.id";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ================= CHECK IF STATION BUSY =================
    public boolean isStationBusy(int stationId) {

        String sql =
                "SELECT 1 FROM play_session " +
                        "WHERE station_id=? AND status='ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, stationId);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= TODAY REVENUE =================
    public double getTodayRevenue() {

        String sql =
                "SELECT SUM(amount) FROM play_session " +
                        "WHERE DATE(start_time)=CURDATE()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}
