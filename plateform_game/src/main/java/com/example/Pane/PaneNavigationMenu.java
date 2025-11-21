package com.example.Pane;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PaneNavigationMenu extends Pane {

    private final PaneManager paneManager;
    private final Button startButton;
    private final Button optionsButton;
    private final Button quitButton;

    public PaneNavigationMenu(PaneManager paneManager) {
        this.paneManager = paneManager;

        // Set background image
        Image bgImage = new Image(getClass().getResourceAsStream("/asset/pane/navigationmenu.png"));
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.fitWidthProperty().bind(this.widthProperty());
        bgImageView.fitHeightProperty().bind(this.heightProperty());
        getChildren().add(bgImageView);

        // Create buttons
        startButton = createButton("Start");
        optionsButton = createButton("Options");
        quitButton = createButton("Quit");

        // Position buttons (adjust X/Y to match your background image)
//        startButton.setLayoutX(500);
//        startButton.setLayoutY(400);

//        optionsButton.setLayoutX(500);
//        optionsButton.setLayoutY(490);

//        quitButton.setLayoutX(500);
//        quitButton.setLayoutY(580);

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

        // Bind button size to window size
        startButton.prefWidthProperty().bind(this.widthProperty().multiply(0.3));  // 30% of pane width
        optionsButton.prefWidthProperty().bind(this.widthProperty().multiply(0.3));
        quitButton.prefWidthProperty().bind(this.widthProperty().multiply(0.3));

        startButton.prefHeightProperty().bind(this.heightProperty().multiply(0.08)); // 8% of pane height
        optionsButton.prefHeightProperty().bind(this.heightProperty().multiply(0.08));
        quitButton.prefHeightProperty().bind(this.heightProperty().multiply(0.08));

        // Bind font size to pane width (or height)
        startButton.styleProperty().bind(this.widthProperty().multiply(0.03).asString(
                "-fx-background-color: transparent; -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2; -fx-font-size: %.0fpx;"
        ));
        optionsButton.styleProperty().bind(this.widthProperty().multiply(0.03).asString(
                "-fx-background-color: transparent; -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2; -fx-font-size: %.0fpx;"
        ));
        quitButton.styleProperty().bind(this.widthProperty().multiply(0.03).asString(
                "-fx-background-color: transparent; -fx-text-fill: white; -fx-border-color: white; -fx-border-width: 2; -fx-font-size: %.0fpx;"
        ));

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
            System.out.println("Options clicked!"); // placeholder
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
}