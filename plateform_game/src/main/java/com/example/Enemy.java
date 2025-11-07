package com.example;

public abstract class Enemy extends Entity {
    public Enemy(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement) {
        super(location, displayable, horizontalMovement, verticalMovement);
    }

    public abstract void attack();

    public void patrol(){}
}