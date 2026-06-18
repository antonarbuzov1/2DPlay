package com.example.game;

import javafx.scene.image.Image;

// Шаблон проектирования "Строитель" (Builder):
class PlayerBuilder {
	private int HP = 100;
	private int mana = 100;
	private int intellect = 100;
	private String name = "";
	private Image image;
	private Point position;
	
	public PlayerBuilder setHP(int HP) {
		this.HP = HP;
		return this;
	}
	
	public PlayerBuilder setMana(int mana) {
		this.mana = mana;
		return this;
	}
	
	public PlayerBuilder setIntellect(int intellect) {
		this.intellect = intellect;
		return this;
	}
	
	public PlayerBuilder setName(String name) {
		this.name = name;
		return this;
	}
	
	public PlayerBuilder setImage(Image image) {
		this.image = image;
		return this;
	}
	
	public PlayerBuilder setPosition(Point pos) {
		this.position = pos;
		return this;
	}
	
	public Player build() {
		return new Player(this.image, 
			          this.position, 
			          this.name,
			          this.HP,
			          this.mana,
			          this.intellect);
	}
}
