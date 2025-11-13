package com.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class Level1Scene {

    private Scene scene;
    private Pane root;
    private Obelix obelix;
    private Legionary legionary;
    public static final double GRAVITY = 0.5;
    private FactoryEntity factory;
    private KeyFactory keyFactory;
    private KeyHandler keyHandler;
    private keyReleaseHandler keyReleaseHandler;
    private Camera camera;
    private Level level;
    private Timeline gameLoop;
    private SceneController sceneController;

    public Level1Scene(Stage stage, SceneController sceneController) throws IOException {
        this.sceneController = sceneController;

        // Initialize camera
        Location location_camera = new Location(0, 0);
        camera = new Camera(location_camera, 100, 1280, 720);

        // Initialize root and scene
        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);

        // Initialize factory and level
        factory = new FactoryEntity(root, camera);
        level = new Level(root, camera);

        // Create entities
        obelix = factory.newObelix(500, 100);
        legionary = factory.newDefaultLegionary(150, 150);

        // Set camera focus
        camera.setFocus(obelix);

        // Initialize key handlers
        keyFactory = new KeyFactory();
        keyHandler = keyFactory.createBasic(obelix, scene, this);
        keyReleaseHandler = keyFactory.createRelease(obelix, scene);

        // Initialize game loop
        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update());
        gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();
    }

    public Scene getScene() {
        return scene;
    }

    private void update() {
        camera.update();

        // Update positions
        obelix.update();
        legionary.update();

        // Update animations
        obelix.updateSprite();

        // Handle collisions
        Collision.handleAll(obelix, legionary, level);

        // Display blocks
        for (Block block : level.getBlocks()) {
            block.display();
        }
    }

    public void triggerDeathScreen() {
        try {
            sceneController.switchToDeathScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
        // Clean up resources if needed
        root.getChildren().clear();
    }

    // Getters for entities if needed by KeyHandler
    public Obelix getObelix() {
        return obelix;
    }

    public Camera getCamera() {
        return camera;
    }

    public Level getLevel() {
        return level;
    }
}