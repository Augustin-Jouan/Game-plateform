package com.example;

public class Mario extends Entity {

    private double speed;

    public Mario(double x, double y, String imagePath, double speed) {
        super(x, y, imagePath);
        this.speed = speed;
    }

    

    @Override
    public void update() {
        sprite.setTranslateX(position.getX());
        sprite.setTranslateY(position.getY());
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
