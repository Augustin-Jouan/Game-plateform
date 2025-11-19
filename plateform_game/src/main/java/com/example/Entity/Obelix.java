package com.example.Entity;

import com.example.*;
import com.example.Movement.VerticalMovement;
import com.example.Pane.PaneLevelOne;
import com.example.interfaces.HorizontalMovement;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class Obelix extends Entity {

    enum MovementState {WalkLeft,WalkRight,RunRight,RunLeft,Steady,Jump}
    int inertia;
    private MovementState movementState;
    private com.example.interfaces.SpriteManagerObelix spriteManager;
    private boolean facingLeft = false;
    private int hp;
    private Component foot;
 
    public Obelix(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, com.example.interfaces.SpriteManagerObelix spriteManager, Rectangle rectangle) {
        super(location,displayable,horizontalMovement, verticalMovement,rectangle);
        movementState = MovementState.Steady;
        inertia = 0;
        hp = 1;
        this.spriteManager = spriteManager;
        this.foot = new Component(location,rectangle.getWidth(), rectangle.getHeight()/10,0, rectangle.getHeight() * ((double) 9 /10));

    }

    public int getHp() {
        return hp;
    }

    public boolean isFacingLeft() {
        return facingLeft;
    }

    public void setFacingLeft(boolean facingLeft) {
        this.facingLeft = facingLeft;
    }

    public void jump(){
        movementState = MovementState.Jump;
        updateSpeed();
    }

    public void goLeft(){   
        facingLeft = true;     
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
        facingLeft = false;     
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
                    verticalMovement.accelerate(-12.5);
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


    public void update(PaneLevelOne pane) {
        super.update();
        foot.updateLocation();
        if (location.getY() > 2400) {
            hp--;
        }
        if (hp < 1) {
            pane.handleObelixDeath();
        }
        if (location.getX() > 2400) {
            pane.handleObelixVictory();
        }
    }

    public void checkingVictory(PaneLevelOne pane) {
        super.update();
        foot.updateLocation();
        if (location.getX() > 2400) {
            pane.handleObelixVictory();
        }
    }


    public void killNear (List<Enemy> enemies, PaneLevelOne pane){
        Rectangle enemyRectangle;
        List<Enemy> toKill = new ArrayList<>();
        for(Enemy enemy : enemies){
            if (enemy instanceof DefaultLegionary){
                if (((DefaultLegionary)enemy).hitHead(foot)) {
                    System.out.println("Kill");
                    toKill.add(enemy);
                }
            }
        }
        pane.kill(toKill);
    }

    // vérifier si Obelix vient d'atterrir pour mettre a jour son sprite en conséquence
    public void checkLandingStateChange() {
        if (onGround && movementState == MovementState.Jump) {
            double vx = horizontalMovement.getSpeed();

            if (vx > 0) { // va vers la droite
                if (inertia > 8) {
                    movementState = MovementState.RunRight;
                } else {
                    movementState = MovementState.WalkRight;
                }
            } else if (vx < 0) { // va vers la gauche
                if (inertia > 8) {
                    movementState = MovementState.RunLeft;
                } else {
                    movementState = MovementState.WalkLeft;
                }
            } else {
                movementState = MovementState.Steady;
            }

            updateSpeed();
        }
    }
}