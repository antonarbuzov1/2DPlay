package com.example.game;

import javafx.scene.image.Image;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

// Шаблон проектирования "Синглетон" (Singleton) или "Одиночка".
class Resources {
	private static Resources instance = null;
	private static final String IMAGE_PATH = "tiny-creatures/Tilemap/";
	private static final String TILE_PATH  = "tiny-creatures/Tiles/";
	
	private Resources() {
	
	}
	
	public static Resources getInstance() {
		if (instance == null) {
			instance = new Resources();
		}
		
		return instance;
	}
	
	public Image getImage(String name){
		return new Image("/com/example/game/assets/" + IMAGE_PATH + name + ".png");
	}
	
	public Image getTile(String name) {
		return new Image("/com/example/game/assets/" + TILE_PATH + name + ".png");
	}
}
