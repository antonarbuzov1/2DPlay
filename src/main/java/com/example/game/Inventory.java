package com.example.game;

import java.util.ArrayList;

class Inventory {
	private ArrayList<GameObject> items = new ArrayList<>();
	public void put(GameObject obj) {
		this.items.add(obj);
	}
	
	public void remove(GameObject obj) {
		this.items.remove(obj);
	}
	
	public ArrayList<GameObject> getItems() {
		return this.items;
	}
	
	public int size() {
		return items.size();
	}
}
