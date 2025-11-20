package com.example.Entity;

import com.example.*;
import com.example.Movement.VerticalMovement;
import com.example.SpriteManager.SpriteManagerLegionary;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public class DefaultLegionary extends Legionary {
    private Component head;

    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Rectangle rectangle, Obelix obelix,double leftLimit,double rightLimit) {
        super(location, displayable, horizontalMovement, verticalMovement,new SpriteManagerLegionary(), rectangle,obelix,leftLimit,rightLimit);
        this.head = new Component(location, rectangle.getWidth() * 0.9, rectangle.getHeight()/10, rectangle.getWidth() * 0.05, 0);
        components.add(head);
    }

    public boolean hitHead(Component component) {
            if (head.collide(component)) {
                this.movementState = MovementState.Death;
                if (deathTimer <= 3 ) {
                    updateSprite(); // pour lancer l'animation de mort
                }
                return true; // collision confirmée
            }
            return false; // pas de collision
        }

    @Override
    public void update() {
        super.update();
        Rectangle attackZone = new Rectangle();
        attackZone.setWidth(3);
        attackZone.setHeight(rectangle.getHeight() * 0.9);
        attackZone.setY(getY() - rectangle.getHeight() * 0.1);
        if (horizontalMovement.getSpeed() > 0){
            attackZone.setX(getX() + rectangle.getWidth());
        }
        else{
            attackZone.setX(getX() - 3);
        }
        if (attackZone.intersects(obelix.getRectangle().getBoundsInParent())){
            System.out.println("Attention Obélix !");
            obelix.takeDamage(1);
        }
    }

}