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

    //for animation:

    private int frameIndex = 0;
    private long lastFrameTime = 0;

    public void updateSprite(long now) {
        
        if (now - lastFrameTime < 100_000_000) {
            return; // Limit to 10 frames per second
        }
        lastFrameTime = now;

        String basePath = "/asset/obelix/";
        String[] frames;

        switch (movementState) {
            case WalkLeft:
            case WalkRight:
                frames = new String[] {
                    basePath + "walk/obelix_walk1.png",
                    basePath + "walk/obelix_walk2.png",
                    basePath + "walk/obelix_walk3.png",
                    basePath + "walk/obelix_walk4.png",
                    basePath + "walk/obelix_walk5.png",
                    basePath + "walk/obelix_walk6.png"
                };
                break;
            case RunLeft:
            case RunRight:
                frames = new String[] {
                    basePath + "run/obelix_run1.png",
                    basePath + "run/obelix_run2.png",
                    basePath + "run/obelix_run3.png",
                    basePath + "run/obelix_run4.png"
                };
                break;
            default:
                frames = new String[] { basePath + "wait/obelix_wait.png" };
        }

        // m-a-j des images
        frameIndex = (frameIndex + 1) % frames.length;
        getDisplayable().getSprite().setImage(new javafx.scene.image.Image(
            getClass().getResourceAsStream(frames[frameIndex])
        ));

        // pour aller a gauche
        if (movementState == MovementState.WalkLeft || movementState == MovementState.RunLeft)
            getDisplayable().getSprite().setScaleX(-1);
        else
            getDisplayable().getSprite().setScaleX(1);
    }

}
