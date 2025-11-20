package com.example.items;

import com.example.Camera;
import com.example.Displayable;
import com.example.Entity.Obelix;
import com.example.Location;
import com.example.Pane.PaneLevelOne;
import com.example.interfaces.VerticalMovement;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class HealPotion {
    Location location;
    Rectangle rectangle;
    Displayable displayable;
    VerticalMovement verticalMovement;
    public HealPotion(Location location, Pane pane, Camera camera, List<Displayable> displayables) {
        this.location = location;
        this.displayable = new Displayable(location,pane, "/potion.png",camera,displayables);
        this.displayable.newSize(50,50);
        this.rectangle = new Rectangle(location.getX(),location.getY(),displayable.getWidth(),displayable.getHeight());
        this.verticalMovement = new com.example.Movement.VerticalMovement(location);

    }
    public boolean check(Obelix obelix, PaneLevelOne pane) {
        if (rectangle.intersects(obelix.getRectangle().getBoundsInParent())){
            System.out.println("HealPotion check");
            obelix.heal(1);
            displayable.destroy();
            return true;
        }
        else{
            return false;
        }
    }
    public void update(){
        displayable.display();
    }
}
