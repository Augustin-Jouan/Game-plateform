package com.example;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;
    private Location location;
    private Displayable displayable;
    protected  HorizontalMovement horizontalMovement;
    protected VerticalMovement verticalMovement;
    protected boolean onGround = false;

    // --- Constructeur ---
    public Entity(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement) {
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;

    }

    // --- Getter pour la position ---
    public Location getLocation() {
        return location;
    }

    // --- Méthode abstraite à implémenter par les sous-classes ---
    public void update() {
        horizontalMovement.update();
        verticalMovement.accelerate(App.GRAVITY);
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
            double entityBottom = location.getY() + displayable.getSprite().getBoundsInParent().getHeight();
            double blockTop = block.getDisplayable().getSprite().getY();

            if (verticalMovement.getSpeed() > 0 && entityBottom > blockTop) {
                location.setY(blockTop - displayable.getSprite().getBoundsInParent().getHeight());
                verticalMovement.setSpeed(0);
                onGround = true;
            }
        }
    }

    public void onCollision(Entity other) {
        // Get horizontal bounds of both entities
        double thisLeft = location.getX();
        double thisRight = location.getX() + getSprite().getBoundsInParent().getWidth();
        double otherLeft = other.getLocation().getX();
        double otherRight = other.getLocation().getX() + other.getSprite().getBoundsInParent().getWidth();

        // Check if overlapping horizontally
        if (thisRight > otherLeft && thisLeft < otherRight) {
            double dx = location.getX() - other.getLocation().getX();

            // Compute minimum displacement to separate entities
            double overlap;
            if (dx > 0) {
                overlap = thisRight - otherLeft;
                location.setX(location.getX() + overlap); // push this entity to the right
            } else {
                overlap = otherRight - thisLeft;
                location.setX(location.getX() - overlap); // push this entity to the left
            }

            // Stop horizontal movement in the collision direction
            horizontalMovement.changeSpeed(0);
        }
    }

    public Displayable getDisplayable() {
        return displayable;
    }
}