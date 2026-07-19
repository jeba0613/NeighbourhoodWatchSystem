package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import model.CrimeReport;
import model.User;
import service.CrimeService;
import java.util.List;

public class ViewReportsController {

    private Stage stage;
    private User currentUser;
    private CrimeService crimeService = new CrimeService();

    public ViewReportsController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        Text title = new Text("📋 Crime Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);

        // ─── Reports List ───
        VBox reportsList = new VBox(10);
        reportsList.setPadding(new Insets(10));

        List<CrimeReport> reports = crimeService.getAllReports();
        if (reports.isEmpty()) {
            Label noData = new Label("No reports found!");
            noData.setTextFill(Color.LIGHTGRAY);
            reportsList.getChildren().add(noData);
        } else {
            for (CrimeReport r : reports) {
                VBox card = new VBox(5);
                card.setPadding(new Insets(10));
                card.setStyle(
                    "-fx-background-color: #16213e;" +
                    "-fx-background-radius: 8;"
                );
                Label t = new Label("🚨 " + r.getTitle());
                t.setTextFill(Color.WHITE);
                t.setFont(Font.font("Arial", FontWeight.BOLD, 13));
                Label loc = new Label("📍 " + r.getLocation() + " | " + r.getCategory());
                loc.setTextFill(Color.LIGHTGRAY);
                Label status = new Label("Status: " + r.getStatus());
                status.setTextFill(r.getStatus().equals("Pending") ? Color.ORANGE : Color.GREEN);
                card.getChildren().addAll(t, loc, status);
                reportsList.getChildren().add(card);
            }
        }

        ScrollPane scroll = new ScrollPane(reportsList);
        scroll.setStyle("-fx-background: #1a1a2e;");
        scroll.setFitToWidth(true);

        Button backBtn = new Button("← Back");
        backBtn.setStyle(
            "-fx-background-color: #7f8c8d;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 8 20;" +
            "-fx-background-radius: 8;"
        );
        backBtn.setOnAction(e -> {
            DashboardController dash = new DashboardController(stage, currentUser);
            stage.setScene(dash.getScene());
        });

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(title, new Separator(), scroll, backBtn);

        return new Scene(layout, 600, 600);
    }
}