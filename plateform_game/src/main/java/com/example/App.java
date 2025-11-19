package com.example;

import java.io.IOException;

import com.example.Pane.PaneManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class App extends Application {

    //Global attributes
    public static final double GRAVITY = 0.5;

    @Override
    public void start(Stage stage) throws IOException {
        Pane root = new Pane();
        Scene scene = new Scene(root, 1280, 720);

        PaneManager manager = new PaneManager(scene);
        manager.navigationMenu(stage);

        stage.setScene(scene);
        stage.setTitle("Obelix Game");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}