package com.example;

import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class PaneDeathScreen extends Pane {

    public PaneDeathScreen() {

        // Texts
        Text mainText = new Text("You have lost.");
        Text secondaryText = new Text("Would you like to start again?");

        mainText.setFont(new Font(50));
        secondaryText.setFont(new Font(25));

        // Centering text
        mainText.setX(1280 / 2 - mainText.getLayoutBounds().getWidth() / 2);
        mainText.setY(720 / 2);

        secondaryText.setX(1280 / 2 - secondaryText.getLayoutBounds().getWidth() / 2);
        secondaryText.setY(720 / 2 + 50);

        // Add to pane (this)
        this.getChildren().add(mainText);
        this.getChildren().add(secondaryText);
    }
}