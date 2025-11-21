package com.example.Movement;

import com.example.Entity.Entity;
import com.example.Location;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerticalMovementTest {

    @Test
    void testAccelerate() {
        Location loc = new Location(0, 0);
        VerticalMovement vm = new VerticalMovement(loc);
        
        // on teste l'acceleration
        vm.accelerate(10.0);
        assertEquals(10.0, vm.getSpeed());

        vm.accelerate(-5.0);
        assertEquals(5.0, vm.getSpeed());
    }

    @Test
    void testUpdateMovesEntity() {
        // on crée des mocks pour Location et Entity
        Location mockLoc = Mockito.mock(Location.class);
        Entity mockEntity = Mockito.mock(Entity.class);

        //on crée le VerticalMovement avec les mocks
        VerticalMovement vm = new VerticalMovement(mockLoc);
        vm.addEntity(mockEntity);
        vm.setSpeed(15.0);

        // on configure le mock pour retourner une position Y spécifique
        when(mockLoc.getY()).thenReturn(10.0);

        // on appelle update et on vérifie que l'entité a été déplacée correctement
        vm.update();
        verify(mockEntity).setY(25.0);
    }
}