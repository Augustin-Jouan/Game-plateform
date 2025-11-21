package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheckpointTest {

    @Test
    void testCheckpointStoresLocation() {
        Location loc = new Location(100, 200);
        Checkpoint cp = new Checkpoint(loc);

        // ici on fait une simple verif que le checkpoint stocke bien la location
        assertEquals(loc, cp.location);
        assertEquals(100, cp.location.getX());
    }
}