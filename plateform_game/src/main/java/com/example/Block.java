package com.example;

import javafx.scene.layout.Pane;

public abstract class Block {
    protected Location location;
    protected Displayable displayable;
    protected boolean collidable;

    public Block(Location location, Pane root, String imagePath, boolean collidable,Camera camera) {
        this.location = location;
        this.displayable = new Displayable(location, root, imagePath,camera);
        this.collidable = collidable;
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
}