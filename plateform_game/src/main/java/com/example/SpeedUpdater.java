package com.example;

import com.example.interfaces.VerticalMovement;

public class SpeedUpdater {
    public void updateSpeed(Obelix.MovementState state, com.example.interfaces.HorizontalMovement horizontalMovement, VerticalMovement verticalMovement, Obelix obelix) {
        switch (state) {
            case WalkLeft:
                horizontalMovement.changeSpeed(-2);
                return;
            case RunLeft:
                horizontalMovement.changeSpeed(-5);
                return;
            case WalkRight:
                horizontalMovement.changeSpeed(2);
                return;
            case RunRight:
                horizontalMovement.changeSpeed(5);
                return;
            case Jump:
                if (obelix.isOnGround()) {
                    verticalMovement.accelerate(-12.5);
                    obelix.setOnGround(false);
                }
                return;
            case Steady:
                horizontalMovement.changeSpeed(0);
        }
    }
}
