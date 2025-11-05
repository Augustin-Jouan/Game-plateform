package com.example;

public class Mario extends Entity {

    private double speed;

    public Mario(double x, double y, String imagePath, double speed) {
        super(x, y, imagePath);
        this.speed = speed;
    }

    

    @Override
    public void update() {
        // This will be filled in later (for movement, animation, etc.)
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
