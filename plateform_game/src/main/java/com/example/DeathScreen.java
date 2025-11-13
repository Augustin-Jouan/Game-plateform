package com.example;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import java.io.IOException;

public class DeathScreen {

    private Scene scene;
    private Pane root;
    private SceneController sceneController;

    public DeathScreen(Stage stage, SceneController sceneController) throws IOException {
        this.sceneController = sceneController;

        // Create root pane
        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);

        // Optional: Set background color
        // root.setStyle("-fx-background-color: black;");

        // Create main text
        Text mainText = new Text();
        mainText.setText("Vous avez perdu.");
        Font mainFont = new Font(50);
        mainText.setFont(mainFont);

        // Create secondary text
        Text secondaryText = new Text();
        secondaryText.setText("Souhaitez-vous recommencer ?");
        Font secondaryFont = new Font(25);
        secondaryText.setFont(secondaryFont);

        // Create instruction text
        Text instructionText = new Text();
        instructionText.setText("Appuyez sur ENTRÉE pour recommencer");
        Font instructionFont = new Font(20);
        instructionText.setFont(instructionFont);

        // Position main text (centered)
        mainText.setX((double) 1280 / 2 - mainText.getBoundsInLocal().getWidth() / 2);
        mainText.setY((double) 720 / 2 - 50);

        // Position secondary text (below main text)
        secondaryText.setX((double) 1280 / 2 - secondaryText.getBoundsInLocal().getWidth() / 2);
        secondaryText.setY((double) 720 / 2 + mainText.getBoundsInLocal().getHeight());

        // Position instruction text (below secondary text)
        instructionText.setX((double) 1280 / 2 - instructionText.getBoundsInLocal().getWidth() / 2);
        instructionText.setY((double) 720 / 2 + mainText.getBoundsInLocal().getHeight() + 60);

        // Add texts to root
        root.getChildren().addAll(mainText, secondaryText, instructionText);

        // Add key listener to restart game
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                try {
                    sceneController.switchToLevel1();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Scene getScene() {
        return scene;
    }
}