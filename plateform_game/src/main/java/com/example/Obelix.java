package com.example;

public class Obelix extends Entity {

    enum MovementState {WalkLeft,WalkRight,RunRight,RunLeft,Steady};
    int inertia;
    private MovementState movementState;
 
    public Obelix(Location location, Displayable displayable, HorizontalMovement horizontalMovement,VerticalMovement verticalMovement) {
        super(location,displayable,horizontalMovement, verticalMovement);
        movementState = MovementState.Steady;
        inertia = 0;
    }

    public void goLeft(){        
        if (inertia > 3){
            movementState = MovementState.RunLeft;
        }
        else{
            movementState = MovementState.WalkLeft;
            inertia += 1;
        }
        updateSpeed();
    }

    public void goRight(){
        if (inertia > 3){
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

    private void updateSpeed(){
        System.out.println(movementState);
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
            case Steady:
                horizontalMovement.changeSpeed(0);
        }
    }
}
