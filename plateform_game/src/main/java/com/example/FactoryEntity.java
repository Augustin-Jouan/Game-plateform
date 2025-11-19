package com.example;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class FactoryEntity {
    private Pane pane;
    private Camera camera;
    public FactoryEntity(Pane pane,Camera camera){
        this.pane = pane;
        this.camera = camera;
    }

    public Legionary newDefaultLegionary(double x, double y, List<Block> blocks, List<Entity> entities, Obelix obelix) {
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane, "/asset/legionary01/wait/Legionary01_wait.png", camera);
        com.example.interfaces.HorizontalMovement horizontalMovement = new HorizontalCollidableMovement(entities,blocks);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());
        DefaultLegionary result = new DefaultLegionary(location, displayable, horizontalMovement, verticalMovement, rectangle,obelix);
        ((HorizontalCollidableMovement) horizontalMovement).setEntity(result);
        verticalMovement.addEntity(result);
        return result;
    }


    public Obelix newObelix(double x, double y, List<Block> blocks, List<Entity> entities, PaneLevelOne pane){
        Location location = new Location(x, y);

        Displayable displayable = new Displayable(location, pane,"/asset/obelix/wait/obelix_wait.png",camera);

        com.example.interfaces.HorizontalMovement horizontalMovement = new HorizontalCollidableMovement(entities,blocks);

        VerticalMovement verticalMovement = new VerticalMovement(location);

        com.example.interfaces.SpriteManagerObelix spriteManager = new SpriteManagerObelix();

        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());

        Killer killer = new Killer(pane);

        SpeedUpdater speedUpdater = new SpeedUpdater(horizontalMovement,verticalMovement);

        Obelix result = new Obelix(location, displayable, horizontalMovement, verticalMovement,spriteManager,rectangle,killer,speedUpdater);

        ((HorizontalCollidableMovement) horizontalMovement).setEntity(result);;

        verticalMovement.addEntity(result);

        return result;
    }

}