package com.example.Block;

import com.example.Camera;
import com.example.Entity.Entity;
import com.example.Location;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class DirtBlock extends Block {

    public DirtBlock(double x, double y, Pane root, Camera camera, Rectangle rectangle) {
        super(new Location(x, y), root, "/dirt_block.png", true,camera,rectangle);
    }

    @Override
    public void onCollision(Entity entity) {
        entity.onCollision(this);
    }
}