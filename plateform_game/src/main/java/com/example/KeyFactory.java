package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

public class KeyFactory {
    private Application application;
    public KeyFactory(Application application){
        this.application = application;
    }

    public KeyHandler createBasic(Entity entity,Scene scene){
        KeyHandler keyHandler = new KeyHandler();
        scene.setOnKeyPressed(event ->{
            keyHandler.keyPressed(event);
        });
        try {
            keyHandler.addInput(KeyCode.valueOf("LEFT"),entity,entity.getClass().getMethod("goLeft"),null);
            keyHandler.addInput(KeyCode.valueOf("RIGHT"),entity,entity.getClass().getMethod("goRight"),null);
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
