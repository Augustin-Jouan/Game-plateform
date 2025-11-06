package com.example;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Displayable implements com.example.interfaces.Displayable{

    private Image spriteSheet;
    private ImageView sprite;
    private Location location;
    private Pane root;

    public Displayable(Location location,Pane root,String path) {
        System.out.println("Trying to load resource: " + path + " -> " + (getClass().getResourceAsStream(path) != null));
        spriteSheet = new Image(getClass().getResourceAsStream(path));
        sprite = new ImageView(spriteSheet);
        this.location = location;
        this.root = root;
        root.getChildren().add(sprite);
    }
    @Override
    public void display() {
        sprite.setX(location.getX());
        sprite.setY(location.getY());
    }

    public ImageView getSprite() {
    return sprite;
    }
   
}
