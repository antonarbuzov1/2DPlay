package com.example.game;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Dimension2D;
import javafx.geometry.Bounds;
import javafx.geometry.BoundingBox;

public class GameObject {
	private Point position;
	public Image image;
	private double scaleFactor = 1.0; // Фактор масштабирования
	private int deltaY = 0;
	
	// HitBox
	private Rectangle hitBox;

	public void setDeltaY(int value) {
		this.deltaY = value;
	}

	public int getDeltaY() {
		return deltaY;
	}

	public GameObject(Image image, Point position, Dimension2D dimension) {
		this.position = position;
		this.image = image;
		this.hitBox = new Rectangle(position.x, position.y,
					    dimension.getWidth() * scaleFactor,
		                            dimension.getHeight() * scaleFactor);
	}
	
	// Установка фактора масштабирования объекта
	public void setScaleFactor(double value) {
		this.scaleFactor = value;
	}
	
	// Метод получения фактора масштабирования объекта
	public double getScaleFactor() {
		return this.scaleFactor;
	}
	
	public Point getPosition() {
		return position;
	}
	
	public void move(int deltaX, int deltaY) {
		position.x += deltaX;
		position.y += deltaY;
		// Смещаем хитбокс вместе с игроком:
		hitBox.setX(hitBox.getX() + deltaX);
		hitBox.setY(hitBox.getY() + deltaY);
	}
	
	// Метод получения хитбокса для игрового объекта.
	public Rectangle getHitBox() {
		Rectangle newHitBox = new Rectangle(hitBox.getX(),
						    hitBox.getY(),
                                         	    hitBox.getWidth() * scaleFactor,
						    hitBox.getHeight() * scaleFactor);
		return newHitBox;
	}
	
	// Метод проверки, сталкивается ли этот объект с объектом "otherObject".
	public boolean isColliding(GameObject otherObject, double worldScaleFactor) {
	
		Bounds objectBounds = hitBox.getBoundsInParent();
		Bounds otherObjectBounds = otherObject.getHitBox().getBoundsInParent();
		
		Bounds objectBoundsScaled = new BoundingBox(objectBounds.getMinX(),
		                                       objectBounds.getMinY(),
		                                       objectBounds.getWidth() * scaleFactor * worldScaleFactor,
		                                       objectBounds.getHeight() * scaleFactor * worldScaleFactor);
	        Bounds otherObjectBoundsScaled = new BoundingBox(otherObjectBounds.getMinX(),
		                                       otherObjectBounds.getMinY(),
		                                       otherObjectBounds.getWidth() * worldScaleFactor,
		                                       otherObjectBounds.getHeight() * worldScaleFactor);
		                                       
		return objectBoundsScaled.intersects(otherObjectBoundsScaled);
	}
}
