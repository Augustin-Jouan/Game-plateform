package com.example;

import javafx.scene.shape.Rectangle;

public class DefaultLegionary extends Legionary {

    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle) {
        super(location, displayable, horizontalMovement, verticalMovement,new SpriteManagerLegionary(), rectangle);
    }
}