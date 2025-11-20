package com.example;

import javafx.scene.shape.Rectangle;

public class Component {
    private Location location;
    private double offsetX;
    private double offsetY;
    private Rectangle rectangle;

    public Component(Location location, double width, double height, double offsetX, double offsetY) {
        this.location = location;
        this.rectangle = new Rectangle(location.getX(), location.getY(), width, height);
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }
    public void updateLocation() {
        rectangle.setX(location.getX() + offsetX);
        rectangle.setY(location.getY() + offsetY);
    }

    public boolean collide(Component component) {
        return rectangle.getBoundsInParent().intersects(component.rectangle.getBoundsInParent());
    }

    public boolean collide(Rectangle rectangle) {
        return this.rectangle.getBoundsInParent().intersects(rectangle.getBoundsInParent());
    }
}
