package com.example.Pane;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class  PaneNavigationMenu extends Pane {

    // Global attributes
    private PaneManager manager;

    // Constructors
    public PaneNavigationMenu(PaneManager manager) {
        this.manager = manager;
    }

    // Methods
    public void startNavigationMenu(Stage stage, Scene scene) throws IOException {

        // Buttons
        Button startGame = new Button("Start");
        Button quitGame = new Button("Quit");

        // Position the buttons
        startGame.setLayoutX(100);
        startGame.setLayoutY(100);

        quitGame.setLayoutX(100);
        quitGame.setLayoutY(150);

        // Add button actions
        startGame.setOnAction(e -> {
            try {
                manager.startGame(stage);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        quitGame.setOnAction(e -> stage.close());

        // ADD BUTTONS TO THE PANE - This is what was missing!
        this.getChildren().addAll(startGame, quitGame);
    }
}