package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public record Ellipse(
        int x, int y, int width, int height,
        Color centerColor, Color edgeColor
) implements GradientShape {
    public Ellipse {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры эллипса должны быть положительными");
        }
        if (centerColor == null || edgeColor == null) {
            throw new IllegalArgumentException("Цвета не должны быть null");
        }
    }
}
