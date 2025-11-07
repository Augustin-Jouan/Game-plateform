package com.example;

public class Camera {
    private Location location;
    private Entity focus;
    private double range;
    private double screenWidth;
    public Camera(Location location,double range,double screenWidth){
        this.location = location;
        this.range = range;
        this.screenWidth = screenWidth;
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

    public double getOffsetX(double object_x){
        return object_x - location.getX() + screenWidth/2 ;
    }

    public double getOffsetY(double object_y){
        return object_y - location.getY();
    }

    public void update(){
        double distance = location.getX() - focus.getLocation().getX();
        System.out.println(distance);
        if (distance > range){
            location.setX(location.getX() - (distance - range));
        }
        else if (distance < -range){
            location.setX(location.getX() - (distance + range));
        }

    }

}
