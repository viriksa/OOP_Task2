package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.Circle;
import com.cgvsu.rasterization.Ellipse;
import com.cgvsu.rasterization.EllipseRasterizer;
import com.cgvsu.rasterization.PixelSurface;
import com.cgvsu.rasterization.ShapeRasterizer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class RasterizationController {
    @FXML private AnchorPane anchorPane;
    @FXML private Canvas canvas;

    private ShapeRasterizer rasterizer;

    @FXML
    private void initialize() {
        rasterizer = new EllipseRasterizer();

        anchorPane.widthProperty().addListener((obs, oldValue, newValue) ->
                canvas.setWidth(newValue.doubleValue()));
        anchorPane.heightProperty().addListener((obs, oldValue, newValue) ->
                canvas.setHeight(newValue.doubleValue()));

        drawExamples();
    }

    private void drawExamples() {
        PixelSurface surface = new JavaFxPixelSurface(canvas);

        rasterizer.draw(new Ellipse(450, 50, 300, 150, Color.YELLOW, Color.RED), surface);
        rasterizer.draw(new Ellipse(30, 90, 240, 120, Color.WHITE, Color.BLUE), surface);
        rasterizer.draw(new Circle(600, 400, 80, Color.LIME, Color.DARKGREEN), surface);
        rasterizer.draw(new Ellipse(420, 270, 100, 200, Color.ORANGE, Color.ORANGE), surface);
    }
}
