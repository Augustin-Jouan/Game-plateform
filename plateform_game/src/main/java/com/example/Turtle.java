package com.example;

public class Turtle{
    private Location location;
    private Displayable displayable;
    private HorizontalMovement horizontalMovement;
    private VerticalMovement verticalMovement;


    public Turtle(Location location, Displayable displayable, HorizontalMovement horizontalMovement,VerticalMovement verticalMovement){
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;
        
    }    


    public void update(){
        horizontalMovement.update();
        displayable.display();
        verticalMovement.accelerate(App.GRAVITY);
        verticalMovement.update();
    }
}
