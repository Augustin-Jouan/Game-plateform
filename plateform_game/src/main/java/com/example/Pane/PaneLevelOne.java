package com.example.Pane;

import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import com.example.Entity.*;
import com.example.Input.KeyFactory;
import com.example.Input.KeyHandler;
import com.example.Input.keyReleaseHandler;
import com.example.Level;
import com.example.Location;
import com.example.Movement.Collision;
import com.example.items.HealPotion;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PaneLevelOne extends Pane {

    //Global attributes
    private Camera camera;
    private Obelix obelix;
    private Label obelixHpLabel;
    private Label scoreLabel;
    private Level level;
    private PaneManager manager;
    private List<Enemy> enemies;
    private List<Entity> entities;
    private Timeline gameLoop;
    private Stage stage;
    private Scene scene;
    private ImageView backgroundView;
    private List<HealPotion> healPotions;
    private Idefix idefix;
    private List<Displayable> displayables;
    private List<HealPotion> toRemove;
    private int score;


    //Constructors
    public PaneLevelOne(PaneManager manager) {
        this.manager = manager;
    }

    //Methods
    public void startLevelOne(Stage stage, Scene scene) throws IOException {
        displayables = new ArrayList<>();
        this.getChildren().clear();

        this.stage = stage;
        this.scene = scene;

        // ajout de background
        addBackground();
        //Setting camera
        camera = new Camera(new Location(0, 500), 100, 1280, 720);

        //Level
        level = new Level(this, camera,displayables);

        Location checkpoint = new Location(0, 100);
        //Setting entities

        FactoryEntity factory = new FactoryEntity(this, camera);

        enemies = new ArrayList<>();
        entities = new ArrayList<>();

        obelix = factory.newObelix(0, 1820,level.getBlocks(),entities,this,displayables);
        entities.add(obelix);
        obelix.setCheckpoint(checkpoint);
        double legionaryPositionX;
        for (double i = 0.0; i < 5; i++){
            legionaryPositionX = i * 600 + 300;
            enemies.add(factory.newDefaultLegionary(legionaryPositionX, 1820,level.getBlocks(),entities,obelix,displayables));
            entities.add(enemies.get(enemies.size()-1));
        }

        idefix = new Idefix(new Location(4100,2000 - 31 * 1.25),this,camera,displayables);
        //Focus camera on Obelix
        camera.setFocus(obelix);

        //Setting Obelix HP label
        setObelixHPLabel();

        setScoreLabel();

        //Key handlers
        KeyFactory keyFactory = new KeyFactory();
        KeyHandler keyHandler = keyFactory.createBasic(obelix, scene, this);
        keyReleaseHandler keyReleaseHandler = keyFactory.createRelease(obelix, scene);

        //Game loop
        Duration frameDuration = Duration.millis(16);
        KeyFrame keyFrame = new KeyFrame(frameDuration, event -> update(level));
        gameLoop = new Timeline(keyFrame);
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();

        healPotions = new ArrayList<>();
        healPotions.add(new HealPotion(new Location(2000,1820),this,camera,displayables));
    }

    private void setObelixHPLabel() {
        obelixHpLabel = new Label("HP: " + obelix.getHp());
        obelixHpLabel.setFont(new Font("Arial", 30));
        obelixHpLabel.setTextFill(Color.BLACK);
        obelixHpLabel.setTranslateY(40);
        obelixHpLabel.setTranslateX(1150);
        this.getChildren().add(obelixHpLabel);
    }

    private void setScoreLabel() {
        score = 0;
        scoreLabel = new Label("SCORE: 0");
        scoreLabel.setFont(new Font("Arial", 30));
        scoreLabel.setTextFill(Color.BLACK);
        scoreLabel.setTranslateY(40);
        scoreLabel.setTranslateX(100);
        this.getChildren().add(scoreLabel);
    }

    private void addBackground() {
        Image backgroundImage = new Image(getClass().getResourceAsStream("/backgroung1.png"));
        this.backgroundView = new ImageView(backgroundImage);
        this.backgroundView.setFitHeight(720); // Force la hauteur à 720px
        this.getChildren().add(backgroundView);
    }

    public void update(Level level) {
        
        // avoir un background qui défile moins vite que obélix pour donner de la profondeur
        double screenWidth = 1280.0;
        double screenHeight = 720.0;
        double parallaxFactor = 0.3; // ne pas toucher svp
        // position X et Y de la caméra "ralentie"
        double parallaxCameraX = camera.getX() * parallaxFactor;
        double parallaxCameraY = camera.getY() * parallaxFactor; 
        double backgroundScreenX = -parallaxCameraX;
        double backgroundScreenY = -parallaxCameraY +450;
        if (this.backgroundView != null) {
            this.backgroundView.setX(backgroundScreenX);
            this.backgroundView.setY(backgroundScreenY);
        }

        //Obelix
        obelix.onGround = false;
        obelix.update(this); //Update position

        //Camera
        camera.update();
        // obelix.updateSprite(); //Update sprite
        obelixHpLabel.setText("HP: " + obelix.getHp()); //Update Hp
        scoreLabel.setText("SCORE: " + score);

        // supp des légions morts après la fin de l'anim
        enemies.removeIf(enemy -> {
            if (enemy instanceof Legionary && ((Legionary) enemy).getDeathTimer() > 10) {
                enemy.destroy();
                return true;
            }
            return false;
        });

        //Legionary
        for (Enemy enemy:  enemies) {
            enemy.onGround = false;
            enemy.update();
        }

        //Ability to kill
        obelix.killNear(enemies, this);

        //Collisions
        Collision.handleAll(obelix, enemies, level);

        // MAJ état atterrissage obelix
        obelix.checkLandingStateChange();


        toRemove = new ArrayList<>();
        for(HealPotion healPotion:healPotions){
            healPotion.evaluate(obelix,this);
        }
        healPotions.removeAll(toRemove);
        obelix.updateSprite();

        if (obelix.getRectangle().intersects(idefix.getRectangle().getBoundsInParent())){
            handleObelixVictory();
        }

        for (Displayable displayable:displayables) {
            displayable.display();
        }
    }

    public void handleObelixDeath() {
        if (gameLoop != null) gameLoop.stop();
        try {
            manager.showDeathScreen(stage, scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Obelix death");
    }

    public void handleObelixVictory() {
        if (gameLoop != null) gameLoop.stop();
        try {
            manager.showVictoryScreen(stage, scene,score);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Obelix wins!");
    }

public void kill(List<Enemy> enemies2) {
        for (Enemy enemy: enemies2) {
            score += 10;
            enemy.destroy();
            this.enemies.remove(enemy);
        }
    }

    public void removeItem(HealPotion potion){
        toRemove.add(potion);
    }
    
}