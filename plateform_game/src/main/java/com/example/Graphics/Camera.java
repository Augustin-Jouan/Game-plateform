package com.example.Graphics;

import com.example.Entity.Entity;
import com.example.Location;

public class Camera {
    private final double screenHeight;
    private Location location;
    private Entity focus;
    private double range;
    private double screenWidth;
    public Camera(Location location,double range,double screenWidth,double screenHeight) {
        this.location = location;
        this.range = range;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }
    public void setFocus(Entity focus){
        this.focus = focus;
    }

    public double getX(){
        return location.getX();
    }

    public double getY(){
        return location.getY();
    }

    public double getScreenX(double object_x){
        return object_x - location.getX() + screenWidth/2 ;
    }

    public double getScreenY(double object_y){
        return object_y - location.getY() + screenHeight/2;
    }

    public void update(){
        double distance = location.getX() - focus.getLocation().getX();
        if (distance > range){
            location.setX(location.getX() - (distance - range));
        }
        else if (distance < -range){
            location.setX(location.getX() - (distance + range));
        }
        // location.setY(focus.getLocation().getY());

    }

}
