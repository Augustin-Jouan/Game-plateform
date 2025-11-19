package com.example;

import com.example.interfaces.HorizontalMovement;
import com.example.interfaces.VerticalMovement;

public class SpeedUpdater {
    HorizontalMovement horizontalMovement;
    VerticalMovement verticalMovement;
    public SpeedUpdater(HorizontalMovement horizontalMovement, VerticalMovement verticalMovement) {
        this.horizontalMovement = horizontalMovement;
        this.verticalMovement = verticalMovement;
    }
    public void updateSpeed(Obelix.MovementState state, Obelix obelix) {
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
