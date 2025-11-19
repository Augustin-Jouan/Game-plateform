package com.example;

import com.example.interfaces.HorizontalMovement;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import java.util.List;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;
    protected Location location;
    private Displayable displayable;
    protected HorizontalMovement horizontalMovement;
    protected VerticalMovement verticalMovement;
    protected boolean onGround = false;
    protected Rectangle rectangle;

    // --- Constructeur ---
    public Entity(Location location, Displayable displayable, com.example.interfaces.HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle) {
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;
        this.rectangle = rectangle;

    }

    // --- Getter pour la position ---
    public Location getLocation() {
        return location;
    }

    // --- Méthode abstraite à implémenter par les sous-classes ---
    public void update() {
        horizontalMovement.update();
        if (onGround){
            verticalMovement.accelerate(0);
        } else {
            verticalMovement.accelerate(App.GRAVITY);
        }
        verticalMovement.update();
        displayable.display();
    }

    public void accelerateX(double acceleration) {
        horizontalMovement.accelerate(acceleration);
    }

    public ImageView getSprite() {
        return displayable.getSprite();
    }

    public double getSpeed() {
        return horizontalMovement.getSpeed();
    }

    public void resetSpeed() {
        horizontalMovement.changeSpeed(0);
    }

    public void onCollision(Block block) {
        if (block instanceof GroundBlock) {
            double entityBottom = this.location.getY() + this.rectangle.getHeight();
            double blockTop = block.getLocation().getY();

            if (verticalMovement.getSpeed() >= 0 && entityBottom >= blockTop) {
                changeY(blockTop - this.rectangle.getHeight());
                verticalMovement.setSpeed(0);
                onGround = true;
            }
        }
    }

    public void changeX(double x){
        location.setX(x);
        rectangle.setX(x);
    }

    public void changeY(double y){
        location.setY(y);
        rectangle.setY(y);
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void onCollision(Entity other) {
        // Get horizontal bounds of both entities
        double thisLeft = rectangle.getX();
        double thisRight = rectangle.getX() + rectangle.getWidth();
        double otherLeft = other.getRectangle().getX();
        double otherRight = other.getRectangle().getX() + other.getRectangle().getWidth();

        // Check if overlapping horizontally
        if (thisRight > otherLeft && thisLeft < otherRight) {
            double dx = location.getX() - other.getLocation().getX();

            // Compute minimum displacement to separate entities
            double overlap;
            if (dx > 0) {
                overlap = otherRight - thisLeft;
                changeX(location.getX() + overlap); // push this entity to the right
            } else {
                overlap = thisRight - otherLeft;
                changeX(location.getX() - overlap); // push this entity to the left
            }

            // Stop horizontal movement in the collision direction
            horizontalMovement.changeSpeed(0);
        }
    }

    public Displayable getDisplayable() {
        return displayable;
    }

    public void destroy(){
        displayable.destroy();
    }

    public boolean isOnGround() {
        return onGround;
    }

    public void setOnGround(boolean onGround) {
        this.onGround = onGround;
    }
}