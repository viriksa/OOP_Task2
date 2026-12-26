package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public interface GradientShape {
    int x();
    int y();
    int width();
    int height();
    Color centerColor();
    Color edgeColor();
}
