package com.example;

public class DefaultLegionary extends Legionary {

    private enum MovementState {WalkLeft, WalkRight};

    //Attributes
    private MovementState movementState;
    private SpriteManagerDefaultLegionary spriteManager;

    //Constructor
    public DefaultLegionary(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement,Surface surface, SpriteManagerDefaultLegionary spriteManager) {
        super(location, displayable, horizontalMovement, verticalMovement,surface);
        this.spriteManager = spriteManager;
    }

    //Methods
    @Override
    public void attack() {
        System.out.println("DefaultLegionary attacks!");
    }

    @Override
    public void update() {
        patrol();  // moves back and forth
        super.update();  // apply physics + gravity + rendering
    }

    public void moveLeft() {
        movementState = MovementState.WalkLeft;
        location.setX(location.getX() - 2);
    }

    public void moveRight() {
        movementState = MovementState.WalkRight;
        location.setX(location.getX() + 2);
    }

    public MovementState getMovementState() {
        return movementState;
    }

    public void updateSprite(){
        spriteManager.changeSprite(this);
    }
}