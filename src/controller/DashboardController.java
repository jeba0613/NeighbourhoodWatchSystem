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

public class DashboardController {

    private Stage stage;
    private User currentUser;

    public DashboardController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        // ─── Header ───
        Text title = new Text("🏘️ Neighborhood Watch System");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.WHITE);

        Text welcome = new Text("Welcome, " + currentUser.getName() + "! 👋");
        welcome.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 16));
        welcome.setFill(Color.LIGHTGREEN);

        Text areaText = new Text("📍 Area: " + currentUser.getArea());
        areaText.setFont(Font.font("Arial", 13));
        areaText.setFill(Color.LIGHTGRAY);

        Text pointsText = new Text("⭐ Points: " + currentUser.getPoints());
        pointsText.setFont(Font.font("Arial", 13));
        pointsText.setFill(Color.GOLD);

        // ─── Menu Buttons ───
        Button crimeBtn = createMenuButton("🚨 Report Crime", "#e74c3c");
        Button sosBtn = createMenuButton("🆘 Send SOS Alert", "#e67e22");
        Button viewReportsBtn = createMenuButton("📋 View Crime Reports", "#3498db");
        Button leaderboardBtn = createMenuButton("🏆 Leaderboard", "#9b59b6");
        Button announcementBtn = createMenuButton("📢 Announcements", "#1abc9c");
        Button adminBtn = createMenuButton("⚙️ Admin Panel", "#2c3e50");
        Button logoutBtn = createMenuButton("🚪 Logout", "#7f8c8d");

        // ─── Button Actions ───
        crimeBtn.setOnAction(e -> {
            CrimeReportController crime = new CrimeReportController(stage, currentUser);
            stage.setScene(crime.getScene());
        });

        sosBtn.setOnAction(e -> {
            SosAlertController sos = new SosAlertController(stage, currentUser);
            stage.setScene(sos.getScene());
        });

        viewReportsBtn.setOnAction(e -> {
            ViewReportsController view = new ViewReportsController(stage, currentUser);
            stage.setScene(view.getScene());
        });

        leaderboardBtn.setOnAction(e -> {
            LeaderboardController leader = new LeaderboardController(stage, currentUser);
            stage.setScene(leader.getScene());
        });

        announcementBtn.setOnAction(e -> {
            AnnouncementController ann = new AnnouncementController(stage, currentUser);
            stage.setScene(ann.getScene());
        });
        adminBtn.setOnAction(e -> {
            AdminController admin = new AdminController(stage, currentUser);
            stage.setScene(admin.getScene());
        });

        logoutBtn.setOnAction(e -> {
            LoginController login = new LoginController(stage);
            stage.setScene(login.getScene());
        });

        // ─── Stats Box ───
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.getChildren().addAll(
            createStatCard("🚨", "Crime\nReports", "#e74c3c"),
            createStatCard("🆘", "SOS\nAlerts", "#e67e22"),
            createStatCard("⭐", "Your\nPoints", "#f1c40f")
        );

        // ─── Button Grid ───
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);
        grid.add(crimeBtn, 0, 0);
        grid.add(sosBtn, 1, 0);
        grid.add(viewReportsBtn, 0, 1);
        grid.add(leaderboardBtn, 1, 1);
        grid.add(announcementBtn, 0, 2);
        grid.add(adminBtn, 1, 2);
        grid.add(logoutBtn, 0, 3);

        // ─── Main Layout ───
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, welcome,
            areaText, pointsText,
            new Separator(),
            statsBox,
            new Separator(),
            grid
        );

        return new Scene(layout, 600, 650);
    }

    // ─── Helper — Create Menu Button ───
    private Button createMenuButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 15 30;" +
            "-fx-background-radius: 10;" +
            "-fx-min-width: 220;"
        );
        return btn;
    }

    // ─── Helper — Create Stat Card ───
    private VBox createStatCard(String icon, String label, String color) {
        Text iconText = new Text(icon);
        iconText.setFont(Font.font(30));

        Text labelText = new Text(label);
        labelText.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        labelText.setFill(Color.WHITE);
        labelText.setTextAlignment(TextAlignment.CENTER);

        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-background-radius: 10;" +
            "-fx-min-width: 120;"
        );
        card.getChildren().addAll(iconText, labelText);
        return card;
    }
}