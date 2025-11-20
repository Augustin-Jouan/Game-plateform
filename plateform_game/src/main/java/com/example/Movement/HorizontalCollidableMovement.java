package com.example.Movement;

import com.example.Block.Block;
import com.example.Entity.Entity;
import javafx.scene.shape.Line;

import java.util.List;

public class HorizontalCollidableMovement implements com.example.interfaces.HorizontalMovement {
    HorizontalMovement basicMovement;
    Entity entity;
    List<Entity> entities;
    List<Block> blocks;

    public HorizontalCollidableMovement(List<Entity> entities, List<Block> blocks){
        this.entities = entities;
        this.blocks = blocks;
    }

    public void setEntity(Entity entity){
        this.basicMovement = new HorizontalMovement(entity);
        basicMovement.setEntity(entity);
        this.entity = entity;
    }
    public void changeSpeed(double speed){
        basicMovement.changeSpeed(speed);
    }
    public void accelerate(double acceleration){
        basicMovement.accelerate(acceleration);
    }
    public void update(){
        Line trajectory = new Line();
        boolean collide = false;
        trajectory.setStartX(entity.getLocation().getX());
        trajectory.setStartY(entity.getLocation().getY());
        if (basicMovement.getSpeed() > 0){
            trajectory.setEndX(entity.getLocation().getX() + entity.getRectangle().getWidth() + basicMovement.getSpeed());
        }
        else{
            trajectory.setEndX(entity.getLocation().getX() + basicMovement.getSpeed());
        }

        trajectory.setEndY(entity.getLocation().getY());
        for (Entity e:entities){
            if (trajectory.intersects(e.getRectangle().getBoundsInParent()) && !(e.equals(entity))){
                collide = true;
                if (e.getLocation().getX() >= entity.getLocation().getX()){
                    entity.getLocation().setX(e.getLocation().getX() - entity.getRectangle().getWidth());
                }
                else{
                    entity.getLocation().setX(e.getLocation().getX() + e.getRectangle().getWidth());
                }
            }
        }
        for (Block block:blocks){
            if (trajectory.intersects(block.getRectangle().getBoundsInParent())){
                collide = true;
            }
        }
        if (!collide){
            basicMovement.update();
        }
    }

    @Override
    public double getSpeed() {
        return basicMovement.getSpeed();
    }

}
