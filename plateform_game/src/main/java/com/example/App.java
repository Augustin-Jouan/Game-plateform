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

    @Override
    public void start(Stage stage) throws IOException{

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);

        mario = new Mario(100, 200, "/mario.png", 3.0);
        root.getChildren().add(mario.getSprite());

        create_turtle();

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
    }

    private void create_turtle(){
        
        Location turtleLocation = new Location(100,100);
        Displayable turtleDisplayable = new Displayable(turtleLocation, root,"turtle.png");
        HorizontalMovement turtleHorizontalMovement = new HorizontalMovement(turtleLocation);
        turtleHorizontalMovement.accelerate(2);
        VerticalMovement turtleVerticalMovement = new VerticalMovement(turtleLocation);
        
        turtle = new Turtle(turtleLocation,turtleDisplayable, turtleHorizontalMovement, turtleVerticalMovement);
    }
}