package com.example;

import javafx.application.Application;

public class Obelix extends Entity {

    enum MovementState {WalkLeft,WalkRight,RunRight,RunLeft,Steady,Jump};
    int inertia;
    private MovementState movementState;
    private com.example.interfaces.SpriteManagerObelix spriteManager;
 
    public Obelix(Location location, Displayable displayable, HorizontalMovement horizontalMovement,VerticalMovement verticalMovement,com.example.interfaces.SpriteManagerObelix spriteManager,Surface surface) {
        super(location,displayable,horizontalMovement, verticalMovement,surface);
        movementState = MovementState.Steady;
        inertia = 0;
        this.spriteManager = spriteManager;
    }

    public void jump(){
        movementState = MovementState.Jump;
        updateSpeed();
    }

    public void goLeft(){        
        if (inertia > 8){
            movementState = MovementState.RunLeft;
        }
        else{
            movementState = MovementState.WalkLeft;
            inertia += 1;
        }
        updateSpeed();
    }

    public void goRight(){
        if (inertia > 8){
            movementState = MovementState.RunRight;
        }
        else{
            movementState = MovementState.WalkRight;
            inertia += 1;
        }
        updateSpeed();
    }

    public void resetMovement(){
        inertia = 0;
        movementState = MovementState.Steady;
        updateSpeed();
    }

    public MovementState getMovementState(){
        return movementState;
    }

    private void updateSpeed(){
        switch(movementState){
            case WalkLeft:
                horizontalMovement.changeSpeed(-2);
                return;
            case RunLeft:
                horizontalMovement.changeSpeed(-5);
                return;
            case WalkRight:
                horizontalMovement.changeSpeed(2);
                return;
            case RunRight:
                horizontalMovement.changeSpeed(5);
                return;
            case Jump:
                if (onGround){
                    verticalMovement.accelerate(-10);
                    onGround = false;
                }
                return;
            case Steady:
                horizontalMovement.changeSpeed(0);
        }
    }

    public void updateSprite() {
        spriteManager.changeSprite(this);
    }


    public void update(App application) {
        super.update();

        // pour Obelix qui touche le sol après un saut
        if (onGround && movementState == MovementState.Jump) {
            movementState = MovementState.Steady;
            updateSprite();
        }
        System.out.println(location.getY());
        if (location.getY() > 2400){
            application.deathScreen();
        }
}

}
