package com.example;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;




public class App extends Application {

    private Scene scene;
    private Pane root;
    private Obelix obelix;
    private DefaultLegionary legionary;
    public static final double GRAVITY = 0.5;
    private FactoryEntity factory;
    private KeyFactory keyFactory;
    private KeyHandler keyHandler;
    private keyReleaseHandler keyReleaseHandler;
    private Camera camera;
    private Level level;

    @Override
    public void start(Stage stage) throws IOException{
        Location location_camera = new Location(0,0);
        camera = new Camera(location_camera,100,1280,720);

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);
        factory = new FactoryEntity(root,camera);

        level = new Level(root,camera);

        obelix = factory.newObelix(500, 100);

        

        legionary = factory.newDefaultLegionary(150, 150);
        legionary.accelerateX(3);

        camera.setFocus(obelix);

        stage.setScene(scene);
        stage.show();

        keyFactory = new KeyFactory();
        
        keyHandler = keyFactory.createBasic(obelix,scene);
        keyReleaseHandler = keyFactory.createRelease(obelix,scene);

        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update(level));
        Timeline gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();

    }

    public static void main(String[] args) {
        launch();   
    }

    public void update(Level level) {
        camera.update();
        // Update positions
        obelix.update();
        legionary.update();

        // Update animations
        obelix.updateSprite();
        legionary.updateSprite();
        // Handle collisions
        Collision.handleAll(obelix, legionary, level);

        for(Block block : level.getBlocks()){
            block.display();
        }

        
    }
}