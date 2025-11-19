package com.example.Block;

import com.example.Camera;
import com.example.Displayable;
import com.example.Entity.Entity;
import com.example.Location;
import javafx.scene.layout.Pane;

import javafx.scene.shape.Rectangle;

public abstract class Block {
    protected Location location;
    protected Displayable displayable;
    protected boolean collidable;
    protected Rectangle rectangle;

    public Block(Location location, Pane root, String imagePath, boolean collidable, Camera camera, Rectangle rectangle) {
        this.location = location;
        this.displayable = new Displayable(location, root, imagePath,camera);
        this.collidable = collidable;
        this.rectangle = rectangle;
    }

    public void display() {
        displayable.display();
    }

    public boolean isCollidable() {
        return collidable;
    }

    public Displayable getDisplayable() {
        return displayable;
    }

    public abstract void onCollision(Entity entity);

    public Rectangle getRectangle() {
        return rectangle;
    }
    public Location getLocation() {
        return location;
    }
}