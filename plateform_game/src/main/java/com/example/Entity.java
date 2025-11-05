package com.example;

import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class Entity {

    // --- Attributs ---
    protected Point2D position;
    protected Image spriteSheet;
    protected ImageView sprite;

    // --- Constructeur ---
    public Entity(double x, double y, String imagePath) {
        this.position = new Point2D(x, y);
        this.spriteSheet = new Image(getClass().getResource(imagePath).toExternalForm());
        this.sprite = new ImageView(spriteSheet);

        // On place le sprite à la position de l'entité
        this.sprite.setTranslateX(x);
        this.sprite.setTranslateY(y);
    }

    // --- Getter pour la position ---
    public Point2D getPosition() {
        return position;
    }

    // --- Getter pour le sprite (pour pouvoir l’ajouter au Pane) ---
    public ImageView getSprite() {
        return sprite;
    }

    // --- Méthode abstraite à implémenter par les sous-classes ---
    public abstract void update();
}
