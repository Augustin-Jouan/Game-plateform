package com.example;

public class Turtle extends Entity {

    private double speed;

    public Turtle(double x, double y, String imagePath, double speed) {
        super(x, y, imagePath);
        this.speed = speed;
    }

    @Override
    public void update() {
        position = position.add(speed, 0);

        if (position.getX() <= 0 || position.getX() >= 1280 - sprite.getImage().getWidth()) {
            speed = -speed;
        }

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
