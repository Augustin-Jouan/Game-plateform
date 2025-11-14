package com.example.interfaces;

import com.example.newPoint;

import java.awt.*;

public interface Surface {
    newPoint topLeftCorner();
    newPoint topRightCorner();
    newPoint bottomLeftCorner();
    newPoint bottomRightCorner();
    Double getHeight();
}
