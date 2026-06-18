package com.example.game;

import javafx.scene.image.Image;
import javafx.geometry.Dimension2D;

class HP extends GameObject implements Collectable {
	public HP(Image image, Point position) {
		super(image, position, 
		      new Dimension2D(image.getWidth(), image.getHeight()));
	}
	
	public int getWeight() {
		return 250;
	}
}
