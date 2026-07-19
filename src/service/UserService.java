package service;

import dao.UserDAO;
import model.User;
import java.util.List;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    // Register New User
    public boolean register(String name, String email, String password,
                            String phone, String area) {
        // Check if email already exists
        User existing = userDAO.loginUser(email, password);
        if (existing != null) {
            System.out.println("❌ Email already registered!");
            return false;
        }
        User newUser = new User(0, name, email, password, phone, area, "resident", 0);
        return userDAO.registerUser(newUser);
    }

    // Login User
    public User login(String email, String password) {
        User user = userDAO.loginUser(email, password);
        if (user != null) {
            System.out.println("✅ Welcome " + user.getName() + "!");
        } else {
            System.out.println("❌ Invalid email or password!");
        }
        return user;
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    // Add Points to User
    public boolean addPoints(int userId, int currentPoints, int pointsToAdd) {
        int newPoints = currentPoints + pointsToAdd;
        return userDAO.updatePoints(userId, newPoints);
    }

    // Get Top Users (Leaderboard)
    public List<User> getLeaderboard() {
        List<User> users = userDAO.getAllUsers();
        users.sort((a, b) -> b.getPoints() - a.getPoints());
        return users;
    }
}