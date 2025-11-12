package com.example;

import javafx.scene.image.Image;

public class SpriteManagerDefaultLegionary {
    private int frameIndex = 0;
    private long lastFrameTime = 0;
    String[] frames;

    public SpriteManagerDefaultLegionary() {
        String basePath = "/asset/legionary01/";
        frames = new String[] {
                basePath + "legionary01_walk01.png",
                basePath + "legionary01_walk02.png",
                basePath + "legionary01_walk03.png",
                basePath + "legionary01_walk04.png",
                basePath + "legionary01_walk05.png"
        };
    }

    public void changeSprite(DefaultLegionary legionary){
        long now = System.nanoTime();
        if(now - lastFrameTime < 100_000_000){
            return;
        }
        lastFrameTime = now;
        frameIndex = (frameIndex + 1) % frames.length;
        legionary.getSprite().setImage(new javafx.scene.image.Image(getClass().getResourceAsStream(frames[frameIndex])));
        if (legionary.getMovementState() == MovementState.WalkLeft){
            legionary.getSprite.setScaleX(-1);
        }
        else{
            legionary.getSprite.setScaleX(1);
        }
    }
}

