package com.example;

import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;
    private Location location;
    private Displayable displayable;
    private HorizontalMovement horizontalMovement;

    // --- Constructeur ---
    public Entity(Location location, Displayable displayable, HorizontalMovement horizontalMovement) {
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        
    }

    // --- Getter pour la position ---
    public Location getLocation() {
        return location;
    }

    // --- Méthode abstraite à implémenter par les sous-classes ---
    public void update(){
        horizontalMovement.update();
        displayable.display();
    }

    public void accelerateX(double acceleration){
        horizontalMovement.accelerate(acceleration);
    }

    public ImageView getSprite() {
        return displayable.getSprite();
    }
}
