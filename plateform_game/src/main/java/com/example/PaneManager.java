package com.example;

import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class PaneManager {

    //Attributes
    private Scene scene;
    private PaneLevelOne levelOnePane;

    //Constructors
    public PaneManager(Scene scene) {
        this.scene = scene;
        levelOnePane = new PaneLevelOne(this);
    }

    //Methods
    public void startGame(Stage stage) throws IOException {
        scene.setRoot(levelOnePane);
        levelOnePane.startLevelOne(stage, scene);
    }

    public void showDeathScreen() {
        levelOnePane.handleObelixDeath();
    }

    //Getters
    public Scene getScene() {
        return scene;
    }
}