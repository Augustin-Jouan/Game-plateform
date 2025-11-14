package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SurfaceTest {

    @org.junit.jupiter.api.Test
    void collision() {
        Location location1 = new Location(0,0);
        Location location2 = new Location(20,0);
        Surface surface1 = new Surface(location1,1,10);
        Surface surface2 = new Surface(location2,1,10);
        assertFalse(surface1.collision(surface2));
    }
    @Test
    void collision2(){
        Location location1 = new Location(0,0);
        Location location2 = new Location(5,0);
        Surface surface1 = new Surface(location1,1,10);
        Surface surface2 = new Surface(location2,1,10);
        assertTrue(surface1.collision(surface2));
    }

    @Test
    void collision3(){
        /* Collision horizontale mais pas verticale**/
        Location location1 = new Location(0,0);
        Location location2 = new Location(5,100);
        Surface surface1 = new Surface(location1,1,10);
        Surface surface2 = new Surface(location2,1,10);
        assertFalse(surface1.collision(surface2));
    }

    @Test
    void collision4(){
        /* Collision verticale mais pas horizontale*/
        Location location1 = new Location(0,0);
        Location location2 = new Location(100,5);
        Surface surface1 = new Surface(location1,10,1);
        Surface surface2 = new Surface(location2,10,1);
        assertFalse( surface1.collision(surface2));
    }
    void collision5(){
        Location location1 = new Location(0,0);
        Location location2 = new Location(0,30);
        Surface surface1 = new Surface(location1,10,10);
        Surface surface2 = new Surface(location2,10,10);

    }
}