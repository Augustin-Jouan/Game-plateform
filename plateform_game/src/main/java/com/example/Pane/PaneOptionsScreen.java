package com.example.Pane;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PaneOptionsScreen extends Pane {

    // Global attributes
    private final PaneManager paneManager;
    private final Button quitButton;

    public PaneOptionsScreen(PaneManager paneManager) {
        this.paneManager = paneManager;

        // Set background image
        Image bgImage = new Image(getClass().getResourceAsStream("/asset/pane/navmenu.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.fitWidthProperty().bind(this.widthProperty());
        bgImageView.fitHeightProperty().bind(this.heightProperty());
        getChildren().add(bgImageView);

        // Create buttons
        quitButton = createButton("Quitter");

        // Add hover effect
        addHoverEffect(quitButton);

        // Add buttons to pane
        getChildren().addAll(quitButton);

        // Bind button positions proportionally
        quitButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(quitButton.widthProperty().divide(2)));
        quitButton.layoutYProperty().bind(this.heightProperty().multiply(0.8));

        // Add button actions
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
    public void startOptionsScreen(Stage stage, javafx.scene.Scene scene, int score) {}

}