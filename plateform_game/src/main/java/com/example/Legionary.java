package com.example;

import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public abstract class Legionary extends Enemy {

    enum MovementState {WalkLeft,WalkRight,Steady};
    int inertia;
    private MovementState movementState;
    private com.example.interfaces.SpriteManagerLegionary spriteManager;
    private boolean facingLeft = false;
    private Component detectionZone;
    protected Obelix obelix;

    public Legionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, com.example.interfaces.SpriteManagerLegionary spriteManager, Rectangle rectangle, Obelix obelix) {
        super(location, displayable, horizontalMovement, verticalMovement,rectangle);
        this.spriteManager = spriteManager;
        this.movementState = MovementState.WalkRight;
        this.inertia = 2;
        this.detectionZone = new Component(location, rectangle.getWidth()+40, rectangle.getHeight(), -20,0);
        this.obelix = obelix;

    }

    public void patrol(){     
        if (getLocation().getX() <= 100){
            facingLeft = true;
            movementState = MovementState.WalkRight;
        }
        else if (getLocation().getX() >= 400){ 
            facingLeft = false;
            movementState = MovementState.WalkLeft;
        }

    }
    
    public boolean isFacingLeft() {
        return facingLeft;
    }

    public void setFacingLeft(boolean facingLeft) {
        this.facingLeft = facingLeft;
    }
    
    public void resetMovement(){
        inertia = 0;
        movementState = MovementState.Steady;

    }

    public MovementState getMovementState(){
        return movementState;
    }

    private void updateSpeed(){
    switch(movementState){
        case WalkLeft:
            horizontalMovement.changeSpeed(-inertia);
            break;
        case WalkRight:
            horizontalMovement.changeSpeed(inertia);
            break;
        case Steady:
            horizontalMovement.changeSpeed(0);
            break;
        }
    }

    public void updateSprite() {
        spriteManager.changeSprite(this);
    }

    public boolean detectObelix() {
        return detectionZone.collide(obelix.getRectangle());
    }

    public void update() {
        super.update();
        if (!detectObelix()) {
            patrol();
        }
        else{
            movementState = MovementState.Steady;
        }
        updateSpeed();
        updateSprite();

    }
}