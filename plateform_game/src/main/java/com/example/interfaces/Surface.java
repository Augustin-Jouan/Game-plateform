package com.example.interfaces;

import java.awt.*;

public interface Surface {
    Point topLeftCorner();
    Point topRightCorner();
    Point bottomLeftCorner();
    Point bottomRightCorner();
    Double getHeight();
}
