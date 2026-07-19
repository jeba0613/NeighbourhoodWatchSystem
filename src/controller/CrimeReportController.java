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
import service.CrimeService;

public class CrimeReportController {

    private Stage stage;
    private User currentUser;
    private CrimeService crimeService = new CrimeService();

    public CrimeReportController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("🚨 Report a Crime");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.WHITE);

        Text subtitle = new Text("Help keep your community safe!");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setFill(Color.LIGHTGRAY);

        // ─── Title Field ───
        Label titleLabel = new Label("Crime Title:");
        titleLabel.setTextFill(Color.WHITE);
        TextField titleField = new TextField();
        titleField.setPromptText("e.g. Theft, Vandalism, Burglary");
        titleField.setMaxWidth(400);
        titleField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Category ───
        Label categoryLabel = new Label("Category:");
        categoryLabel.setTextFill(Color.WHITE);
        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll(
            "Theft", "Vandalism", "Burglary",
            "Assault", "Suspicious Activity",
            "Vehicle Crime", "Other"
        );
        categoryBox.setPromptText("Select Category");
        categoryBox.setMaxWidth(400);
        categoryBox.setStyle("-fx-background-radius: 8;");

        // ─── Location Field ───
        Label locationLabel = new Label("Location:");
        locationLabel.setTextFill(Color.WHITE);
        TextField locationField = new TextField();
        locationField.setPromptText("e.g. Street Name, Landmark");
        locationField.setMaxWidth(400);
        locationField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Description ───
        Label descLabel = new Label("Description:");
        descLabel.setTextFill(Color.WHITE);
        TextArea descArea = new TextArea();
        descArea.setPromptText("Describe what happened in detail...");
        descArea.setMaxWidth(400);
        descArea.setMaxHeight(120);
        descArea.setStyle("-fx-background-radius: 8;");

        // ─── Message Label ───
        Label messageLabel = new Label("");
        messageLabel.setTextFill(Color.GREEN);

        // ─── Submit Button ───
        Button submitBtn = new Button("🚨 Submit Report");
        submitBtn.setStyle(
            "-fx-background-color: #e74c3c;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 12 30;" +
            "-fx-background-radius: 8;"
        );
        submitBtn.setMaxWidth(400);

        // ─── Back Button ───
        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle(
            "-fx-background-color: #7f8c8d;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 8 20;" +
            "-fx-background-radius: 8;"
        );

        // ─── Submit Action ───
        submitBtn.setOnAction(e -> {
            String t = titleField.getText().trim();
            String cat = categoryBox.getValue();
            String loc = locationField.getText().trim();
            String desc = descArea.getText().trim();

            if (t.isEmpty() || cat == null || loc.isEmpty() || desc.isEmpty()) {
                messageLabel.setText("⚠️ Please fill all fields!");
                messageLabel.setTextFill(Color.ORANGE);
                return;
            }

            boolean success = crimeService.submitReport(
                currentUser.getUserId(), t, desc, loc, cat
            );

            if (success) {
                messageLabel.setText("✅ Crime Report Submitted Successfully!");
                messageLabel.setTextFill(Color.GREEN);
                titleField.clear();
                categoryBox.setValue(null);
                locationField.clear();
                descArea.clear();
            } else {
                messageLabel.setText("❌ Failed to submit report. Try again!");
                messageLabel.setTextFill(Color.RED);
            }
        });

        // ─── Back Action ───
        backBtn.setOnAction(e -> {
            DashboardController dash = new DashboardController(stage, currentUser);
            stage.setScene(dash.getScene());
        });

        // ─── Layout ───
        VBox layout = new VBox(12);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, subtitle,
            new Separator(),
            titleLabel, titleField,
            categoryLabel, categoryBox,
            locationLabel, locationField,
            descLabel, descArea,
            messageLabel,
            submitBtn,
            new Separator(),
            backBtn
        );

        return new Scene(layout, 600, 680);
    }
}