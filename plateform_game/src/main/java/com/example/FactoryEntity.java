package com.example;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class FactoryEntity {
    private Pane pane;
    private Camera camera;
    public FactoryEntity(Pane pane,Camera camera){
        this.pane = pane;
        this.camera = camera;
    }

    public Legionary newDefaultLegionary(double x, double y) {
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane, "/asset/legionary01/wait/Legionary01_wait.png", camera);
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());
        DefaultLegionary result = new DefaultLegionary(location, displayable, horizontalMovement, verticalMovement, rectangle);
        horizontalMovement.addEntity(result);
        verticalMovement.addEntity(result);
        return result;
    }


    public Obelix newObelix(double x, double y){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/obelix/wait/obelix_wait.png",camera);
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        com.example.interfaces.SpriteManagerObelix spriteManager = new SpriteManagerObelix();
        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());

        Obelix result = new Obelix(location, displayable, horizontalMovement, verticalMovement,spriteManager,rectangle);
        horizontalMovement.addEntity(result);
        verticalMovement.addEntity(result);

        return result;
    }

}