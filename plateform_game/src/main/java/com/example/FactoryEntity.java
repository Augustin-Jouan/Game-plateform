package com.example;

import javafx.scene.layout.Pane;

public class FactoryEntity {
    private Pane pane;
    private Camera camera;
    public FactoryEntity(Pane pane,Camera camera){
        this.pane = pane;
        this.camera = camera;
    }

    public DefaultLegionary newDefaultLegionary(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/legionary01/wait/legionary01_wait.png",camera);
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        Surface surface = new Surface(location,displayable.getHeight(),displayable.getWidth());
        SpriteManagerDefaultLegionary spriteManager = new SpriteManagerDefaultLegionary();
        return new DefaultLegionary(location, displayable, horizontalMovement, verticalMovement,surface, spriteManager);
    }

    public Obelix newObelix(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/obelix/wait/obelix_wait.png",camera);
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        com.example.interfaces.SpriteManagerObelix spriteManager = new SpriteManagerObelix();
        Surface surface = new Surface(location,displayable.getHeight(),displayable.getWidth());
        return new Obelix(location, displayable, horizontalMovement, verticalMovement,spriteManager,surface);
    }

}