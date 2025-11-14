package com.example;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;

public class App extends Application {

    private Pane root;
    private Obelix obelix;
    private Legionary legionary;
    public static final double GRAVITY = 0.5;
    private Camera camera;
    private Label obelixHpLabel;

    @Override
    public void start(Stage stage) throws IOException {
        Pane root = new Pane();
        Scene scene = new Scene(root, 1280, 720);

        PaneManager manager = new PaneManager(scene);
        manager.startGame(stage);

        stage.setScene(scene);
        stage.setTitle("Obelix Game");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }


    public void deathScreen() {
        root.getChildren().clear();
        //root.setStyle("-fx-background-color: black;");
        Text mainText = new Text();
        Text secondaryText = new Text();
        mainText.setText("Vous avez perdu.");
        secondaryText.setText("Souhaitez-vous recommencer ?");
        Font font = new Font(50);
        mainText.setFont(font);
        font = new Font(25);
        secondaryText.setFont(font);
        mainText.setX(1280 / 2 - mainText.getBoundsInLocal().getWidth() / 2);
        secondaryText.setX(1280 / 2 - secondaryText.getBoundsInLocal().getWidth() / 2);
        mainText.setY(720 / 2);
        secondaryText.setY(720 / 2 + mainText.getBoundsInLocal().getHeight());
        root.getChildren().add(mainText);
        root.getChildren().add(secondaryText);
    }

    public void kill(List<Enemy> enemies2){
        for (Enemy enemy : enemies2){
            enemy.destroy();
            this.enemies.remove(enemy);
        }
    }
}