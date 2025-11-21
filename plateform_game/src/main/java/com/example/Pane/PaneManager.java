package com.example.Pane;

import com.example.PaneVictoryScreen;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class PaneManager {

    // Attributes
    private Scene scene;
    private PaneLevelOne levelOnePane;
    private PaneNavigationMenu paneNavigationMenu;
    private PaneDeathScreen paneDeathScreen;
    private PaneVictoryScreen paneVictoryScreen;

    // Constructors
    public PaneManager(Scene scene) {
        this.scene = scene;
        levelOnePane = new PaneLevelOne(this);
        paneNavigationMenu = new PaneNavigationMenu(this); // Constructor already calls addMenuButtons()
        paneDeathScreen = new PaneDeathScreen(this);
        paneVictoryScreen = new PaneVictoryScreen(this);
    }

    // Methods
    public void navigationMenu(Stage stage) throws IOException {
        scene.setRoot(paneNavigationMenu);

        // Bind the menu pane to the scene size
        paneNavigationMenu.minWidthProperty().bind(scene.widthProperty());
        paneNavigationMenu.minHeightProperty().bind(scene.heightProperty());

        paneNavigationMenu.maxWidthProperty().bind(scene.widthProperty());
        paneNavigationMenu.maxHeightProperty().bind(scene.heightProperty());

        // No need to call addMenuButtons() here — it's private and already called in the constructor
    }

    public void startGame(Stage stage) throws IOException {
        scene.setRoot(levelOnePane);
        levelOnePane.startLevelOne(stage, scene);
    }

    public void showDeathScreen(Stage stage, Scene scene) throws IOException {
        scene.setRoot(paneDeathScreen);
        paneDeathScreen.startDeathScreen(stage, scene);
    }

    public void showVictoryScreen(Stage stage, Scene scene) throws IOException {
        scene.setRoot(paneVictoryScreen);
        paneVictoryScreen.startVictoryScreen(stage, scene);
    }

    // Getters
    public Scene getScene() {
        return scene;
    }
}