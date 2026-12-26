package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.PixelSurface;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class JavaFxPixelSurface implements PixelSurface {
    private final Canvas canvas;
    private final PixelWriter pixelWriter;

    public JavaFxPixelSurface(Canvas canvas) {
        if (canvas == null) throw new IllegalArgumentException("Canvas не должен быть null");
        this.canvas = canvas;
        this.pixelWriter = canvas.getGraphicsContext2D().getPixelWriter();
    }

    @Override public int width() {
        return (int) canvas.getWidth();
    }

    @Override public int height() {
        return (int) canvas.getHeight();
    }

    @Override public void setColor(int x, int y, Color color) {
        if (x >= 0 && y >= 0 && x < width() && y < height()) {
            pixelWriter.setColor(x, y, color);
        }
    }
}
