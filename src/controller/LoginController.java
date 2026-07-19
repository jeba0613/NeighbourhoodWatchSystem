package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import model.User;
import service.UserService;

public class LoginController {

    private UserService userService = new UserService();
    private Stage stage;

    public LoginController(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("🏘️ Neighborhood Watch");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setFill(Color.WHITE);

        Text subtitle = new Text("Community Safety System");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setFill(Color.LIGHTGRAY);

        // ─── Email Field ───
        Label emailLabel = new Label("Email:");
        emailLabel.setTextFill(Color.WHITE);
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setMaxWidth(300);
        emailField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Password Field ───
        Label passLabel = new Label("Password:");
        passLabel.setTextFill(Color.WHITE);
        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter your password");
        passField.setMaxWidth(300);
        passField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Message Label ───
        Label messageLabel = new Label("");
        messageLabel.setTextFill(Color.RED);

        // ─── Login Button ───
        Button loginBtn = new Button("🔐 Login");
        loginBtn.setStyle(
            "-fx-background-color: #4CAF50;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 30;" +
            "-fx-background-radius: 8;"
        );
        loginBtn.setMaxWidth(300);

        // ─── Register Button ───
        Button registerBtn = new Button("📝 New User? Register Here");
        registerBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #90CAF9;" +
            "-fx-font-size: 12px;" +
            "-fx-underline: true;"
        );

        // ─── Login Action ───
        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passField.getText().trim();

            if (email.isEmpty() || password.isEmpty()) {
                messageLabel.setText("⚠️ Please fill all fields!");
                messageLabel.setTextFill(Color.ORANGE);
                return;
            }

            User user = userService.login(email, password);
            if (user != null) {
                messageLabel.setText("✅ Login Successful!");
                messageLabel.setTextFill(Color.GREEN);
                // Go to Dashboard
                DashboardController dashboard = new DashboardController(stage, user);
                stage.setScene(dashboard.getScene());
            } else {
                messageLabel.setText("❌ Invalid Email or Password!");
                messageLabel.setTextFill(Color.RED);
            }
        });

        // ─── Register Action ───
        registerBtn.setOnAction(e -> {
            RegisterController register = new RegisterController(stage);
            stage.setScene(register.getScene());
        });

        // ─── Layout ───
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(50));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, subtitle,
            new Separator(),
            emailLabel, emailField,
            passLabel, passField,
            messageLabel,
            loginBtn,
            registerBtn
        );

        return new Scene(layout, 500, 550);
    }
}