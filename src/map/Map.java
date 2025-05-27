package map;

import main.GamePanel;

import java.awt.*;
import java.util.Random;

public class Map {
    public Level lv;
    GamePanel gp;

    // CONTRUCTOR OF MAP CLASS
    public Map(Level lv, GamePanel gp) {
        this.lv = lv;
        this.gp = gp;
    }

    // LOAD THE TILE FOR EVERY ROOM
    public void loadMap() {

        Random random = new Random();

        // GENERATES THE MAZE
        lv.generatedLv.mazeGenerator(random);

        for(int i = 0; i < lv.generatedLv.maxDngSzY; i++) {
            for(int j = 0; j < lv.generatedLv.maxDngSzX; j++) {
                if(lv.generatedLv.board[i][j].used) {

                    String[] door = new String[4];
                    door[0] = "";
                    door[1] = "";
                    door[2] = "";
                    door[3] = "";

                    Room room = lv.generatedLv.board[i][j];

                    if (lv.generatedLv.board[i][j].upDoor)
                        door[0] = "N";
                    if (lv.generatedLv.board[i][j].leftDoor)
                        door[1] = "W";
                    if (lv.generatedLv.board[i][j].downDoor)
                        door[2] = "S";
                    if (lv.generatedLv.board[i][j].rightDoor)
                        door[3] = "E";

                    if (i == lv.generatedLv.startPos && j == lv.generatedLv.startPos) {
                        gp.tileManager.loadTileMap(i, j, lv.idLevel, 1, 0, door);
                    } else {
                        // THE ROOM IS RANDOMLY SELECTED
                        int pickRandomRoom = random.nextInt(4) + 1;
                        gp.tileManager.loadTileMap(i, j, lv.idLevel, room.roomType, pickRandomRoom, door);
                    }
                }
            }
        }
        lv.generatedLv.createRemainingRooms();
        //lv.generatedLv.display();
    }

    // MAP DRAW METHOD
    public void draw(Graphics2D g2, int RoomY, int RoomX) {

        gp.tileManager.draw(g2, lv.generatedLv.board[RoomY][RoomX]);
    }
}
