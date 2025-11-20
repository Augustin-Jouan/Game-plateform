package com.example.Entity;

import com.example.Component;
import com.example.Displayable;
import com.example.Location;
import com.example.Movement.VerticalMovement;
import com.example.SpriteManager.SpriteManagerLegionary;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public abstract class Legionary extends Enemy {

    public enum MovementState {WalkLeft,WalkRight,Steady,Death};
    int inertia;
    public MovementState movementState;
    private final SpriteManagerLegionary spriteManager;
    private boolean facingLeft = false;
    private final Component detectionZone;
    protected Obelix obelix;
    protected boolean patrolLeft;
    protected double leftLimit;
    protected double rightLimit;
    public int deathTimer = 0;

    public Legionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, SpriteManagerLegionary spriteManager, Rectangle rectangle, Obelix obelix, double leftLimit, double rightLimit) {
        super(location, displayable, horizontalMovement, verticalMovement,rectangle);
        this.spriteManager = spriteManager;
        this.movementState = MovementState.WalkRight;
        this.inertia = 2;
        this.detectionZone = new Component(location, rectangle.getWidth()+40, rectangle.getHeight(), -20,0);
        components.add(detectionZone);
        this.obelix = obelix;
        patrolLeft = false;
        this.leftLimit = leftLimit;
        this.rightLimit = rightLimit;

    }

    public void die() {
        if (movementState != MovementState.Death) {
            movementState = MovementState.Death;
        }
    }

    public int getDeathTimer() {
        return deathTimer;
    }

    public void patrol(){
        if (getLocation().getX() <= leftLimit) {
            patrolLeft = false;
        }
        else if (getLocation().getX() >= rightLimit) {
            patrolLeft = true;
        }

        if (patrolLeft) {
            movementState = MovementState.WalkLeft;
        }
        else {
            movementState = MovementState.WalkRight;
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
            case Death:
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
        // pour la mort du legionaire
        if (movementState == MovementState.Death) {
            deathTimer++;
            super.update();
            updateSprite(); // pour l'animation de mort
            return;
        }
        if (!detectObelix()) {
            patrol();
        }
        else{
            movementState = MovementState.Steady;
        }
        updateSpeed();
        super.update();
        updateSprite();

    }
}