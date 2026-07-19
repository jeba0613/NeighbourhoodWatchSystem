package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import model.SosAlert;
import model.User;
import service.CrimeService;
import java.util.List;

public class SosAlertController {

    private Stage stage;
    private User currentUser;
    private CrimeService crimeService = new CrimeService();

    public SosAlertController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("🆘 SOS Alert System");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.RED);

        Text subtitle = new Text("Send emergency alert to your community!");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setFill(Color.LIGHTGRAY);

        // ─── SOS Button (Big Red) ───
        Button sosBtn = new Button("🆘 SEND SOS NOW!");
        sosBtn.setStyle(
            "-fx-background-color: #e74c3c;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 20 50;" +
            "-fx-background-radius: 50;" +
            "-fx-min-width: 300;"
        );

        // ─── Message Field ───
        Label messageLabel = new Label("Emergency Message:");
        messageLabel.setTextFill(Color.WHITE);
        TextField messageField = new TextField();
        messageField.setPromptText("e.g. Need immediate help!");
        messageField.setMaxWidth(400);
        messageField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Location Field ───
        Label locationLabel = new Label("Your Location:");
        locationLabel.setTextFill(Color.WHITE);
        TextField locationField = new TextField();
        locationField.setPromptText("e.g. Street Name, Landmark");
        locationField.setMaxWidth(400);
        locationField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        // ─── Status Label ───
        Label statusLabel = new Label("");
        statusLabel.setTextFill(Color.GREEN);
        statusLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        // ─── Active Alerts Section ───
        Text alertsTitle = new Text("🔴 Active SOS Alerts:");
        alertsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        alertsTitle.setFill(Color.WHITE);

        VBox alertsList = new VBox(8);
        alertsList.setPadding(new Insets(5));
        loadActiveAlerts(alertsList);

        ScrollPane scroll = new ScrollPane(alertsList);
        scroll.setStyle("-fx-background: #1a1a2e;");
        scroll.setFitToWidth(true);
        scroll.setMaxHeight(150);

        // ─── Back Button ───
        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle(
            "-fx-background-color: #7f8c8d;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 8 20;" +
            "-fx-background-radius: 8;"
        );

        // ─── SOS Action ───
        sosBtn.setOnAction(e -> {
            String msg = messageField.getText().trim();
            String loc = locationField.getText().trim();

            if (msg.isEmpty() || loc.isEmpty()) {
                statusLabel.setText("⚠️ Please fill message and location!");
                statusLabel.setTextFill(Color.ORANGE);
                return;
            }

            boolean success = crimeService.sendSOS(
                currentUser.getUserId(), msg, loc
            );

            if (success) {
                statusLabel.setText("✅ SOS Alert Sent! Help is on the way!");
                statusLabel.setTextFill(Color.GREEN);
                messageField.clear();
                locationField.clear();
                loadActiveAlerts(alertsList);
            } else {
                statusLabel.setText("❌ Failed to send SOS. Try again!");
                statusLabel.setTextFill(Color.RED);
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
            messageLabel, messageField,
            locationLabel, locationField,
            statusLabel,
            sosBtn,
            new Separator(),
            alertsTitle,
            scroll,
            new Separator(),
            backBtn
        );

        return new Scene(layout, 600, 700);
    }

    // ─── Load Active Alerts ───
    private void loadActiveAlerts(VBox alertsList) {
        alertsList.getChildren().clear();
        List<SosAlert> alerts = crimeService.getActiveAlerts();

        if (alerts.isEmpty()) {
            Label noAlerts = new Label("✅ No active SOS alerts!");
            noAlerts.setTextFill(Color.LIGHTGREEN);
            alertsList.getChildren().add(noAlerts);
        } else {
            for (SosAlert alert : alerts) {
                VBox card = new VBox(4);
                card.setPadding(new Insets(8));
                card.setStyle(
                    "-fx-background-color: #7f0000;" +
                    "-fx-background-radius: 8;"
                );

                Label msg = new Label("🆘 " + alert.getMessage());
                msg.setTextFill(Color.WHITE);
                msg.setFont(Font.font("Arial", FontWeight.BOLD, 12));

                Label loc = new Label("📍 " + alert.getLocation());
                loc.setTextFill(Color.LIGHTGRAY);

                Button resolveBtn = new Button("✅ Resolve");
                resolveBtn.setStyle(
                    "-fx-background-color: #27ae60;" +
                    "-fx-text-fill: white;" +
                    "-fx-padding: 4 10;" +
                    "-fx-background-radius: 5;"
                );
                resolveBtn.setOnAction(e -> {
                    crimeService.resolveAlert(alert.getAlertId());
                    loadActiveAlerts(alertsList);
                });

                card.getChildren().addAll(msg, loc, resolveBtn);
                alertsList.getChildren().add(card);
            }
        }
    }
}