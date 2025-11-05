package com.example;

import java.awt.event.KeyEvent;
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

    @Override
    public void start(Stage stage) throws IOException{

        this.root = new Pane();
        this.scene = new Scene(root, 1280, 720);

        mario = new Mario(100, 200, "/mario.png", 3.0);
        root.getChildren().add(mario.getSprite());

        create_turtle();

        stage.setScene(scene);
        stage.show();

        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update());
        Timeline gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();

        KeyDetecter keyDetecter = new KeyDetecter();
        try {
            keyDetecter.addInput(KeyEvent.VK_UP, this,this.getClass().getMethod("hello"),null);
        } catch (NoSuchMethodException | SecurityException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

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
        
        turtle = new Turtle(turtleLocation,turtleDisplayable, turtleHorizontalMovement);
    }

    public void hello(){
        System.out.println("Hello");
    }
}