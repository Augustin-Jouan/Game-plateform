package com.example.Entity;

import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import com.example.Location;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class Idefix {
    Location location;
    Displayable displayable;
    Rectangle rectangle;
    public Idefix(Location location, Pane pane, Camera camera, List<Displayable> displayables) {
        this.location = location;
        this.displayable = new Displayable(location,pane,"/asset/idefix/idefix.png",camera,displayables);
        this.displayable.newSize(20 * 1.25,31 * 1.25);
        this.rectangle = new Rectangle(location.getX(),location.getY(),displayable.getWidth(),displayable.getHeight());
    }

    public Rectangle getRectangle(){
        return rectangle;
    }
}
