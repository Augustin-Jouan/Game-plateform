package com.example;

public abstract class Legionary extends Enemy {

    public Legionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement) {
        super(location, displayable, horizontalMovement, verticalMovement);
    }

    public void patrol() {
        if (getLocation().getX() < 100) {
            accelerateX(1);
        } else if (getLocation().getX() > 400) {
            accelerateX(-1);
        }
    }
}