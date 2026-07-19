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
import java.util.List;

public class LeaderboardController {

    private Stage stage;
    private User currentUser;
    private UserService userService = new UserService();

    public LeaderboardController(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
    }

    public Scene getScene() {

        // ─── Title ───
        Text title = new Text("🏆 Community Leaderboard");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.GOLD);

        Text subtitle = new Text("Top community heroes ranked by points!");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setFill(Color.LIGHTGRAY);

        // ─── Your Rank Box ───
        VBox yourRankBox = new VBox(5);
        yourRankBox.setAlignment(Pos.CENTER);
        yourRankBox.setPadding(new Insets(15));
        yourRankBox.setStyle(
            "-fx-background-color: #2c3e50;" +
            "-fx-background-radius: 10;"
        );

        Text yourName = new Text("👤 " + currentUser.getName());
        yourName.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        yourName.setFill(Color.WHITE);

        Text yourPoints = new Text("⭐ Your Points: " + currentUser.getPoints());
        yourPoints.setFont(Font.font("Arial", 14));
        yourPoints.setFill(Color.GOLD);

        Text yourArea = new Text("📍 " + currentUser.getArea());
        yourArea.setFont(Font.font("Arial", 12));
        yourArea.setFill(Color.LIGHTGRAY);

        yourRankBox.getChildren().addAll(yourName, yourPoints, yourArea);

        // ─── Leaderboard List ───
        VBox leaderList = new VBox(8);
        leaderList.setPadding(new Insets(10));

        List<User> users = userService.getLeaderboard();

        if (users.isEmpty()) {
            Label noData = new Label("No users found!");
            noData.setTextFill(Color.LIGHTGRAY);
            leaderList.getChildren().add(noData);
        } else {
            int rank = 1;
            for (User u : users) {

                // ─── Rank Medal ───
                String medal = "";
                String cardColor = "#16213e";
                if (rank == 1) { medal = "🥇"; cardColor = "#7d6608"; }
                else if (rank == 2) { medal = "🥈"; cardColor = "#626567"; }
                else if (rank == 3) { medal = "🥉"; cardColor = "#784212"; }
                else { medal = "#" + rank; }

                HBox card = new HBox(15);
                card.setPadding(new Insets(12));
                card.setAlignment(Pos.CENTER_LEFT);
                card.setStyle(
                    "-fx-background-color: " + cardColor + ";" +
                    "-fx-background-radius: 8;"
                );

                // Highlight current user
                if (u.getUserId() == currentUser.getUserId()) {
                    card.setStyle(
                        "-fx-background-color: #1a5276;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #3498db;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-width: 2;"
                    );
                }

                Text rankText = new Text(medal);
                rankText.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                rankText.setFill(Color.WHITE);

                VBox userInfo = new VBox(3);
                Text nameText = new Text(u.getName());
                nameText.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                nameText.setFill(Color.WHITE);

                Text areaText = new Text("📍 " + u.getArea());
                areaText.setFont(Font.font("Arial", 11));
                areaText.setFill(Color.LIGHTGRAY);

                userInfo.getChildren().addAll(nameText, areaText);

                // Points on right side
                Text pointsText = new Text("⭐ " + u.getPoints() + " pts");
                pointsText.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                pointsText.setFill(Color.GOLD);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                card.getChildren().addAll(rankText, userInfo, spacer, pointsText);
                leaderList.getChildren().add(card);
                rank++;
            }
        }

        ScrollPane scroll = new ScrollPane(leaderList);
        scroll.setStyle("-fx-background: #1a1a2e;");
        scroll.setFitToWidth(true);
        scroll.setMaxHeight(350);

        // ─── Back Button ───
        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle(
            "-fx-background-color: #7f8c8d;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 25;" +
            "-fx-background-radius: 8;"
        );
        backBtn.setOnAction(e -> {
            DashboardController dash = new DashboardController(stage, currentUser);
            stage.setScene(dash.getScene());
        });

        // ─── Main Layout ───
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #1a1a2e;");
        layout.getChildren().addAll(
            title, subtitle,
            new Separator(),
            yourRankBox,
            new Separator(),
            new Text("") {{
                setFill(Color.WHITE);
                setFont(Font.font("Arial", FontWeight.BOLD, 16));
                setText("🏅 All Rankings:");
            }},
            scroll,
            new Separator(),
            backBtn
        );

        return new Scene(layout, 600, 700);
    }
}

