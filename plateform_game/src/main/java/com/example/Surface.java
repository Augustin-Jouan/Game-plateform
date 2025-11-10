package com.example;

import java.awt.*;

public class Surface implements com.example.interfaces.Surface{
    private Location location;
    private double height;
    private double width;

    public Surface(Location location, double height, double width){
        this.location = location;
        this.height = height;
        this.width = width;
    }

    @Override
    public Point topLeftCorner() {
        return new Point((int) location.getX(), (int) location.getY());
    }

    @Override
    public Point topRightCorner() {
        return new Point((int) (location.getX() + width), (int) location.getY());
    }

    @Override
    public Point bottomLeftCorner() {
        return new Point((int) location.getX(), (int) (location.getY() + height));
    }

    @Override
    public Point bottomRightCorner() {
        return new Point((int) (location.getX() + width), (int) (location.getY() + height));
    }

    @Override
    public Double getHeight() {
        return height;
    }
}
