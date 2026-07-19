package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import service.UserService;

public class RegisterController {

    private UserService userService = new UserService();
    private Stage stage;

    public RegisterController(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("📝 Register");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        title.setFill(Color.WHITE);

        // ─── Fields ───
        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");
        nameField.setMaxWidth(300);
        nameField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(300);
        emailField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.setMaxWidth(300);
        passField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        phoneField.setMaxWidth(300);
        phoneField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextField areaField = new TextField();
        areaField.setPromptText("Your Area / Location");
        areaField.setMaxWidth(300);
        areaField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Message ───
        Label messageLabel = new Label("");
        messageLabel.setTextFill(Color.RED);

        // ─── Register Button ───
        Button registerBtn = new Button("✅ Register");
        registerBtn.setStyle(
            "-fx-background-color: #2196F3;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 30;" +
            "-fx-background-radius: 8;"
        );
        registerBtn.setMaxWidth(300);

        // ─── Back Button ───
        Button backBtn = new Button("← Back to Login");
        backBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #90CAF9;" +
            "-fx-underline: true;"
        );

        // ─── Register Action ───
        registerBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String pass = passField.getText().trim();
            String phone = phoneField.getText().trim();
            String area = areaField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()
                || phone.isEmpty() || area.isEmpty()) {
                messageLabel.setText("⚠️ Please fill all fields!");
                messageLabel.setTextFill(Color.ORANGE);
                return;
            }

            boolean success = userService.register(name, email, pass, phone, area);
            if (success) {
                messageLabel.setText("✅ Registered Successfully! Please Login.");
                messageLabel.setTextFill(Color.GREEN);
            } else {
                messageLabel.setText("❌ Registration Failed! Try again.");
                messageLabel.setTextFill(Color.RED);
            }
        });

        // ─── Back Action ───
        backBtn.setOnAction(e -> {
            LoginController login = new LoginController(stage);
            stage.setScene(login.getScene());
        });

        // ─── Layout ───
        VBox layout = new VBox(12);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title,
            new Separator(),
            nameField, emailField,
            passField, phoneField,
            areaField, messageLabel,
            registerBtn, backBtn
        );

        return new Scene(layout, 500, 580);
    }
}
