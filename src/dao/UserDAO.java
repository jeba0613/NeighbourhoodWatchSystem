package dao;

import model.User;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Register New User
    public boolean registerUser(User user) {
        String sql = "INSERT INTO Users (name, email, password, phone, area, role, points) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getArea());
            ps.setString(6, user.getRole());
            ps.setInt(7, user.getPoints());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Register Error: " + e.getMessage());
            return false;
        }
    }

    // Login User
    public User loginUser(String email, String password) {
        String sql = "SELECT * FROM Users WHERE email=? AND password=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    rs.getString("area"),
                    rs.getString("role"),
                    rs.getInt("points")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Login Error: " + e.getMessage());
        }
        return null;
    }

    // Get All Users
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM Users";
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                users.add(new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    rs.getString("area"),
                    rs.getString("role"),
                    rs.getInt("points")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ GetAll Error: " + e.getMessage());
        }
        return users;
    }

    // Update User Points
    public boolean updatePoints(int userId, int points) {
        String sql = "UPDATE Users SET points=? WHERE user_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, points);
            ps.setInt(2, userId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Update Points Error: " + e.getMessage());
            return false;
        }
    }
 // Delete User
    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM Users WHERE user_id=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Delete Error: " + e.getMessage());
            return false;
        }
    }
    
}