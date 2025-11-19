package com.example.Movement;

import com.example.Entity.Entity;
import com.example.Location;

public class VerticalMovement implements com.example.interfaces.VerticalMovement {

    private double speed;
    private Location location;
    private Entity entity;

    public VerticalMovement(Location location) {
        this.location = location;
    }

    public void addEntity(Entity entity) {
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
    public void update() {entity.changeY(speed + location.getY());
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}