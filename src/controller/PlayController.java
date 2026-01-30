package controller;

import dao.DBConnection;
import dao.StationDAO;

import java.sql.*;

public class PlayController {

    private StationDAO sdao = new StationDAO();

    // ================= START PLAY =================
    public int start(int stationId) {

        String checkActive =
                "SELECT id FROM play_session " +
                        "WHERE station_id=? AND status='ACTIVE'";

        String insertSession =
                "INSERT INTO play_session (station_id, start_time, status) " +
                        "VALUES (?, NOW(), 'ACTIVE')";

        String updateStation =
                "UPDATE station SET status='ACTIVE' WHERE id=?";

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            // ---------- Check already active ----------
            PreparedStatement check = con.prepareStatement(checkActive);
            check.setInt(1, stationId);
            ResultSet rsCheck = check.executeQuery();

            if (rsCheck.next()) {
                return rsCheck.getInt("id"); // already running
            }

            con.setAutoCommit(false);

            // ---------- Insert new session ----------
            PreparedStatement ps1 =
                    con.prepareStatement(insertSession, Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1, stationId);
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            int sessionId = 0;
            if (rs.next()) {
                sessionId = rs.getInt(1);
            }

            // ---------- Update station status ----------
            PreparedStatement ps2 =
                    con.prepareStatement(updateStation);
            ps2.setInt(1, stationId);
            ps2.executeUpdate();

            con.commit();
            return sessionId;

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return 0;
    }

    // ================= STOP PLAY =================
    public void stop(int stationId) {

        String getActive =
                "SELECT id FROM play_session " +
                        "WHERE station_id=? AND status='ACTIVE'";

        String updateSession =
                "UPDATE play_session SET " +
                        "end_time = NOW(), " +
                        "total_minutes = TIMESTAMPDIFF(MINUTE, start_time, NOW()), " +
                        "amount = TIMESTAMPDIFF(MINUTE, start_time, NOW()) * ?, " +
                        "status = 'STOPPED' " +
                        "WHERE id=?";

        String updateStation =
                "UPDATE station SET status='IDLE' WHERE id=?";

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            // ---------- Find active session ----------
            PreparedStatement ps0 = con.prepareStatement(getActive);
            ps0.setInt(1, stationId);
            ResultSet rs = ps0.executeQuery();

            if (!rs.next()) {
                System.out.println("No active session found");
                return;
            }

            int sessionId = rs.getInt("id");
            double rate = sdao.getRate(stationId);

            con.setAutoCommit(false);

            // ---------- Update session ----------
            PreparedStatement ps1 =
                    con.prepareStatement(updateSession);
            ps1.setDouble(1, rate);
            ps1.setInt(2, sessionId);
            ps1.executeUpdate();

            // ---------- Update station status ----------
            PreparedStatement ps2 =
                    con.prepareStatement(updateStation);
            ps2.setInt(1, stationId);
            ps2.executeUpdate();

            con.commit();

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
