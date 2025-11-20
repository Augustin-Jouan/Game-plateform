package com.example.Entity;

import com.example.*;
import com.example.Block.Block;
import com.example.Block.GroundBlock;
import com.example.Movement.VerticalMovement;
import com.example.interfaces.HorizontalMovement;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;
    private Location location;
    protected Displayable displayable;
    protected HorizontalMovement horizontalMovement;
    protected VerticalMovement verticalMovement;
    public boolean onGround = false;
    protected Rectangle rectangle;
    protected List<Component> components;

    // --- Constructeur ---
    public Entity(Location location, Displayable displayable, com.example.interfaces.HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle) {
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;
        this.rectangle = rectangle;
        components = new ArrayList<>();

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
        for (Component component : components) {
            component.updateLocation();
        }
    }

    public ImageView getSprite() {
        return displayable.getSprite();
    }

    public void onCollision(Block block) {
        if (block instanceof GroundBlock) {
            double entityBottom = this.location.getY() + this.rectangle.getHeight();
            double blockTop = block.getLocation().getY();

            if (verticalMovement.getSpeed() >= 0 && entityBottom >= blockTop) {
                setY(blockTop - this.rectangle.getHeight());
                verticalMovement.setSpeed(0);
                onGround = true;
            }
        }
    }

    public void setX(double x){
        location.setX(x);
        rectangle.setX(x);
    }

    public void setY(double y){
        location.setY(y);
        rectangle.setY(y);
    }

    public Rectangle getRectangle() {
        return rectangle;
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

    public double getX() {
        return location.getX();
    }

    public double getY() {
        return location.getY();
    }
}