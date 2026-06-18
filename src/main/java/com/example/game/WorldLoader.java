package com.example.game;

import java.io.*;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.geometry.Dimension2D;
class WorldLoader {
        public static final int WORLD_HEIGHT = 3000;
        public static final int WORLD_WIDTH  = 3000;
        public static final int CELL_SIZE = 64;
        
	public World load(String fileName, Image bg) throws FileNotFoundException, IOException {
		World world = new World(WORLD_WIDTH, WORLD_HEIGHT, bg, 4.0);
		File f = new File(fileName);
		FileReader fr = new FileReader(f);

		Image tinyDungeon = Resources.getInstance().getImage("Kenney_tiny_dungeon");
	   	PixelReader reader = tinyDungeon.getPixelReader();
   		WritableImage hpPotionImage = new WritableImage(reader, 119, 153, 16, 16);
		WritableImage keyImage = new WritableImage(reader, 85, 136, 16, 16);
		WritableImage closedDoorImage = new WritableImage(reader, 153, 51, 16, 16);
		WritableImage openDoorImage = new WritableImage(reader, 153, 0, 16, 16);

		Image wallImage =  new WritableImage(reader, 68, 51, 16, 16);
		int symbol;
		GameObject obj;
		int y = 0;
		int x = 0;
		while ( (symbol = fr.read()) != -1 ) {
			switch (symbol) {
				case '#':
					obj = new Wall(wallImage, new Point(x * CELL_SIZE, y * CELL_SIZE)); 
        				world.addObject(obj);
        				break;
				case 'K':
					obj = new Key(keyImage, new Point(x * CELL_SIZE, y * CELL_SIZE));
					world.addObject(obj);
					break;
				case 'D':
					obj = new ClosedDoor(closedDoorImage, new Point(x * CELL_SIZE, y * CELL_SIZE));
					world.addObject(obj);
					break;
        			case 'P':
        				// Image mushroom = new Image("./tiny-creatures/Tiles/tile_0014.png");
        				Image mushroom = Resources.getInstance().getTile("tile_0014");
        				PlayerBuilder pb = new PlayerBuilder();
        				pb.setName("Лёша")
        					.setMana(40)
        					.setIntellect(100)
        					.setPosition(new Point(x * CELL_SIZE, y * CELL_SIZE))
        					.setImage(mushroom);
        					
				        Player player = pb.build();
				   	player.setScaleFactor(1.0);
				   	world.addObject(player);
				   	break;
				case 'L':
					//Добавление npc lion
					Image lionImage = Resources.getInstance().getTile("lion");
					NPC lion = new NPC(lionImage, 
							new Point(x * CELL_SIZE, y * CELL_SIZE), 
							"Lion",40);
					world.addObject(lion);
					break;
				case 'H':
					obj = new HP(hpPotionImage, new Point(x * CELL_SIZE, y * CELL_SIZE)); 
        				world.addObject(obj);
        				break;
			}
			if (symbol == '\n') {
				x = 0;
				y++;
			} else {
				x++;
			}
		}
		
		return world;
	}
}
