package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import dao.CrimeReportDAO;
import model.CrimeReport;
import model.User;
import java.util.List;

public class ManageCrimeController {

    private Stage stage;
    private User currentUser;
    private CrimeReportDAO crimeDAO = new CrimeReportDAO();

    public ManageCrimeController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        Text title = new Text("🚨 Manage Crime Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);

        // ─── UPDATE STATUS SECTION ───
        Text updateTitle = new Text("✏️ Update Report Status");
        updateTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        updateTitle.setFill(Color.GOLD);

        TextField reportIdField = new TextField();
        reportIdField.setPromptText("Enter Report ID");
        reportIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Pending", "Investigating", "Resolved", "Closed");
        statusBox.setPromptText("Select New Status");
        statusBox.setStyle("-fx-background-radius: 8;");

        Label updateMsg = new Label("");
        updateMsg.setTextFill(Color.GREEN);

        Button updateBtn = new Button("✏️ Update Status");
        updateBtn.setStyle(
            "-fx-background-color: #f39c12;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        updateBtn.setOnAction(e -> {
            try {
                int reportId = Integer.parseInt(reportIdField.getText());
                String status = statusBox.getValue();
                if (status == null) {
                    updateMsg.setText("⚠️ Select a status!");
                    updateMsg.setTextFill(Color.ORANGE);
                    return;
                }
                boolean success = crimeDAO.updateStatus(reportId, status);
                if (success) {
                    updateMsg.setText("✅ Status Updated Successfully!");
                    updateMsg.setTextFill(Color.GREEN);
                    reportIdField.clear();
                    statusBox.setValue(null);
                } else {
                    updateMsg.setText("❌ Update Failed!");
                    updateMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                updateMsg.setText("⚠️ Enter valid Report ID!");
                updateMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── DELETE SECTION ───
        Text deleteTitle = new Text("🗑️ Delete Crime Report");
        deleteTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        deleteTitle.setFill(Color.RED);

        TextField deleteIdField = new TextField();
        deleteIdField.setPromptText("Enter Report ID to Delete");
        deleteIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        Label deleteMsg = new Label("");
        deleteMsg.setTextFill(Color.GREEN);

        Button deleteBtn = new Button("🗑️ Delete Report");
        deleteBtn.setStyle(
            "-fx-background-color: #e74c3c;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        deleteBtn.setOnAction(e -> {
            try {
                int reportId = Integer.parseInt(deleteIdField.getText());
                boolean success = crimeDAO.deleteReport(reportId);
                if (success) {
                    deleteMsg.setText("✅ Report Deleted Successfully!");
                    deleteMsg.setTextFill(Color.GREEN);
                    deleteIdField.clear();
                } else {
                    deleteMsg.setText("❌ Delete Failed!");
                    deleteMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                deleteMsg.setText("⚠️ Enter valid Report ID!");
                deleteMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── VIEW REPORTS ───
        Text viewTitle = new Text("📋 All Crime Reports:");
        viewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        viewTitle.setFill(Color.WHITE);

        VBox reportsList = new VBox(8);
        loadReports(reportsList);

        ScrollPane scroll = new ScrollPane(reportsList);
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

        // ─── Layout ───
        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, new Separator(),
            updateTitle,
            reportIdField, statusBox,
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

    private void loadReports(VBox reportsList) {
        reportsList.getChildren().clear();
        List<CrimeReport> reports = crimeDAO.getAllReports();
        if (reports.isEmpty()) {
            Label noData = new Label("No reports found!");
            noData.setTextFill(Color.LIGHTGRAY);
            reportsList.getChildren().add(noData);
        } else {
            for (CrimeReport r : reports) {
                VBox card = new VBox(4);
                card.setPadding(new Insets(8));
                card.setStyle(
                    "-fx-background-color: #16213e;" +
                    "-fx-background-radius: 8;"
                );
                Label info = new Label(
                    "ID: " + r.getReportId() +
                    " | " + r.getTitle() +
                    " | " + r.getLocation() +
                    " | Status: " + r.getStatus()
                );
                info.setTextFill(Color.WHITE);
                card.getChildren().add(info);
                reportsList.getChildren().add(card);
            }
        }
    }
}