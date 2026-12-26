package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public interface PixelSurface {
    int width();
    int height();
    void setColor(int x, int y, Color color);
}
