package com.example.Graphics;

import com.example.Location;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.List;

public class Displayable{

    private final ImageView sprite;
    private final Location location;
    private final Pane root;
    private final Camera camera;

    public Displayable(Location location, Pane root, String path, Camera camera, List<Displayable> displayables) {
        Image spriteSheet = new Image(getClass().getResourceAsStream(path));
        sprite = new ImageView(spriteSheet);

        this.location = location;
        this.root = root;
        root.getChildren().add(sprite);
        this.camera = camera;
        displayables.add(this);
    }
    public void display() {
        sprite.setX(camera.getScreenX(location.getX()));
        sprite.setY(camera.getScreenY(location.getY()));
    }

    public void newSize(double width, double height) {
        sprite.setFitWidth(width);
        sprite.setFitHeight(height);
    }

    public double getHeight() {
        return sprite.getImage().getHeight();
    }

    public double getWidth() {
        return sprite.getImage().getWidth();
    }

    public ImageView getSprite() {
    return sprite;
    }

    public void destroy(){
        root.getChildren().remove(sprite);
    }
   
}
