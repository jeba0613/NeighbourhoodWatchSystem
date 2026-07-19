package model;

public class User {
    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String area;
    private String role;
    private int points;

    // Constructor
    public User(int userId, String name, String email, 
                String password, String phone, String area, 
                String role, int points) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.area = area;
        this.role = role;
        this.points = points;
    }

    // Getters
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public String getArea() { return area; }
    public String getRole() { return role; }
    public int getPoints() { return points; }

    // Setters
    public void setUserId(int userId) { this.userId = userId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setArea(String area) { this.area = area; }
    public void setRole(String role) { this.role = role; }
    public void setPoints(int points) { this.points = points; }
}