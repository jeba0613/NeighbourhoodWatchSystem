package dao;

import model.SosAlert;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SosAlertDAO {

    // Add SOS Alert
    public boolean addAlert(SosAlert alert) {
        String sql = "INSERT INTO SOS_Alerts (user_id, message, location, status) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, alert.getUserId());
            ps.setString(2, alert.getMessage());
            ps.setString(3, alert.getLocation());
            ps.setString(4, alert.getStatus());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Add Alert Error: " + e.getMessage());
            return false;
        }
    }

    // Get All Active Alerts
    public List<SosAlert> getActiveAlerts() {
        List<SosAlert> alerts = new ArrayList<>();
        String sql = "SELECT * FROM SOS_Alerts WHERE status='Active'";
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                alerts.add(new SosAlert(
                    rs.getInt("alert_id"),
                    rs.getInt("user_id"),
                    rs.getString("message"),
                    rs.getString("location"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Get Alerts Error: " + e.getMessage());
        }
        return alerts;
    }

    // Resolve Alert
    public boolean resolveAlert(int alertId) {
        String sql = "UPDATE SOS_Alerts SET status='Resolved' WHERE alert_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, alertId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Resolve Alert Error: " + e.getMessage());
            return false;
        }
    }
 // Get All Alerts
    public List<SosAlert> getAllAlerts() {
        List<SosAlert> alerts = new ArrayList<>();
        String sql = "SELECT * FROM SOS_Alerts";
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                alerts.add(new SosAlert(
                    rs.getInt("alert_id"),
                    rs.getInt("user_id"),
                    rs.getString("message"),
                    rs.getString("location"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Get All Alerts Error: " + e.getMessage());
        }
        return alerts;
    }

    // Update Alert Status
    public boolean updateAlertStatus(int alertId, String status) {
        String sql = "UPDATE SOS_Alerts SET status=? WHERE alert_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, alertId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Update Alert Error: " + e.getMessage());
            return false;
        }
    }

    // Delete Alert
    public boolean deleteAlert(int alertId) {
        String sql = "DELETE FROM SOS_Alerts WHERE alert_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, alertId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Delete Alert Error: " + e.getMessage());
            return false;
        }
    }
}