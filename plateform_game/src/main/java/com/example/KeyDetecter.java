package com.example;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;
public class KeyDetecter extends JFrame implements KeyListener{

    private Map<Integer,Object> inputObject;
    private Map<Integer,Method> inputMethod;
    private Map<Integer,Object[]> inputArgs;

    public KeyDetecter(){
        inputObject = new HashMap<>();
        inputMethod = new HashMap<>();
        inputArgs = new HashMap<>();
    }

    public void init() {
        this.addKeyListener(this);
    }

    public void addInput(int key,Object object,Method method,Object[] args){
        inputObject.put(key,object);
        inputMethod.put(key,method);
        inputArgs.put(key,args);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int key = keyEvent.getKeyCode();
        try {
            inputMethod.get(key).invoke(inputObject.get(key),inputArgs.get(key));
        } catch (Exception e) {
            System.out.println("Error");
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e){};

    @Override
    public void keyTyped(KeyEvent e) {}
    
}