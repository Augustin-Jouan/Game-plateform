package com.example.Pane;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Background;
import javafx.scene.image.Image;
import java.io.IOException;

public class  PaneNavigationMenu extends Pane {

    // Global attributes
    private PaneManager manager;

    // Constructors
    public PaneNavigationMenu(PaneManager manager) {
        this.manager = manager;
        setBackgroundImage();
    }

    // Method to set background image
    private void setBackgroundImage() {
        try {
            // Load image from resources
            String imagePath = "/asset/pane/navigationmenu.png"; // Change to your image filename
            Image backgroundImage = new Image(getClass().getResourceAsStream(imagePath));

            // Create BackgroundImage with sizing options
            BackgroundImage bgImage = new BackgroundImage(
                    backgroundImage,
                    BackgroundRepeat.NO_REPEAT,   // Don't repeat horizontally
                    BackgroundRepeat.NO_REPEAT,   // Don't repeat vertically
                    BackgroundPosition.CENTER,     // Center the image
                    new BackgroundSize(
                            BackgroundSize.AUTO,       // Width
                            BackgroundSize.AUTO,       // Height
                            false,                     // Don't use width as percentage
                            false,                     // Don't use height as percentage
                            true,                      // Contain - fit within pane
                            false                      // Don't cover - use contain instead
                    )
            );

            // Set background
            this.setBackground(new Background(bgImage));

        } catch (Exception e) {
            System.err.println("Error loading background image: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Methods
    public void startNavigationMenu(Stage stage, Scene scene) throws IOException {

        // Buttons
        Button startGame = new Button("Start");
        Button quitGame = new Button("Quit");

        // Position the buttons
        startGame.setPrefWidth(120);
        quitGame.setPrefWidth(120);

        // Bind button positions to center them dynamically
        // Center horizontally
        startGame.layoutXProperty().bind(
                this.widthProperty().subtract(startGame.widthProperty()).divide(2)
        );
        quitGame.layoutXProperty().bind(
                this.widthProperty().subtract(quitGame.widthProperty()).divide(2)
        );

        // Center vertically with spacing
        startGame.layoutYProperty().bind(
                this.heightProperty().divide(2).subtract(40)
        );
        quitGame.layoutYProperty().bind(
                this.heightProperty().divide(2).add(10)
        );

        // Add button actions
        startGame.setOnAction(e -> {
            try {
                manager.startGame(stage);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        quitGame.setOnAction(e -> stage.close());

        this.getChildren().addAll(startGame, quitGame);
    }
}