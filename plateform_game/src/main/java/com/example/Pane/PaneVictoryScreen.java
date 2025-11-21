package com.example.Pane;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.IOException;

public class PaneVictoryScreen extends Pane {

    // Global attributes
    private PaneManager manager;


    public PaneVictoryScreen(PaneManager manager) {
        this.manager = manager;
    }

    // Methods
    public void startVictoryScreen(Stage stage, Scene scene,int score) throws IOException {

        // Texts
        Text mainText = new Text("You have won.");
        Text scoreText = new Text("Score : " + score);
        Button restartButton = new Button("Start again?");
        Button quitButton = new Button("Quit?");

        // Position the buttons
        restartButton.setLayoutX(100);
        restartButton.setLayoutY(100);

        quitButton.setLayoutX(100);
        quitButton.setLayoutY(150);

        // Add button actions
        restartButton.setOnAction(e -> {
            try {
                manager.startGame(stage);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        quitButton.setOnAction(e -> stage.close());

        mainText.setFont(new Font(50));
        restartButton.setFont(new Font(25));
        quitButton.setFont(new Font(25));

        // Centering text

        restartButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(restartButton.widthProperty().divide(2)));
        restartButton.layoutYProperty().bind(this.heightProperty().multiply(0.55));

        quitButton.layoutXProperty().bind(this.widthProperty().multiply(0.5).subtract(quitButton.widthProperty().divide(2)));
        quitButton.layoutYProperty().bind(this.heightProperty().multiply(0.8));


        //mainText.setX(1280 / 2 - mainText.getLayoutBounds().getWidth() / 2);
        //mainText.setY(720 / 2);

        //quitButton.setLayoutX(1280 / 2 - quitButton.getLayoutBounds().getWidth() / 2);
        //quitButton.setLayoutY(720 / 2 + 50);

        //scoreText.setFont(new Font(50));
        //scoreText.setX(1280 / 2 - scoreText.getLayoutBounds().getWidth() / 2);
        //scoreText.setY(720 / 2 + mainText.getLayoutBounds().getHeight() + quitButton.getLayoutBounds().getHeight() + 100);


        // Add to pane (this)
        this.getChildren().add(mainText);
        this.getChildren().add(restartButton);
        this.getChildren().add(quitButton);
        this.getChildren().add(scoreText);

    }
}