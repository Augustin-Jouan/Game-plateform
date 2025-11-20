package com.example.Input;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler{

    private final Map<KeyCode,Object> inputObject;
    private final Map<KeyCode,Method> inputMethod;
    private final Map<KeyCode,Object[]> inputArgs;

    public KeyHandler(){
        inputObject = new HashMap<>();
        inputMethod = new HashMap<>();
        inputArgs = new HashMap<>();
    }

    public void addInput(KeyCode key,Object object,Method method,Object[] args){
        inputObject.put(key,object);
        inputMethod.put(key,method);
        inputArgs.put(key,args);
    }

    public void keyPressed(KeyEvent keyEvent) {
        KeyCode key = keyEvent.getCode();
        try {
            inputMethod.get(key).invoke(inputObject.get(key),inputArgs.get(key));
        } catch (Exception e) {
            System.out.println("Error");
        }
        
    }
    
}