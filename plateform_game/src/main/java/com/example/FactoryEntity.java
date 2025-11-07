package com.example;

import javafx.scene.layout.Pane;

public class FactoryEntity {
    private Pane pane;
    public FactoryEntity(Pane pane){
        this.pane = pane;
    }

    public DefaultLegionary newDefaultLegionary(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/legionary01/wait/legionary01_wait.png");
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        return new DefaultLegionary(location, displayable, horizontalMovement, verticalMovement);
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