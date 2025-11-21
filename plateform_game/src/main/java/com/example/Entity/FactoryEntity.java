package com.example.Entity;

import com.example.*;
import com.example.Block.Block;
import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import com.example.Movement.HorizontalCollidableMovement;
import com.example.Movement.VerticalMovement;
import com.example.Pane.PaneLevelOne;
import com.example.SpriteManager.SpriteManagerObelix;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class FactoryEntity {
    private final Pane pane;
    private final Camera camera;
    public FactoryEntity(Pane pane,Camera camera){
        this.pane = pane;
        this.camera = camera;
    }

    public Legionary newDefaultLegionary(double x, double y, List<Block> blocks, List<Entity> entities, Obelix obelix,List<Displayable> displayables) {
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane, "/asset/legionary01/wait/Legionary01_wait.png", camera,displayables);
        HorizontalCollidableMovement horizontalMovement = new HorizontalCollidableMovement(entities,blocks);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());
        DefaultLegionary result = new DefaultLegionary(location, displayable, horizontalMovement, verticalMovement, rectangle,obelix,x-200,x+200);
        horizontalMovement.setEntity(result);
        verticalMovement.addEntity(result);
        return result;
    }


    public Obelix newObelix(double x, double y, List<Block> blocks, List<Entity> entities, PaneLevelOne pane,List<Displayable> displayables){
        Location location = new Location(x, y);
        Displayable displayable = new Displayable(location, pane,"/asset/obelix/wait/obelix_wait.png",camera,displayables);
        HorizontalCollidableMovement horizontalMovement = new HorizontalCollidableMovement(entities,blocks);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        SpriteManagerObelix spriteManager = new SpriteManagerObelix();
        Rectangle rectangle= new Rectangle(x,y,displayable.getWidth(),displayable.getHeight());
        Obelix result = new Obelix(location, displayable, horizontalMovement, verticalMovement,spriteManager,rectangle);
        horizontalMovement.setEntity(result);
        verticalMovement.addEntity(result);

        return result;
    }

}