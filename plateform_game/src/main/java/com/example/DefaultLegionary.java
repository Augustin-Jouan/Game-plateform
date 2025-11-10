package com.example;

public class DefaultLegionary extends Legionary {

    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement,Surface surface) {
        super(location, displayable, horizontalMovement, verticalMovement,surface);
    }

    @Override
    public void attack() {
        System.out.println("DefaultLegionary attacks!");
    }

    @Override
    public void update() {
        patrol();  // moves back and forth
        super.update();  // apply physics + gravity + rendering
    }
}