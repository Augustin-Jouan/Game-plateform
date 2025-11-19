package com.example.Entity;

import com.example.*;
import com.example.Movement.VerticalMovement;
import com.example.SpriteManager.SpriteManagerLegionary;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public class DefaultLegionary extends Legionary {
    private Component head;

    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle) {
        super(location, displayable, horizontalMovement, verticalMovement,new SpriteManagerLegionary(), rectangle);
        this.head = new Component(location, rectangle.getWidth() * 0.8, rectangle.getHeight()/10, rectangle.getWidth() * 0.1, 0);
    }

    public boolean hitHead(Component component) {
        return head.collide(component);
    }

    @Override
    public void update() {
        super.update();
        head.updateLocation();
    }

}