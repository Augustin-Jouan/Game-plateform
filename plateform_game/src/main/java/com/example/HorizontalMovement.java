package com.example;

public class HorizontalMovement implements com.example.interfaces.HorizontalMovement {

    private double speed;
    private double moment;
    private Location location;
    

    public HorizontalMovement(Location location) {
        this.location = location;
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
        location.setX(speed + location.getX());
    }

    @Override
    public double getSpeed(){
        return speed;
    }

    @Override
    public void goLeft(){
        speed = speed - 1;
    }

    @Override
    public void goRight(){
        speed = speed + 1;

    }

    @Override
    public void resetSpeed() {
        speed = 0;
    }
    
}
