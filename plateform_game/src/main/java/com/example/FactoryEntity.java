package com.example;

import javafx.scene.layout.Pane;

public class FactoryEntity {
    private Pane pane;
    public FactoryEntity(Pane pane){
        this.pane = pane;
    }

    public Turtle newTurtle(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/turtle.png");
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        return new Turtle(location, displayable, horizontalMovement, verticalMovement);
    }

    public Obelix newObelix(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/obelix/wait/obelix_wait.png");
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        com.example.interfaces.SpriteManagerObelix spriteManager = new SpriteManagerObelix();
        return new Obelix(location, displayable, horizontalMovement, verticalMovement,spriteManager);
    }

}
