package model;

public class CrimeReport {
    private int reportId;
    private int userId;
    private String title;
    private String description;
    private String location;
    private String category;
    private String status;

    // Constructor
    public CrimeReport(int reportId, int userId, String title,
                       String description, String location,
                       String category, String status) {
        this.reportId = reportId;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.category = category;
        this.status = status;
    }

    // Getters
    public int getReportId() { return reportId; }
    public int getUserId() { return userId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }

    // Setters
    public void setReportId(int reportId) { this.reportId = reportId; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setLocation(String location) { this.location = location; }
    public void setCategory(String category) { this.category = category; }
    public void setStatus(String status) { this.status = status; }
}