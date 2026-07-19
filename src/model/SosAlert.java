package model;

public class SosAlert {
    private int alertId;
    private int userId;
    private String message;
    private String location;
    private String status;

    // Constructor
    public SosAlert(int alertId, int userId, String message,
                    String location, String status) {
        this.alertId = alertId;
        this.userId = userId;
        this.message = message;
        this.location = location;
        this.status = status;
    }

    // Getters
    public int getAlertId() { return alertId; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }

    // Setters
    public void setAlertId(int alertId) { this.alertId = alertId; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setMessage(String message) { this.message = message; }
    public void setLocation(String location) { this.location = location; }
    public void setStatus(String status) { this.status = status; }
}