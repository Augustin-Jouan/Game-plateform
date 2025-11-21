package com.example.Block;

import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import com.example.Entity.Entity;
import com.example.Location;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class DirtBlock extends Block {

    public DirtBlock(double x, double y, Pane root, Camera camera, Rectangle rectangle, List<Displayable> displayables) {
        super(new Location(x, y), root, "/dirt_block.png", true,camera,rectangle,displayables);
    }

    @Override
    public void onCollision(Entity entity) {
        entity.onCollision(this);
    }
}