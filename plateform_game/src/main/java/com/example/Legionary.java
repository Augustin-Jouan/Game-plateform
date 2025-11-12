package com.example;

public abstract class Legionary extends Enemy {

    public Legionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement,Surface surface) {
        super(location, displayable, horizontalMovement, verticalMovement,surface);
    }

    public void patrol() {
        if (getLocation().getX() < 100) {
            moveRight();
        } else if (getLocation().getX() > 400) {
            moveLeft();
        }
    }

    public abstract void moveLeft();
    public abstract void moveRight();
}