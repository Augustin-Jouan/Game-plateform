package com.example.Pane;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PaneVictoryScreen extends Pane {

    // Global attributes
    private final PaneManager paneManager;
    private final Button startButton;
    private final Button optionsButton;
    private final Button quitButton;
    private int score;

    public PaneVictoryScreen(PaneManager paneManager) {
        this.paneManager = paneManager;

        // Set background image
        Image bgImage = new Image(getClass().getResourceAsStream("/asset/pane/navmenu.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.fitWidthProperty().bind(this.widthProperty());
        bgImageView.fitHeightProperty().bind(this.heightProperty());
        getChildren().add(bgImageView);

        // Create buttons
        startButton = createButton("Recommencer");
        optionsButton = createButton("Options");
        quitButton = createButton("Quitter");

        // Add hover effect
        addHoverEffect(startButton);
        addHoverEffect(optionsButton);
        addHoverEffect(quitButton);

        // Add buttons to pane
        getChildren().addAll(startButton, optionsButton, quitButton);

        // Bind button positions proportionally
        startButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(startButton.widthProperty().divide(2)));
        startButton.layoutYProperty().bind(this.heightProperty().multiply(0.55));

        optionsButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(optionsButton.widthProperty().divide(2)));
        optionsButton.layoutYProperty().bind(this.heightProperty().multiply(0.67));

        quitButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(quitButton.widthProperty().divide(2)));
        quitButton.layoutYProperty().bind(this.heightProperty().multiply(0.8));

        // Add button actions
        startButton.setOnAction(e -> {
            Stage stage = (Stage) this.getScene().getWindow();
            try {
                paneManager.startGame(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        optionsButton.setOnAction(e -> {
            Scene currentScene = this.getScene();
            if (currentScene == null) {
                System.err.println("PaneNavigationMenu not attached to a Scene yet");
                return;
            }
            Stage stage = (Stage) currentScene.getWindow();
            try {
                paneManager.showOptionsScreen(stage, currentScene, score);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        quitButton.setOnAction(e -> {
            System.exit(0);
        });
    }

    private Button createButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(275);
        button.setPrefHeight(60);
        button.setFont(Font.font(24));
        button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2;");
        button.setAlignment(Pos.CENTER);
        return button;
    }

    private void addHoverEffect(Button button) {
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: rgba(255,255,255,0.3); -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2;"));
    }

    // Methods
    public void startVictoryScreen(Stage stage, javafx.scene.Scene scene, int score) {}

}