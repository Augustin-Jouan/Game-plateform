package com.example;

import java.awt.*;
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
    private List<Enemy> enemies;
    private Label obelixHpLabel;

    @Override
    public void start(Stage stage) throws IOException{
        enemies = new ArrayList<>();

        Location location_camera = new Location(0,0);
        camera = new Camera(location_camera,100,1280,720);

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);
        factory = new FactoryEntity(root,camera);

        level = new Level(root,camera);

        obelix = factory.newObelix(500, 100);

        obelixHpLabel = new Label("HP: " + obelix.getHp());
        obelixHpLabel.setFont(new Font("Arial", 30));
        obelixHpLabel.setTextFill(Color.BLACK);
        obelixHpLabel.setTranslateY(40);
        obelixHpLabel.setTranslateX(1150);
        root.getChildren().add(obelixHpLabel);

        enemies.add(factory.newDefaultLegionary(150, 150));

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

        obelix.onGround = false;
        for (Enemy enemy : enemies) {
            enemy.onGround = false;
        }

        // Update positions
        obelix.update();
        for (Enemy enemy : enemies) {
            enemy.update();
        }

        obelix.killNear(enemies,this);

        // Handle collisions
        Collision.handleAll(obelix, enemies, level);

        // Update animations
        obelix.updateSprite();
        obelixHpLabel.setText("HP: " + obelix.getHp());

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

    public void kill(List<Enemy> enemies2){
        for (Enemy enemy : enemies2){
            enemy.destroy();
            this.enemies.remove(enemy);
        }
    }
}