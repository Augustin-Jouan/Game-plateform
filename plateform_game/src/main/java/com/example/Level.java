package com.example;

import java.util.ArrayList;
import java.util.List;

import com.example.Block.Block;
import com.example.Block.DirtBlock;
import com.example.Block.DirtBlock2;
import com.example.Block.GroundBlock;
import com.example.Graphics.Camera;
import com.example.Graphics.Displayable;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class Level {

    private final Pane root;
    private final List<Block> blocks = new ArrayList<>();

    // Simple level layout
    // 0 = empty, 1 = ground
    private final int[][] map = {
            {0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {1,1,1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {2,2,2,1,3,1,1,1,1,1,1,1,0,0,0,0,0,0,0,0,0,0},
            {3,2,3,2,2,2,2,2,3,2,2,2,0,0,0,0,0,0,0,0,0,0},
            {2,3,2,2,2,2,2,2,2,2,2,2,0,0,0,0,0,0,0,0,0,0},
            {2,2,2,2,2,2,2,2,2,2,2,2,0,0,0,0,0,0,0,0,0,0},
            {2,2,2,2,2,2,2,2,2,2,2,2,0,0,0,0,0,0,0,0,0,0},
            {2,2,2,2,2,2,2,2,2,2,2,2,0,0,0,0,0,0,0,0,0,0}

    };

    public Level(Pane root, Camera camera, List<Displayable> displayables) {
        this.root = root;
        load(camera,displayables);
    }

    private void load(Camera camera,List<Displayable> displayables) {
        double blockGroundHeight = new Image("/draft-ground-block.png").getHeight();
        double blockGroundWidth = new Image("/draft-ground-block.png").getWidth();
        double blockDirtHeight = new Image("/dirt_block.png").getHeight();
        double blockDirtWidth = new Image("/dirt_block.png").getWidth();
        double blockDirt2Height = new Image("/dirt_block2.png").getHeight();
        double blockDirt2Width = new Image("/dirt_block2.png").getWidth();
        Rectangle rectangle;
        // ici je change le debut de la matrice pour mettre des blocs à gauche de x=0
        double startX = -2 * blockGroundWidth;

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                switch (map[row][col]) {
                    case 1:
                        double a = startX + (col * blockGroundWidth);
                        double b = 1800 + row * blockGroundHeight; // adjust ground height
                        rectangle = new Rectangle(a,b,blockGroundWidth,blockGroundHeight);
                        GroundBlock groundBlock = new GroundBlock(a, b, root,camera,rectangle,displayables);
                        blocks.add(groundBlock);
                        break;
                    case 2:
                        double c = startX + (col * blockDirtWidth);
                        double d = 1800 + row * blockDirtHeight; // adjust ground height
                        rectangle = new Rectangle(c,d,blockDirtWidth,blockDirtHeight);
                        DirtBlock dirtBlock = new DirtBlock(c, d, root,camera,rectangle,displayables);
                        blocks.add(dirtBlock);
                        break;
                    case 3:
                        double e = startX + (col * blockDirt2Width);
                        double f = 1800 + row * blockDirt2Height; // adjust ground height
                        rectangle = new Rectangle(e,f,blockDirt2Width,blockDirt2Height);
                        DirtBlock2 dirt2Block = new DirtBlock2(e, f, root,camera,rectangle,displayables);
                        blocks.add(dirt2Block);
                        break;
                }
            }
        }
    }

    public List<Block> getBlocks() {
        return blocks;
    }
}