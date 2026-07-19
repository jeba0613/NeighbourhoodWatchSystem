package dao;

import model.CrimeReport;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CrimeReportDAO {

    // Add Crime Report
    public boolean addReport(CrimeReport report) {
        String sql = "INSERT INTO Crime_Reports (user_id, title, description, location, category, status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, report.getUserId());
            ps.setString(2, report.getTitle());
            ps.setString(3, report.getDescription());
            ps.setString(4, report.getLocation());
            ps.setString(5, report.getCategory());
            ps.setString(6, report.getStatus());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Add Report Error: " + e.getMessage());
            return false;
        }
    }

    // Get All Reports
    public List<CrimeReport> getAllReports() {
        List<CrimeReport> reports = new ArrayList<>();
        String sql = "SELECT * FROM Crime_Reports";
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                reports.add(new CrimeReport(
                    rs.getInt("report_id"),
                    rs.getInt("user_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("location"),
                    rs.getString("category"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ GetAll Reports Error: " + e.getMessage());
        }
        return reports;
    }

    // Update Report Status
    public boolean updateStatus(int reportId, String status) {
        String sql = "UPDATE Crime_Reports SET status=? WHERE report_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, reportId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Update Status Error: " + e.getMessage());
            return false;
        }
    }
 // Delete Report
    public boolean deleteReport(int reportId) {
        String sql = "DELETE FROM Crime_Reports WHERE report_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, reportId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Delete Report Error: " + e.getMessage());
            return false;
        }
    }
}