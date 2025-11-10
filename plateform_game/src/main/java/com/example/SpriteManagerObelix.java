package com.example;

import com.example.Obelix.MovementState;

public class SpriteManagerObelix implements com.example.interfaces.SpriteManagerObelix {

    private int frameIndex = 0;
    private long lastFrameTime = 0;
    

    public SpriteManagerObelix(){
    }

    @Override
    public void changeSprite(Obelix obelix) {
        Long now = System.nanoTime();
        if (now - lastFrameTime < 100_000_000) {
            return; // Limit to 10 frames per second
        }
        lastFrameTime = now;

        String basePath = "/asset/obelix/";
        String[] frames;

        switch (obelix.getMovementState()) {
            case Jump:
                frames = new String[]{
                    basePath + "jump/obelix_jump1.png",
                };
                break;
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
            // case Steady:
            //     if (obelix.isFacingLeft()) {
            //         frames = new String[] { basePath + "wait/obelix_wait2.png" };
            //     } else {
            //         frames = new String[] { basePath + "wait/obelix_wait.png" };
            //     }
            //     break;

            default:
                frames = new String[] { basePath + "wait/obelix_wait.png" };
        }

        // m-a-j des images
        frameIndex = (frameIndex + 1) % frames.length;
        System.out.println(frameIndex);
        obelix.getSprite().setImage(new javafx.scene.image.Image(getClass().getResourceAsStream(frames[frameIndex])));
        
        // pour aller a gauche
        if (obelix.getMovementState() == MovementState.WalkLeft || obelix.getMovementState() == MovementState.RunLeft)
            obelix.getSprite().setScaleX(-1);
        else
            obelix.getSprite().setScaleX(1);
    }
    
}
