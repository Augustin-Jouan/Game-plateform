package com.example;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class Killer {
    PaneLevelOne pane;
    public Killer(PaneLevelOne pane){
        this.pane = pane;
    }
    public void killNear (List<Enemy> enemies, Component foot){
        List<Enemy> toKill = new ArrayList<>();
        for(Enemy enemy : enemies){
            if (enemy instanceof DefaultLegionary){
                if (((DefaultLegionary)enemy).hitHead(foot)) {
                    System.out.println("Kill");
                    toKill.add(enemy);
                }
            }
        }
        pane.kill(toKill);
    }
}
