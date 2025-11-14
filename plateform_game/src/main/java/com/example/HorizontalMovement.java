package com.example;

public class HorizontalMovement implements com.example.interfaces.HorizontalMovement {

    private double speed;
    private Location location;
    private Entity entity;
    

    public HorizontalMovement(Location location) {
        this.location = location;
        this.entity = entity;
    }

    public void addEntity(Entity entity){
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
