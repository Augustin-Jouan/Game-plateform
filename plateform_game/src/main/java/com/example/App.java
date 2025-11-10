package com.example;

import java.awt.*;
import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.text.Text;
import javafx.scene.text.Font;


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
        
        keyHandler = keyFactory.createBasic(obelix,scene,this);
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
        obelix.update(this);
        legionary.update();

        // Update animations
        obelix.updateSprite();

        // Handle collisions
        Collision.handleAll(obelix, legionary, level);

        for(Block block : level.getBlocks()){
            block.display();
        }

        
    }

    public void deathScreen(){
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
        mainText.setX(1280/2 - mainText.getBoundsInLocal().getWidth()/2);
        secondaryText.setX(1280/2 - secondaryText.getBoundsInLocal().getWidth()/2);
        mainText.setY(720/2);
        secondaryText.setY(720/2 + mainText.getBoundsInLocal().getHeight());
        root.getChildren().add(mainText);
        root.getChildren().add(secondaryText);
    }
}