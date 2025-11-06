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
    private Mario mario;
    private Turtle turtle;
    public static final double GRAVITY = 0.5;
    private FactoryEntity factory;
    private KeyFactory keyFactory;
    private KeyHandler keyHandler;
    private keyReleaseHandler keyReleaseHandler;

    @Override
    public void start(Stage stage) throws IOException{

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);
        factory = new FactoryEntity(root);

        Level level = new Level(root);

        mario = factory.newMario(500, 100);

        turtle = factory.newTurtle(150, 150);
        turtle.accelerateX(3);

        stage.setScene(scene);
        stage.show();

        keyFactory = new KeyFactory(this);
        
        keyHandler = keyFactory.createBasic();
        keyReleaseHandler = keyFactory.createRelease(mario);

        scene.setOnKeyPressed(event ->{
            keyHandler.keyPressed(event);
        });

        scene.setOnKeyReleased(event -> {
            keyReleaseHandler.keyRelease(event);
        });

        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update(level));
        Timeline gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();

    }

    public static void main(String[] args) {
        launch();   
    }

    public void update(Level level){
        mario.update();
        turtle.update();

        // --- check collision with ground blocks ---
        for (Block block : level.getBlocks()) {
            if (block.isCollidable() && CollisionUtil.checkCollision(mario.getSprite(), block.getDisplayable().getSprite())) {
                block.onCollision(mario);
                //System.out.println("Mario on ground!");
            }

            if (block.isCollidable() && CollisionUtil.checkCollision(turtle.getSprite(), block.getDisplayable().getSprite())) {
                block.onCollision(turtle);
            }
        }

        // --- collision between entities ---
        if (CollisionUtil.checkCollision(mario.getSprite(), turtle.getSprite())) {
            //System.out.println("Collision between Mario and Turtle!");
        }
    }

    public void goLeft(){
        mario.goLeft();
    }

    public void goRight(){
        mario.goRight();
    }
}