package com.example;

import javafx.application.Application;
import javafx.scene.input.KeyCode;

public class KeyFactory {
    private Application application;
    public KeyFactory(Application application){
        this.application = application;
    }

    public KeyHandler createBasic(){
        KeyHandler keyHandler = new KeyHandler();
        try {
            keyHandler.addInput(KeyCode.valueOf("LEFT"),application,application.getClass().getMethod("goLeft"),null);
            keyHandler.addInput(KeyCode.valueOf("RIGHT"),application,application.getClass().getMethod("goRight"),null);
        } catch (NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }
        return keyHandler;
    }
}
