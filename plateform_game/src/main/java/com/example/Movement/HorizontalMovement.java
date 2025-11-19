package com.example.Movement;

import com.example.Entity.Entity;
import com.example.Location;

public class HorizontalMovement implements com.example.interfaces.HorizontalMovement {

    protected double speed;
    protected Location location;
    private Entity entity;
    

    public HorizontalMovement(Entity entity) {
        this.entity = entity;
        this.location = entity.getLocation();
    }

    public void setEntity(Entity entity){
        this.entity = entity;
    }
    @Override
    public void changeSpeed(double speed) {
        this.speed = speed;
    }

    @Override
    public void accelerate(double acceleration) {
        this.speed += acceleration;
    }

    @Override
    public void update() {
        entity.changeX(speed + location.getX());

    }

    @Override
    public double getSpeed(){
        return speed;
    }
    
}
