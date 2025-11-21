package com.example.Entity;

import com.example.Component;
import com.example.Graphics.Displayable;
import com.example.Location;
import com.example.Movement.VerticalMovement;
import com.example.SpriteManager.SpriteManagerLegionary;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

public abstract class Legionary extends Enemy {

    public enum MovementState {WalkLeft,WalkRight,Steady,Death};
    int inertia;
    private MovementState movementState;
    private final SpriteManagerLegionary spriteManager;
    private boolean facingLeft = false;
    private final Component detectionZone;
    protected Obelix obelix;
    protected boolean patrolLeft;
    protected double leftLimit;
    protected double rightLimit;
    private int deathTimer = 0;

    /**
     * Bref
     * @param location
     * @param displayable Objet bizzare
     * @param horizontalMovement
     * @param verticalMovement
     * @param spriteManager
     * @param rectangle
     * @param obelix
     * @param leftLimit
     * @param rightLimit
     */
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

    public void setMovementState(MovementState movementState) {
        this.movementState = movementState;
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
        patrol();
        updateSpeed();
        super.update();
        updateSprite();

    }
}