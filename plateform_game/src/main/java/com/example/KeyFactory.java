package com.example;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

public class KeyFactory {
    public KeyFactory(){
    }

    public KeyHandler createBasic(Entity entity,Scene scene,PaneLevelOne pane){
        KeyHandler keyHandler = new KeyHandler();
        scene.setOnKeyPressed(event ->{
            keyHandler.keyPressed(event);
        });
        try {
            keyHandler.addInput(KeyCode.valueOf("LEFT"),entity,entity.getClass().getMethod("goLeft"),null);
            keyHandler.addInput(KeyCode.valueOf("RIGHT"),entity,entity.getClass().getMethod("goRight"),null);
            keyHandler.addInput(KeyCode.valueOf("UP"),entity,entity.getClass().getMethod("jump"),null);
            keyHandler.addInput(KeyCode.valueOf("SPACE"),pane,pane.getClass().getMethod("deathScreen"),null);
        } catch (NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }
        return keyHandler;
    }

    public keyReleaseHandler createRelease(Entity entity,Scene scene){
        keyReleaseHandler keyReleaseHandler = new keyReleaseHandler();

        scene.setOnKeyReleased(event -> {
            keyReleaseHandler.keyRelease(event);
        });
        
        try {
            keyReleaseHandler.addInput(KeyCode.valueOf("LEFT"),entity,entity.getClass().getMethod("resetMovement"),null);
            keyReleaseHandler.addInput(KeyCode.valueOf("RIGHT"),entity,entity.getClass().getMethod("resetMovement"),null);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (SecurityException e) {
            e.printStackTrace();
        }
        return keyReleaseHandler;
    }
}
