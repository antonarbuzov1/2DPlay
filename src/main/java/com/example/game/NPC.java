package com.example.game;

import javafx.scene.image.Image;
import javafx.geometry.Dimension2D;
//Для обработки столкновений с нпс и чтоб не было проблем было создан Класс NPC
class NPC extends Character {
	public NPC(Image image, Point position, String name,int HP) {
		super(image, position, 
		      new Dimension2D(image.getWidth(), image.getHeight()),  name,  HP);
	}
	public int getHP() {
		return this.HP;
	}
	public String getName() {
		return this.name;
	}
	
	public int getWeight() {
		return 500000;
	}
}
