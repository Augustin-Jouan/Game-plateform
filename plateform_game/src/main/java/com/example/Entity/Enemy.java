package com.example.Entity;

import com.example.Graphics.Displayable;
import com.example.Location;
import com.example.Movement.VerticalMovement;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public abstract class Enemy extends Entity {
    public Enemy(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle) {
        super(location, displayable, horizontalMovement, verticalMovement,rectangle);
    }

    // public abstract void attack();

    public void patrol(){}
}