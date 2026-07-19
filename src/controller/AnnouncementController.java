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

public class AnnouncementController {

    private Stage stage;
    private User currentUser;

    public AnnouncementController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        Text title = new Text("📢 Community Announcements");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);

        // ─── Add Announcement ───
        TextField annTitle = new TextField();
        annTitle.setPromptText("Announcement Title");
        annTitle.setStyle("-fx-background-radius: 8; -fx-padding: 8;");

        TextArea annMessage = new TextArea();
        annMessage.setPromptText("Write your announcement here...");
        annMessage.setMaxHeight(100);
        annMessage.setStyle("-fx-background-radius: 8;");

        Label messageLabel = new Label("");
        messageLabel.setTextFill(Color.GREEN);

        Button postBtn = new Button("📢 Post Announcement");
        postBtn.setStyle(
            "-fx-background-color: #1abc9c;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 20;" +
            "-fx-background-radius: 8;"
        );

        postBtn.setOnAction(e -> {
            if (annTitle.getText().isEmpty() || annMessage.getText().isEmpty()) {
                messageLabel.setText("⚠️ Please fill all fields!");
                messageLabel.setTextFill(Color.ORANGE);
            } else {
                messageLabel.setText("✅ Announcement Posted Successfully!");
                messageLabel.setTextFill(Color.GREEN);
                annTitle.clear();
                annMessage.clear();
            }
        });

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
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, new Separator(),
            annTitle, annMessage,
            messageLabel, postBtn,
            new Separator(), backBtn
        );

        return new Scene(layout, 600, 500);
    }
}
