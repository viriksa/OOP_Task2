package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public record Circle(
        int centerX, int centerY, int radius,
        Color centerColor, Color edgeColor
) implements GradientShape {
    public Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
        if (centerColor == null || edgeColor == null) {
            throw new IllegalArgumentException("Цвета не должны быть null");
        }
    }

    @Override public int x() { return centerX - radius; }
    @Override public int y() { return centerY - radius; }
    @Override public int width() { return radius * 2; }
    @Override public int height() { return radius * 2; }
}
