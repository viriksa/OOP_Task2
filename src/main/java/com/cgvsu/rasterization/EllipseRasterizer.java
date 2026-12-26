package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public class EllipseRasterizer implements ShapeRasterizer {
    @Override
    public void draw(GradientShape shape, PixelSurface surface) {
        if (shape == null || surface == null) {
            throw new IllegalArgumentException("Фигура и поверхность не должны быть null");
        }

        double a = shape.width() / 2.0;
        double b = shape.height() / 2.0;
        double xc = shape.x() + a;
        double yc = shape.y() + b;

        int rowFrom = Math.max(shape.y(), 0);
        int rowTo = Math.min(shape.y() + shape.height() - 1, surface.height() - 1);

        for (int row = rowFrom; row <= rowTo; row++) {
            double dy = row + 0.5 - yc;
            double ty = dy / b;
            double under = 1.0 - ty * ty;
            if (under < 0) continue;

            double half = a * Math.sqrt(under);
            int xLeft = Math.max((int) Math.ceil(xc - half - 0.5), 0);
            int xRight = Math.min((int) Math.floor(xc + half - 0.5), surface.width() - 1);

            for (int col = xLeft; col <= xRight; col++) {
                double tx = (col + 0.5 - xc) / a;
                double t = Math.min(1.0, Math.sqrt(tx * tx + ty * ty));
                Color color = shape.centerColor().interpolate(shape.edgeColor(), t);
                surface.setColor(col, row, color);
            }
        }
    }
}
