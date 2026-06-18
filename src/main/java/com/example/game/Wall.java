package com.example.game;

import javafx.scene.image.Image;
import javafx.geometry.Dimension2D;

class Wall extends GameObject {
	public Wall(Image image, Point position) {
		super(image, position, 
		      new Dimension2D(image.getWidth(), image.getHeight()));
	}
}
