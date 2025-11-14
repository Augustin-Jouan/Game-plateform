package com.example;

import javafx.application.Application;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

public class killTest {

    @Test
    void killTest() {
        /* Obélix tue un ennemi lorsqu'il touche sa tête.*/
        Location location = new Location(0,0);
        Displayable displayable = mock(Displayable.class);
        VerticalMovement verticalMovement = new VerticalMovement(location);
        HorizontalMovement horizontalMovement = new HorizontalMovement(location);
        SpriteManagerObelix spriteManagerObelix = mock(SpriteManagerObelix.class);
        Surface surface = new Surface(location,10,10);
        App app = mock(App.class);



        Obelix obelix = new Obelix(location,displayable,horizontalMovement,verticalMovement,spriteManagerObelix,surface);
        ;
        Location location2 = new Location(0,20);
        VerticalMovement verticalMovement2 = new VerticalMovement(location2);
        HorizontalMovement horizontalMovement2 = new HorizontalMovement(location2);
        Surface surface2 = new Surface(location2,10,10);

        List<Enemy> enemies = new ArrayList<>();
        DefaultLegionary defaultLegionary = new DefaultLegionary(location2,displayable,horizontalMovement2,verticalMovement2,surface2);
        enemies.add(defaultLegionary);

        doAnswer(invocation -> {
            List<Enemy> items = invocation.getArgument(0);
            for (Enemy item : items) {
                enemies.remove(item);
            }
            return null; // void method returns null
        }).when(app).kill(any());

        int i = 0;
        while (i < 10){
            obelix.update();
            obelix.killNear(enemies,app);
            i += 1;
            System.out.println(obelix.location.getY());
        }
        assertEquals(enemies.size(),0);
    }
}
