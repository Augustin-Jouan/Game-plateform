package com.example;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;
    protected Location location;
    private Displayable displayable;
    protected  HorizontalMovement horizontalMovement;
    protected VerticalMovement verticalMovement;
    protected boolean onGround = false;
    protected Surface surface;

    // --- Constructeur ---
    public Entity(Location location, Displayable displayable, HorizontalMovement horizontalMovement, VerticalMovement verticalMovement,Surface surface) {
        this.location = location;
        this.displayable = displayable;
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;
        this.surface = surface;

    }

    // --- Getter pour la position ---
    public Location getLocation() {
        return location;
    }

    // --- Méthode abstraite à implémenter par les sous-classes ---
    public void update() {
        horizontalMovement.update();
        if (onGround){
            verticalMovement.accelerate(0);
        } else {
            verticalMovement.accelerate(App.GRAVITY);
        }
        verticalMovement.update();
        displayable.display();
    }

    public void accelerateX(double acceleration) {
        horizontalMovement.accelerate(acceleration);
    }

    public ImageView getSprite() {
        return displayable.getSprite();
    }

    public double getSpeed() {
        return horizontalMovement.getSpeed();
    }

    public void resetSpeed() {
        horizontalMovement.changeSpeed(0);
    }

    public void onCollision(Block block) {
        if (block instanceof GroundBlock) {
            
            // On récupère la hauteur ACTUELLE du sprite (ex: 67px)
            double currentSpriteHeight = this.displayable.getHeight();
            
            // On calcule le bas de l'entité en 'double' (précis)
            // SANS utiliser bottomLeftCorner() (qui arrondit en 'int')
            double entityBottom = this.location.getY() + currentSpriteHeight;
            
            // On récupère le haut du bloc en 'double' (précis)
            // SANS utiliser topLeftCorner() (qui arrondit en 'int')
            // On accède à 'location' de Block.java (il est 'protected', on y a accès)
            double blockTop = block.location.getY(); 

            // Cette condition est maintenant 100% précise, sans arrondi
            if (verticalMovement.getSpeed() >= 0 && entityBottom >= blockTop) {
                
                // On positionne l'entité pile sur le bloc
                location.setY(blockTop - currentSpriteHeight);
                
                verticalMovement.setSpeed(0);
                onGround = true;
            }
        }
    }

    public Surface getSurface() {
        return surface;
    }

    public void onCollision(Entity other) {
        // Get horizontal bounds of both entities
        double thisLeft = surface.topLeftCorner().getX();
        double thisRight = surface.topRightCorner().getX();
        double otherLeft = other.getSurface().topLeftCorner().getX();
        double otherRight = other.getSurface().topRightCorner().getX();

        // Check if overlapping horizontally
        if (thisRight > otherLeft && thisLeft < otherRight) {
            double dx = location.getX() - other.getLocation().getX();

            // Compute minimum displacement to separate entities
            double overlap;
            if (dx > 0) {
                overlap = otherRight - thisLeft;
                location.setX(location.getX() + overlap); // push this entity to the right
            } else {
                overlap = thisRight - otherLeft;
                location.setX(location.getX() - overlap); // push this entity to the left
            }

            // Stop horizontal movement in the collision direction
            horizontalMovement.changeSpeed(0);
        }
    }

    public Displayable getDisplayable() {
        return displayable;
    }
}