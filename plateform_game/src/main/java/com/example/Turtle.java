package com.example;

public class Turtle {
    private Location location;
    private Displayable displayable;
    private HorizontalMovement horizontalMovement;

    public Turtle(Location location, Displayable displayable, HorizontalMovement horizontalMovement){
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        
    }

    public void update(){
        horizontalMovement.update();
        displayable.display();
    }
}
