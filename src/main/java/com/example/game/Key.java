package com.example.game;

import javafx.geometry.Dimension2D;
import javafx.scene.image.Image;

public class Key extends GameObject implements Collectable {
    public Key(Image image, Point position) {
        super(image, position,
                new Dimension2D(image.getWidth(), image.getHeight()));
    }

    public int getWeight() {
        return 50;
    }
}
