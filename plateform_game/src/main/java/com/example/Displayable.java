package com.example;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Displayable implements com.example.interfaces.Displayable{

    private Image spriteSheet;
    private ImageView sprite;
    private Location location;
    private Pane root;
    private Camera camera;

    public Displayable(Location location,Pane root,String path,Camera camera) {
        spriteSheet = new Image(getClass().getResourceAsStream(path));
        sprite = new ImageView(spriteSheet);
        this.location = location;
        this.root = root;
        root.getChildren().add(sprite);
        this.camera = camera;
    }
    @Override
    public void display() {
        sprite.setX(camera.getOffsetX(location.getX()));
        sprite.setY(camera.getOffsetY(location.getY()));
    }

    public ImageView getSprite() {
    return sprite;
    }
   
}
