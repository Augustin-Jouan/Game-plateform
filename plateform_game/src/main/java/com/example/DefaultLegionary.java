package com.example;

import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public class DefaultLegionary extends Legionary {
    private Component head;
    private Component leftside;
    private Component rightside;
    private Obelix obelix;

    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle, Obelix obelix) {
        super(location, displayable, horizontalMovement, verticalMovement,new SpriteManagerLegionary(), rectangle);
        this.head = new Component(location, rectangle.getWidth() * 0.8, rectangle.getHeight()/10, rectangle.getWidth() * 0.1, 0);
        this.leftside = new Component(location,rectangle.getWidth() * 0.1, rectangle.getHeight()*0.9,0, rectangle.getHeight()*0.1);
        this.rightside = new Component(location,rectangle.getWidth() * 0.1, rectangle.getHeight()*0.9,rectangle.getWidth()*0.9, rectangle.getHeight()*0.1);
        this.obelix = obelix;
    }

    public boolean hitHead(Component component) {
        return head.collide(component);
    }

    @Override
    public void update() {
        super.update();
        head.updateLocation();
        Rectangle attackZone = new Rectangle();
        attackZone.setWidth(3);
        attackZone.setHeight(rectangle.getHeight());
        attackZone.setY(location.getY());
        if (horizontalMovement.getSpeed() > 0){
            attackZone.setX(location.getX() + rectangle.getWidth());
        }
        else{
            attackZone.setX(location.getX() - 3);
        }
        if (attackZone.intersects(obelix.getRectangle().getBoundsInParent())){
            System.out.println("Attention Obélix !");
        }
    }

}