package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import dao.UserDAO;
import model.User;
import service.UserService;
import java.util.List;

public class ManageUsersController {

    private Stage stage;
    private User currentUser;
    private UserDAO userDAO = new UserDAO();
    private UserService userService = new UserService();

    public ManageUsersController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        Text title = new Text("👤 Manage Users");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);

        // ─── INSERT SECTION ───
        Text insertTitle = new Text("➕ Insert New User");
        insertTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        insertTitle.setFill(Color.LIGHTGREEN);

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");
        nameField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");
        phoneField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField areaField = new TextField();
        areaField.setPromptText("Area");
        areaField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        Label insertMsg = new Label("");
        insertMsg.setTextFill(Color.GREEN);

        Button insertBtn = new Button("➕ Insert User");
        insertBtn.setStyle(
            "-fx-background-color: #27ae60;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        insertBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || emailField.getText().isEmpty()) {
                insertMsg.setText("⚠️ Please fill all fields!");
                insertMsg.setTextFill(Color.ORANGE);
                return;
            }
            boolean success = userService.register(
                nameField.getText(), emailField.getText(),
                passField.getText(), phoneField.getText(),
                areaField.getText()
            );
            if (success) {
                insertMsg.setText("✅ User Inserted Successfully!");
                insertMsg.setTextFill(Color.GREEN);
                nameField.clear(); emailField.clear();
                passField.clear(); phoneField.clear();
                areaField.clear();
            } else {
                insertMsg.setText("❌ Insert Failed!");
                insertMsg.setTextFill(Color.RED);
            }
        });

        // ─── UPDATE SECTION ───
        Text updateTitle = new Text("✏️ Update User Points");
        updateTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        updateTitle.setFill(Color.GOLD);

        TextField updateIdField = new TextField();
        updateIdField.setPromptText("User ID");
        updateIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField updatePointsField = new TextField();
        updatePointsField.setPromptText("New Points");
        updatePointsField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        Label updateMsg = new Label("");
        updateMsg.setTextFill(Color.GREEN);

        Button updateBtn = new Button("✏️ Update Points");
        updateBtn.setStyle(
            "-fx-background-color: #f39c12;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        updateBtn.setOnAction(e -> {
            try {
                int userId = Integer.parseInt(updateIdField.getText());
                int points = Integer.parseInt(updatePointsField.getText());
                boolean success = userDAO.updatePoints(userId, points);
                if (success) {
                    updateMsg.setText("✅ Points Updated Successfully!");
                    updateMsg.setTextFill(Color.GREEN);
                    updateIdField.clear();
                    updatePointsField.clear();
                } else {
                    updateMsg.setText("❌ Update Failed!");
                    updateMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                updateMsg.setText("⚠️ Enter valid numbers!");
                updateMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── DELETE SECTION ───
        Text deleteTitle = new Text("🗑️ Delete User");
        deleteTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        deleteTitle.setFill(Color.RED);

        TextField deleteIdField = new TextField();
        deleteIdField.setPromptText("Enter User ID to Delete");
        deleteIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        Label deleteMsg = new Label("");
        deleteMsg.setTextFill(Color.GREEN);

        Button deleteBtn = new Button("🗑️ Delete User");
        deleteBtn.setStyle(
            "-fx-background-color: #e74c3c;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        deleteBtn.setOnAction(e -> {
            try {
                int userId = Integer.parseInt(deleteIdField.getText());
                boolean success = userDAO.deleteUser(userId);
                if (success) {
                    deleteMsg.setText("✅ User Deleted Successfully!");
                    deleteMsg.setTextFill(Color.GREEN);
                    deleteIdField.clear();
                } else {
                    deleteMsg.setText("❌ Delete Failed!");
                    deleteMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                deleteMsg.setText("⚠️ Enter valid User ID!");
                deleteMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── VIEW USERS ───
        Text viewTitle = new Text("👥 All Users:");
        viewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        viewTitle.setFill(Color.WHITE);

        VBox usersList = new VBox(8);
        loadUsers(usersList);

        ScrollPane scroll = new ScrollPane(usersList);
        scroll.setStyle("-fx-background: #1a1a2e;");
        scroll.setFitToWidth(true);
        scroll.setMaxHeight(200);

        // ─── Back Button ───
        Button backBtn = new Button("← Back to Admin");
        backBtn.setStyle(
            "-fx-background-color: #7f8c8d;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 8 20;" +
            "-fx-background-radius: 8;"
        );
        backBtn.setOnAction(e -> {
            AdminController admin = new AdminController(stage, currentUser);
            stage.setScene(admin.getScene());
        });

        // ─── Main Layout ───
        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, new Separator(),
            insertTitle,
            nameField, emailField, passField,
            phoneField, areaField,
            insertMsg, insertBtn,
            new Separator(),
            updateTitle,
            updateIdField, updatePointsField,
            updateMsg, updateBtn,
            new Separator(),
            deleteTitle,
            deleteIdField,
            deleteMsg, deleteBtn,
            new Separator(),
            viewTitle, scroll,
            new Separator(),
            backBtn
        );

        ScrollPane mainScroll = new ScrollPane(layout);
        mainScroll.setStyle("-fx-background: #1a1a2e;");
        mainScroll.setFitToWidth(true);

        return new Scene(mainScroll, 600, 700);
    }

    private void loadUsers(VBox usersList) {
        usersList.getChildren().clear();
        List<User> users = userDAO.getAllUsers();
        if (users.isEmpty()) {
            Label noData = new Label("No users found!");
            noData.setTextFill(Color.LIGHTGRAY);
            usersList.getChildren().add(noData);
        } else {
            for (User u : users) {
                HBox card = new HBox(10);
                card.setPadding(new Insets(8));
                card.setStyle(
                    "-fx-background-color: #16213e;" +
                    "-fx-background-radius: 8;"
                );
                Label info = new Label(
                    "ID: " + u.getUserId() +
                    " | " + u.getName() +
                    " | " + u.getEmail() +
                    " | Points: " + u.getPoints()
                );
                info.setTextFill(Color.WHITE);
                card.getChildren().add(info);
                usersList.getChildren().add(card);
            }
        }
    }
}
