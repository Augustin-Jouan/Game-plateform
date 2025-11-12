package com.example;

public abstract class Enemy extends Entity {
    public Enemy(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement,Surface surface) {
        super(location, displayable, horizontalMovement, verticalMovement,surface);
    }

    // public abstract void attack();

    public void patrol(){}
}