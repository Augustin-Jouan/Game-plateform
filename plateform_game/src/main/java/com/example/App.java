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
    private static Turtle turtle;
    public static final double GRAVITY = 0.5;
    private Turtle turtle;
    private FactoryEntity factory;

    @Override
    public void start(Stage stage) throws IOException{

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);
        factory = new FactoryEntity(root);

        mario = factory.newMario(500, 100);
        mario.accelerateX(-4);

        turtle = factory.newTurtle(150, 150);
        turtle.accelerateX(3);

        stage.setScene(scene);
        stage.show();

        // loop
        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update());
        Timeline gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();

    }
    public static void main(String[] args) {
        launch();   
    }

    public void update(){
        mario.update();
        turtle.update();

        //if (CollisionUtil.checkCollision(mario.getSprite(), turtle.getSprite())) {
        //    System.out.println("Collision!");
        //}
    }
}