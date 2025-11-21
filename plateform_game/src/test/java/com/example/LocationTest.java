package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LocationTest {

    @Test
    void testCoordinates() {
        Location loc = new Location(10.0, 20.0);
        // on verifie que les coordonnées sont correctes 
        assertEquals(10.0, loc.getX());
        assertEquals(20.0, loc.getY());

        // 3. on modifie puis on reteste
        loc.setX(50.0);
        loc.setY(60.0);

        assertEquals(50.0, loc.getX());
        assertEquals(60.0, loc.getY());
    }
}