package com.example.game;

import javafx.geometry.Dimension2D;
import javafx.scene.image.Image;

public class ClosedDoor extends GameObject {
    public ClosedDoor(Image image, Point position) {
        super(image, position,
                new Dimension2D(image.getWidth(), image.getHeight()));
    }
}
