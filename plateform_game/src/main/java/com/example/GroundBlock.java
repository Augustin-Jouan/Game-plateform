package com.example;

import javafx.scene.layout.Pane;

public class GroundBlock extends Block {

    public GroundBlock(double x, double y, Pane root,Camera camera) {
        super(new Location(x, y), root, "/draft-ground-block.png", true,camera);
    }

    @Override
    public void onCollision(Entity entity) {
        entity.onCollision(this);
    }
}