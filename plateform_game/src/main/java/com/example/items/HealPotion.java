package com.example.items;

import com.example.Camera;
import com.example.Displayable;
import com.example.Entity.Obelix;
import com.example.Location;
import com.example.Pane.PaneLevelOne;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class HealPotion {
    Location location;
    Rectangle rectangle;
    Displayable displayable;
    public HealPotion(Location location, Pane pane, Camera camera) {
        this.location = location;
        this.displayable = new Displayable(location,pane, "/potion.png",camera);
        this.rectangle = new Rectangle(location.getX(),location.getY(),displayable.getWidth(),displayable.getHeight());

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
