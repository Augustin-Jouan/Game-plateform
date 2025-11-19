package com.example.Movement;

import com.example.Block.Block;
import com.example.Displayable;
import com.example.Entity.Enemy;
import com.example.Entity.Entity;
import com.example.Level;

import java.util.List;

public class Collision {

    // Check collision between two Displayables
    public static boolean check(Displayable a, Displayable b) {
        return a.getSprite().getBoundsInParent().intersects(b.getSprite().getBoundsInParent());
    }

    // Handle collisions between entities and blocks, and between entities themselves
    public static void handleAll(Entity entity1, List<Enemy> entities, Level level) {
        // Entity <-> Block collisions
        for (Block block : level.getBlocks()) {
            if (!block.isCollidable()) continue;

            if (entity1.getRectangle().intersects(block.getRectangle().getBoundsInParent())) {
                block.onCollision(entity1);
                
            }
            for(Enemy entity2 : entities) {
                if (entity2.getRectangle().intersects(block.getRectangle().getBoundsInParent())) {
                    block.onCollision(entity2);
                }
            }

        }

        //Entity <-> Entity collisions
        /**for(Enemy entity2 : entities) {
            if (entity1.getRectangle().intersects(entity2.getRectangle().getBoundsInParent())) {
                entity1.onCollision(entity2);
                entity2.onCollision(entity1);
            }
        }**/
    }
}