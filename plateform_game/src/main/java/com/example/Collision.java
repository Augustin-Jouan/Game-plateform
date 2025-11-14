package com.example;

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

            if (check(entity1.getDisplayable(), block.getDisplayable())) {
                block.onCollision(entity1);
                
            }
            for(Enemy entity2 : entities) {
                if (check(entity2.getDisplayable(), block.getDisplayable())) {
                    block.onCollision(entity2);
                }
            }

        }

        //Entity <-> Entity collisions
        for(Enemy entity2 : entities) {
            if (check(entity1.getDisplayable(), entity2.getDisplayable())) {
                entity1.onCollision(entity2);
                entity2.onCollision(entity1);
            }
        }
    }
}