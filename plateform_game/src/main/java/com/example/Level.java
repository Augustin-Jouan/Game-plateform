package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class Level {

    private Pane root;
    private List<Block> blocks = new ArrayList<>();
    private static final int BLOCK_SIZE = 64;

    // Simple level layout
    // 0 = empty, 1 = ground
    private int[][] map = {
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {1,1,1,1,1,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0}
    };

    public Level(Pane root,Camera camera) {
        this.root = root;
        load(camera);
    }

    private void load(Camera camera) {
        Rectangle rectangle;
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                if (map[row][col] == 1) {
                    double x = col * BLOCK_SIZE;
                    double y = 500 + row * BLOCK_SIZE; // adjust ground height
                    rectangle = new Rectangle(x,y,BLOCK_SIZE,BLOCK_SIZE);
                    GroundBlock block = new GroundBlock(x, y, root,camera,rectangle);
                    blocks.add(block);
                    block.display();
                }
            }
        }
    }

    public List<Block> getBlocks() {
        return blocks;
    }
}