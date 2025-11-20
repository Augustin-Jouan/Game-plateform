package com.example.SpriteManager;

import com.example.Entity.Legionary;
import com.example.Entity.Legionary.MovementState;

public class SpriteManagerLegionary {

    private int frameIndex = 0;
    private long lastFrameTime = 0;

    public SpriteManagerLegionary() {
    }


    public void changeSprite(Legionary legionary) {
        Long now = System.nanoTime();
        if (now - lastFrameTime < 100_000_000) {
            return; // Limit to 10 frames per second
        }
        lastFrameTime = now;

        String basePath = "/asset/legionary01/";
        String[] frames;

        switch (legionary.getMovementState()) {
            case WalkLeft:
            case WalkRight:
                frames = new String[] {
                    basePath + "walk/Legionary01_walk01.png",
                    basePath + "walk/Legionary01_walk02.png",
                    basePath + "walk/Legionary01_walk03.png",
                    basePath + "walk/Legionary01_walk04.png",
                    basePath + "walk/Legionary01_walk05.png",
                };
                break;
            case Death:
                frames = new String[] {
                    basePath + "death/Legionary01_death1.png",
                    basePath + "death/Legionary01_death2.png",
                    basePath + "death/Legionary01_death3.png",
                };
                break;
            default:
                frames = new String[] { basePath + "wait/Legionary01_wait.png"};
        }

        // m-a-j des images
        frameIndex = (frameIndex + 1) % frames.length;
        legionary.getSprite().setImage(new javafx.scene.image.Image(getClass().getResourceAsStream(frames[frameIndex])));

        //GESTION DES SPRITES VERS LA GAUCHE
        
        // pour aller a gauche
        if (legionary.getMovementState() == MovementState.WalkLeft){
            legionary.setFacingLeft(true);
            legionary.getSprite().setScaleX(-1);
        // pour aller a droite
        } else if (legionary.getMovementState() == MovementState.WalkRight) {
            legionary.setFacingLeft(false);
            legionary.getSprite().setScaleX(1);
        // pour le wait
        } else {
            if (legionary.isFacingLeft()) {
                legionary.getSprite().setScaleX(-1);
            } else {
                legionary.getSprite().setScaleX(1);
            }
        }

        // pour mettre le sprite en bas lors de la mort
        if (legionary.getMovementState() == MovementState.Death) {
            double hitboxHeight = legionary.getRectangle().getHeight();
            double spriteHeight = legionary.getSprite().getImage().getHeight();
            legionary.getSprite().setTranslateY(hitboxHeight - spriteHeight);
        } else {
            legionary.getSprite().setTranslateY(0);
        }
    }

}