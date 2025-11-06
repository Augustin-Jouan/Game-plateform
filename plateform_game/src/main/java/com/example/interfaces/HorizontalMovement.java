package com.example.interfaces;

public interface  HorizontalMovement {
    void changeSpeed(double speed);
    void accelerate(double acceleration);
    void update();
    double getSpeed();
    void goLeft();
    void goRight();
    void resetSpeed();
}
