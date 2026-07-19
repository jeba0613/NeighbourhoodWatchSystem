package service;

import dao.CrimeReportDAO;
import dao.SosAlertDAO;
import model.CrimeReport;
import model.SosAlert;
import java.util.List;

public class CrimeService {

    private CrimeReportDAO crimeReportDAO = new CrimeReportDAO();
    private SosAlertDAO sosAlertDAO = new SosAlertDAO();

    // Submit Crime Report
    public boolean submitReport(int userId, String title, String description,
                                String location, String category) {
        CrimeReport report = new CrimeReport(
            0, userId, title, description, location, category, "Pending"
        );
        boolean success = crimeReportDAO.addReport(report);
        if (success) {
            System.out.println("✅ Crime Report Submitted Successfully!");
        }
        return success;
    }

    // Get All Crime Reports
    public List<CrimeReport> getAllReports() {
        return crimeReportDAO.getAllReports();
    }

    // Update Report Status
    public boolean updateReportStatus(int reportId, String status) {
        return crimeReportDAO.updateStatus(reportId, status);
    }

    // Send SOS Alert
    public boolean sendSOS(int userId, String message, String location) {
        SosAlert alert = new SosAlert(0, userId, message, location, "Active");
        boolean success = sosAlertDAO.addAlert(alert);
        if (success) {
            System.out.println("🚨 SOS Alert Sent Successfully!");
        }
        return success;
    }

    // Get All Active SOS Alerts
    public List<SosAlert> getActiveAlerts() {
        return sosAlertDAO.getActiveAlerts();
    }

    // Resolve SOS Alert
    public boolean resolveAlert(int alertId) {
        return sosAlertDAO.resolveAlert(alertId);
    }
}