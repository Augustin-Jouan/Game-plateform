package com.example;

import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    public static final double GRAVITY = 0.5;

    private SceneController sceneController;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Asterix Platformer");

        // Create the scene controller and pass it the stage
        sceneController = new SceneController(stage);

        // Start with Level 1
        sceneController.switchToLevel1();

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}