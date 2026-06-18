package com.example.game;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.text.Text;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyCode;
import javafx.geometry.Dimension2D;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;


//Библиотеки для добавления скролла
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.geometry.Orientation;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;


public class Game extends Application {
    private final int STEP_SIZE = 5;
    private int stopFlag = 0;
    private World world;
    private Player player;
    private final int PLAYER_JUMP_FORCE = -15;

    public static void main(String[] args) {
        launch(args);
    }

    private void playerMove(int dx, int dy) {
        ArrayList<GameObject> result;
        player.move(dx, dy);
        result = world.getCollisions(player);
        boolean blocked = false;
        for (GameObject obj : result) {
            if (obj instanceof Wall) {
                blocked = true;
            }
            if (obj instanceof Collectable) {
                player.getInventory().put(obj);
                world.removeObject(obj);
                System.out.println("Размер инвентаря: "
                        + player.getInventory().size());
                if (obj instanceof HP) {
                    System.out.println("+1 HP");
                }
                if (obj instanceof Key) {
                    ArrayList<GameObject> doors = world.getObjects(ClosedDoor.class);
                    ClosedDoor closedDoor = (ClosedDoor) doors.get(0);
                    world.removeObject(closedDoor);
                    Image tinyDungeon = Resources.getInstance().getImage("Kenney_tiny_dungeon");
                    PixelReader reader = tinyDungeon.getPixelReader();
                    WritableImage openDoorImage = new WritableImage(reader, 153, 0, 16, 16);
                    OpenDoor openDoor = new OpenDoor(openDoorImage, closedDoor.getPosition());
                    world.addObject(openDoor);
                }
            }
        }
        if (blocked) {
            player.move(-dx, -dy);
        }
    }

    /**
     * Реализация прыжка.
     */
    private void playerJump() {
        player.move(0, 1);
        ArrayList<GameObject> collisions = world.getCollisions(player);
        player.move(0, -1);
        if (!collisions.isEmpty()) {
            player.setDeltaY(PLAYER_JUMP_FORCE);
        }
    }

    @Override
    public void start(Stage stage) {

        Image image = Resources.getInstance().getImage("Kenney_tiny_dungeon");
        PixelReader reader = image.getPixelReader();
        WritableImage newImage = new WritableImage(reader, 0, 68, 16, 16);

        WorldLoader worldLoader = new WorldLoader();
        try {
            this.world = worldLoader.load("./target/classes/com/example/game/assets/map.txt", newImage);
        } catch (Exception e) {
            System.out.println(e);
            System.exit(1);
        }

        this.player = world.getPlayer();


        world.drawObjects();
        //Создание скролл панели для мира
        BorderPane root1 = new BorderPane();

        ScrollPane scrollPane = new ScrollPane(world);
        root1.setCenter(scrollPane);
        //Установка границ скролл панели
        scrollPane.setPrefViewportHeight(WorldLoader.WORLD_HEIGHT / 2);
        scrollPane.setPrefViewportWidth(WorldLoader.WORLD_WIDTH / 2);
        scrollPane.setPannable(true);
        //Расположение бегунков на экране(0.5 по середине)
        //scrollPane.setVvalue(0.5);
        //scrollPane.setHvalue(0.5);

        scrollPane.setHbarPolicy(ScrollBarPolicy.AS_NEEDED);
        Group group = new Group(scrollPane);

        Scene scene = new Scene(group);

        stage.setScene(scene);
        stage.setTitle("Game");
        stage.setWidth(WorldLoader.WORLD_WIDTH);
        stage.setHeight(WorldLoader.WORLD_HEIGHT);
        stage.show();
        //Отображение сцены
        FlowPane root = new FlowPane(Orientation.HORIZONTAL, 10, 10, scrollPane);
        Scene scene1 = new Scene(root, 800, 500);
        //Вызов сцены  
        stage.setScene(scene1);
        stage.setTitle("Game");
        stage.show();
        //Изменено с scene на scene1 для того, чтобы игрок мог ходить
        scene1.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W:
                    playerJump();
                    break;
                case A:
                    playerMove(-STEP_SIZE, 0);
                    break;
                case S:
                    playerMove(0, STEP_SIZE);
                    break;
                case D:
                    playerMove(STEP_SIZE, 0);
                    break;
                case M:
                    player.setScaleFactor(2.0);
                    ArrayList<GameObject> result = world.getCollisions(player);
                    if (!result.isEmpty()) {
                        player.setScaleFactor(1.0);
                    }
                    break;
                case N:
                    player.setScaleFactor(1.0);
                    break;
                case ESCAPE:
                    stopFlag = 1;
                    break;
            }

        });

        Thread backgroundThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    System.out.println("ERROR: Поспать не дают! " + e.getMessage());
                }
                world.update();
                if (stopFlag != 0) {
                    System.out.println("Конец игры!");
                    System.exit(0);
                    break;
                }

            }
        });
        backgroundThread.start();
    }
}
