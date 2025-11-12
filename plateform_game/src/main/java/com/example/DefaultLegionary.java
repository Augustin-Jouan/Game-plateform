package com.example;

public class DefaultLegionary extends Legionary {

    public DefaultLegionary(Location location,Displayable displayable,HorizontalMovement horizontalMovement,VerticalMovement verticalMovement,Surface surface) {
        super(location, displayable, horizontalMovement, verticalMovement,new SpriteManagerLegionary(), surface);
    }
}