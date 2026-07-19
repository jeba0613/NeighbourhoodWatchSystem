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

public class AdminController {

    private Stage stage;
    private User currentUser;

    public AdminController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("⚙️ Admin Panel");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.WHITE);

        Text subtitle = new Text("Manage all data — Insert, Update, Delete");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setFill(Color.LIGHTGRAY);

        // ─── Buttons ───
        Button manageUsersBtn = createBtn("👤 Manage Users", "#2980b9");
        Button manageCrimeBtn = createBtn("🚨 Manage Crime Reports", "#e74c3c");
        Button manageSosBtn = createBtn("🆘 Manage SOS Alerts", "#e67e22");
        Button backBtn = createBtn("← Back to Dashboard", "#7f8c8d");

        // ─── Actions ───
        manageUsersBtn.setOnAction(e -> {
            ManageUsersController users = new ManageUsersController(stage, currentUser);
            stage.setScene(users.getScene());
        });

        manageCrimeBtn.setOnAction(e -> {
            ManageCrimeController crime = new ManageCrimeController(stage, currentUser);
            stage.setScene(crime.getScene());
        });

        manageSosBtn.setOnAction(e -> {
            ManageSosController sos = new ManageSosController(stage, currentUser);
            stage.setScene(sos.getScene());
        });

        backBtn.setOnAction(e -> {
            DashboardController dash = new DashboardController(stage, currentUser);
            stage.setScene(dash.getScene());
        });

        // ─── Layout ───
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, subtitle,
            new Separator(),
            manageUsersBtn,
            manageCrimeBtn,
            manageSosBtn,
            new Separator(),
            backBtn
        );

        return new Scene(layout, 600, 500);
    }

    private Button createBtn(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 12 30;" +
            "-fx-background-radius: 8;" +
            "-fx-min-width: 300;"
        );
        return btn;
    }
}