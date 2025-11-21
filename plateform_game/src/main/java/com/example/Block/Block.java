package com.example.Block;

import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import com.example.Entity.Entity;
import com.example.Location;
import javafx.scene.layout.Pane;

import javafx.scene.shape.Rectangle;

import java.util.List;

public abstract class Block {
    protected Location location;
    protected Displayable displayable;
    protected boolean collidable;
    protected Rectangle rectangle;

    public Block(Location location, Pane root, String imagePath, boolean collidable, Camera camera, Rectangle rectangle, List<Displayable> displayables) {
        this.location = location;
        this.displayable = new Displayable(location, root, imagePath,camera,displayables);
        this.collidable = collidable;
        this.rectangle = rectangle;
    }

    public boolean isCollidable() {
        return collidable;
    }

    public abstract void onCollision(Entity entity);

    public Rectangle getRectangle() {
        return rectangle;
    }
    public Location getLocation() {
        return location;
    }
}