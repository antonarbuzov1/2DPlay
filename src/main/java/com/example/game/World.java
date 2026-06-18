package com.example.game;

import java.io.Writer;
import java.util.ArrayList;

import javafx.application.Platform;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;

class World extends Canvas {
	private GraphicsContext graphicsContext;
	private ArrayList<GameObject> gameObjects = new ArrayList<GameObject>();
	private Image background;
	// Фактор (коэффициент) мастштабирования мира.
	private double scaleFactor = 1.0;
	private Player player;
	// Ускорение свободного падения
	private int gravity = 1;

	// Размеры окна:
	private int windowWidth = 0;
	private int windowHeight = 0;
	private WritableImage preparedBackground = null;

	public World(int width, int height, Image background, double scaleFactor) {
		super(width, height);
		graphicsContext = this.getGraphicsContext2D();
		graphicsContext.setImageSmoothing(false);
		this.background = background;
		this.scaleFactor = scaleFactor;
	}
	
	// Метод отрисовки фона игрового мира.
	private void drawBackground() {
   		int height = (int) super.getHeight();
   		int width  = (int) super.getWidth();
		if ((height != this.windowHeight) || (width != this.windowWidth)) {
			int imgWidth = (int) (background.getWidth());
			int imgHeight = (int) (background.getHeight());
			Canvas canvas = new Canvas(width, height);
			GraphicsContext ctx = canvas.getGraphicsContext2D();
			for (int y = 0; y < height; y += imgHeight) {
				for (int x = 0; x < width; x += imgWidth) {
					ctx.drawImage(background, x, y, imgWidth, imgHeight);
				}
			}
			preparedBackground = new WritableImage(width, height);
			canvas.snapshot(null, preparedBackground);
			this.windowHeight = height;
			this.windowWidth = width;
		}

		int imgWidth = (int) (preparedBackground.getWidth() * scaleFactor);
		int imgHeight = (int) (preparedBackground.getHeight() * scaleFactor);
		graphicsContext.drawImage(preparedBackground, 0, 0, imgWidth, imgHeight);
	}
	
	// Метод отрисовки игровых объектов.
	public void drawObjects() {
		// Цикл "for-each"
		for (GameObject obj : gameObjects) {
   			Point p = obj.getPosition();
   			double objectScaleFactor = obj.getScaleFactor();
   			
   			// Отрисовка хитбоксов для отладки
   			Rectangle hb = obj.getHitBox();
			graphicsContext.setStroke(Color.RED);
			graphicsContext.setLineWidth(2);
   			graphicsContext.strokeRect(hb.getX(), 
   						   hb.getY(), 
   			                           hb.getWidth() * scaleFactor, 
   			                           hb.getHeight() * scaleFactor);
   			                           
   			int imgWidth = (int) (obj.image.getWidth() * objectScaleFactor * scaleFactor);
   			int imgHeight = (int) (obj.image.getHeight() * objectScaleFactor * scaleFactor);
   			graphicsContext.drawImage(obj.image, p.x, p.y, imgWidth, imgHeight);
   			if (obj instanceof Player) {
   				Player player = (Player) obj;
   				String name = player.getName();
   				graphicsContext.setFill(Color.WHITE);
   				graphicsContext.fillRect(p.x, p.y - 22,
   					hb.getWidth() * scaleFactor,
   					4 * scaleFactor);
   				graphicsContext.setFill(Color.RED);
   				graphicsContext.fillText(name, p.x + 2, p.y - 10, imgWidth);
   			}
		}
	}
	
	private void updateObjects() {
		for (GameObject obj : gameObjects) {

			if (! (obj instanceof Wall)) {
				int deltaY = obj.getDeltaY();
				obj.setDeltaY(deltaY + gravity);
				obj.move(0, deltaY);
				ArrayList<GameObject> collisions = getCollisions(obj);
				if (! collisions.isEmpty()) {
					boolean wallFound = false;
					for (GameObject o : collisions) {
						if (o instanceof Wall) {
							wallFound = true;
							break;
						}
					}
					if (wallFound) {
						obj.move(0, -deltaY);
						obj.setDeltaY(0);
					}
				}
			}

			if (obj instanceof NPC) {
				int n = (int) (Math.random() * 10);
				ArrayList<GameObject> collisions;
				switch (n) {
					case 0:
						obj.move(5, 0);
						collisions = getCollisions(obj);
						if (! collisions.isEmpty()) {
							obj.move(-5, 0);
						}
						break;
					case 1:
						obj.move(-5, 0);
						collisions = getCollisions(obj);
						if (! collisions.isEmpty()) {
							obj.move(5, 0);
						}
						break;
					case 2:
						obj.move(0, 5);
						collisions = getCollisions(obj);
						if (! collisions.isEmpty()) {
							obj.move(0, -5);
						}
						break;
					case 3:
						obj.move(0, -5);
						collisions = getCollisions(obj);
						if (! collisions.isEmpty()) {
							obj.move(0, 5);
						}
						break;
				}
			}
		}
	}
	
	// Метод обновления игрового мира.
	public void update() {
		updateObjects();
		Platform.runLater( () -> {
			drawBackground();
			drawObjects();
		} );
	}
	
	public void addObject(GameObject obj) {
		gameObjects.add(obj);
		if (obj instanceof Player) {
			this.player = (Player) obj;
		}
	}
	
	public void removeObject(GameObject obj) {
		gameObjects.remove(obj);	
	}

	public ArrayList<GameObject> getObjects(Class c) {
		String className = c.getName();
		ArrayList<GameObject> result = new ArrayList<>();
		for (GameObject obj : gameObjects) {
			if (obj.getClass().getName().equals(className)) {
				result.add(obj);
			}
		}
		return result;
	}
	
	public Player getPlayer() {
		return this.player;
	}
	
	// Метод поиска столкновений объекта "obj" с другими объектами на карт.е
	// Метод возвращает список объектов, с которыми сталкивается "obj".
	public ArrayList<GameObject> getCollisions(GameObject obj) {
		ArrayList<GameObject> collisions = new ArrayList<GameObject>();
		for (GameObject otherObj : gameObjects) {
			if (otherObj == obj) {
				continue;
			}
			if (obj.isColliding(otherObj, scaleFactor)) {
				collisions.add(otherObj);
			}
		}
		return collisions;
	}
}
