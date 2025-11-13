package com.example;

import javafx.stage.Stage;
import java.io.IOException;

public class SceneController {

    private Stage stage;
    private Level1Scene currentLevel1Scene;

    public SceneController(Stage stage) {
        this.stage = stage;
    }

    public void switchToLevel1() throws IOException {
        // Stop and cleanup current scene if exists
        if (currentLevel1Scene != null) {
            currentLevel1Scene.stop();
        }

        // Create new Level 1 scene
        currentLevel1Scene = new Level1Scene(stage, this);

        // Set the scene on the stage
        stage.setScene(currentLevel1Scene.getScene());
    }

    public void switchToDeathScreen() throws IOException {
        // Stop current game loop
        if (currentLevel1Scene != null) {
            currentLevel1Scene.stop();
        }

        // Create death screen
        DeathScreen deathScreen = new DeathScreen(stage, this);

        // Set the scene on the stage
        stage.setScene(deathScreen.getScene());
    }
}