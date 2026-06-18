package com.example.game;

import javafx.scene.image.Image;
import javafx.geometry.Dimension2D;

class Player extends Character {
	public Player(Image image, Point position, String name, int HP, int mana, int intellect) {
		super(image, position, 
		      new Dimension2D(image.getWidth(), image.getHeight()), name, HP);
	}
	public int getHP() {
		return this.HP;
	}
	public String getName() {
		return this.name;
	}
}
