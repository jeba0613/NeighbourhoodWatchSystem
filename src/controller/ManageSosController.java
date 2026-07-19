package controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import dao.SosAlertDAO;
import model.SosAlert;
import model.User;
import java.util.List;

public class ManageSosController {

    private Stage stage;
    private User currentUser;
    private SosAlertDAO sosDAO = new SosAlertDAO();

    public ManageSosController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        Text title = new Text("🆘 Manage SOS Alerts");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);

        // ─── UPDATE SECTION ───
        Text updateTitle = new Text("✏️ Update Alert Status");
        updateTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        updateTitle.setFill(Color.GOLD);

        TextField alertIdField = new TextField();
        alertIdField.setPromptText("Enter Alert ID");
        alertIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Active", "Resolved");
        statusBox.setPromptText("Select Status");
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
                int alertId = Integer.parseInt(alertIdField.getText());
                String status = statusBox.getValue();
                if (status == null) {
                    updateMsg.setText("⚠️ Select a status!");
                    updateMsg.setTextFill(Color.ORANGE);
                    return;
                }
                boolean success = sosDAO.updateAlertStatus(alertId, status);
                if (success) {
                    updateMsg.setText("✅ Status Updated Successfully!");
                    updateMsg.setTextFill(Color.GREEN);
                    alertIdField.clear();
                    statusBox.setValue(null);
                } else {
                    updateMsg.setText("❌ Update Failed!");
                    updateMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                updateMsg.setText("⚠️ Enter valid Alert ID!");
                updateMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── DELETE SECTION ───
        Text deleteTitle = new Text("🗑️ Delete SOS Alert");
        deleteTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        deleteTitle.setFill(Color.RED);

        TextField deleteIdField = new TextField();
        deleteIdField.setPromptText("Enter Alert ID to Delete");
        deleteIdField.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        Label deleteMsg = new Label("");
        deleteMsg.setTextFill(Color.GREEN);

        Button deleteBtn = new Button("🗑️ Delete Alert");
        deleteBtn.setStyle(
            "-fx-background-color: #e74c3c;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        deleteBtn.setOnAction(e -> {
            try {
                int alertId = Integer.parseInt(deleteIdField.getText());
                boolean success = sosDAO.deleteAlert(alertId);
                if (success) {
                    deleteMsg.setText("✅ Alert Deleted Successfully!");
                    deleteMsg.setTextFill(Color.GREEN);
                    deleteIdField.clear();
                } else {
                    deleteMsg.setText("❌ Delete Failed!");
                    deleteMsg.setTextFill(Color.RED);
                }
            } catch (NumberFormatException ex) {
                deleteMsg.setText("⚠️ Enter valid Alert ID!");
                deleteMsg.setTextFill(Color.ORANGE);
            }
        });

        // ─── VIEW ALERTS ───
        Text viewTitle = new Text("🔴 All SOS Alerts:");
        viewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        viewTitle.setFill(Color.WHITE);

        VBox alertsList = new VBox(8);
        loadAlerts(alertsList);

        ScrollPane scroll = new ScrollPane(alertsList);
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
            alertIdField, statusBox,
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

    private void loadAlerts(VBox alertsList) {
        alertsList.getChildren().clear();
        List<SosAlert> alerts = sosDAO.getAllAlerts();
        if (alerts.isEmpty()) {
            Label noData = new Label("No alerts found!");
            noData.setTextFill(Color.LIGHTGRAY);
            alertsList.getChildren().add(noData);
        } else {
            for (SosAlert a : alerts) {
                VBox card = new VBox(4);
                card.setPadding(new Insets(8));
                card.setStyle(
                    "-fx-background-color: #16213e;" +
                    "-fx-background-radius: 8;"
                );
                Label info = new Label(
                    "ID: " + a.getAlertId() +
                    " | " + a.getMessage() +
                    " | " + a.getLocation() +
                    " | Status: " + a.getStatus()
                );
                info.setTextFill(Color.WHITE);
                card.getChildren().add(info);
                alertsList.getChildren().add(card);
            }
        }
    }
}
