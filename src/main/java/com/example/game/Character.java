package com.example.game;

import javafx.scene.image.Image;
import javafx.geometry.Dimension2D;
//Класс Персонаж  для создания дочерних классов с атрибутами хп и имя
class Character extends GameObject {
	public String name;
	public int HP;
	private Inventory inventory = new Inventory();
	
public Character(Image image, Point position,Dimension2D dimension, String name, int HP) {
		super(image, position, 
		new Dimension2D(image.getWidth(), image.getHeight()));
		this.name = name;
		this.HP = HP;
		
	}
	
	public Inventory getInventory() {
		return this.inventory;
	}
}
