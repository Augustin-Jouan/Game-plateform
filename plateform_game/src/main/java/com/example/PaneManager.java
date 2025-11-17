package com.example;

import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class PaneManager {

    //Attributes
    private Scene scene;
    private PaneLevelOne levelOnePane;
    private PaneNavigationMenu paneNavigationMenu;

    //Constructors
    public PaneManager(Scene scene) {
        this.scene = scene;
        levelOnePane = new PaneLevelOne(this);
        paneNavigationMenu = new PaneNavigationMenu(this);
    }

    //Methods
    public void navigationMenu(Stage stage) throws IOException {
        scene.setRoot(paneNavigationMenu);
        paneNavigationMenu.startNavigationMenu(stage, scene);
    }

    public void startGame(Stage stage) throws IOException {
        scene.setRoot(levelOnePane);
        levelOnePane.startLevelOne(stage, scene);
    }

    public void showDeathScreen() {
        PaneDeathScreen death = new PaneDeathScreen();
        scene.setRoot(death);
    }

    //Getters
    public Scene getScene() {
        return scene;
    }
}