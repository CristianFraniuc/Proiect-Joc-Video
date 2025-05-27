package scripts;

import entity.Goblin;
import entity.Hellhound;
import entity.Spider;
import entity.StatueGod;
import main.GamePanel;
import map.Level;
import map.Room;
import object.BoosGate;
import object.Gate;
import object.SuperObject;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.Objects;
import java.util.Random;

public class AssetSetter {
    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void update() {

        if(gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].isCleared)
            setOpened(gp.objects);
        if(!gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].isCleared)
            setClosed(gp.objects);
    }

    public void setGatesPosition() {
        Room room = gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX];
        if(room.upDoor) {
            this.gp.objects[0].worldX = (room.roomCol / 2) * gp.tileSize;
            this.gp.objects[0].worldY = -1 * gp.tileSize;
        } else {
            this.gp.objects[0].worldX = -9999;
            this.gp.objects[0].worldY = -9999;
        }
        if(room.leftDoor) {
            this.gp.objects[1].worldX = -1 * gp.tileSize;
            this.gp.objects[1].worldY = (room.roomRow / 2) * gp.tileSize;
        } else {
            this.gp.objects[1].worldX = -9999;
            this.gp.objects[1].worldY = -9999;
        }
        if(room.downDoor) {
            this.gp.objects[2].worldX = (room.roomCol / 2) * gp.tileSize;
            this.gp.objects[2].worldY = (room.roomRow - 1) * gp.tileSize;
        } else {
            this.gp.objects[2].worldX = -9999;
            this.gp.objects[2].worldY = -9999;
        }
        if(room.rightDoor) {
            this.gp.objects[3].worldX = (room.roomCol - 1) * gp.tileSize;
            this.gp.objects[3].worldY = (room.roomRow / 2) * gp.tileSize;
        } else {
            this.gp.objects[3].worldX = -9999;
            this.gp.objects[3].worldY = -9999;
        }
    }

    public void setTreasurePosition() {

        if(gp.objects[5] != null) {
            gp.objects[5].worldX = 560;
            gp.objects[5].worldY = 226;
        }

        if(gp.objects[6] != null) {
            gp.objects[6].worldX = 640;
            gp.objects[6].worldY = 236;
        }

    }

    public void setTreasureRoom() {

        if(gp.objects[5] == null)
            gp.objects[5] = gp.treasure;
        if(gp.objects[6] == null)
            gp.objects[6] = gp.key;

    }

    public void clearTreasureRoom() {
        if(gp.objects[5] != null) {
            gp.objects[5] = null;
        }
        if(gp.objects[6] != null) {
            gp.objects[6] = null;
        }
    }

    public void setBossRoom() {
        if(gp.objects[7] == null)
            gp.objects[7] = new BoosGate(gp);
    }

    public void setBoss() {
        gp.monsters[0] = new StatueGod(gp);
        gp.monsters[0].worldX = (gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].roomCol / 2 - 4) * gp.tileSize;
        gp.monsters[0].worldY = -2 * gp.tileSize;
        gp.monsters[0].currentRoomX = 5;
        gp.monsters[0].currentRoomY = 5;
    }

    public void setBossPosition() {
        if (gp.objects[7] != null) {
            Room currentRoom = gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX];
            int worldX = 0, worldY = 0;
            if(!currentRoom.upDoor) {
                worldX = (currentRoom.roomCol / 2) * gp.tileSize;
                worldY = -gp.tileSize;
                gp.objects[7].image = gp.objects[7].F1__UP;
                gp.objects[7].F2 = gp.objects[7].F2__UP;

            }
            else if(!currentRoom.leftDoor) {
                worldX = -gp.tileSize;
                worldY = (currentRoom.roomRow / 2) * gp.tileSize;
                gp.objects[7].sizeX = 2;
                gp.objects[7].sizeY = 1;
                gp.objects[7].solidArea.width = 2 * gp.tileSize;
                gp.objects[7].solidArea.height = gp.tileSize;
                gp.objects[7].image = gp.objects[7].F1__LEFT;
                gp.objects[7].F2 = gp.objects[7].F2__LEFT;
            }
            else if(!currentRoom.downDoor) {
                worldX = (currentRoom.roomCol / 2) * gp.tileSize;
                worldY = (currentRoom.roomRow - 1) * gp.tileSize;
                gp.objects[7].image = gp.objects[7].F1__DOWN;
                gp.objects[7].F2 = gp.objects[7].F2__DOWN;
            }
            else {
                worldX = (currentRoom.roomCol - 1) * gp.tileSize;
                worldY = (currentRoom.roomRow / 2) * gp.tileSize;
                gp.objects[7].sizeX = 2;
                gp.objects[7].sizeY = 1;
                gp.objects[7].solidArea.width = 2 * gp.tileSize;
                gp.objects[7].solidArea.height = gp.tileSize;
                gp.objects[7].image = gp.objects[7].F1__RIGHT;
                gp.objects[7].F2 = gp.objects[7].F2__RIGHT;
            }
            gp.objects[7].worldX = worldX;
            gp.objects[7].worldY = worldY;
        }
    }

    public void clearBossRoom() {
        if (gp.objects[7] != null) {
            gp.objects[7] = null;
        }
    }



    public void setGates() {
        gp.objects[0] = new Gate(gp, "W");
        gp.objects[1] = new Gate(gp, "A");
        gp.objects[2] = new Gate(gp, "S");
        gp.objects[3] = new Gate(gp, "D");
        setClosed(gp.objects);
    }

    public void setClosed(SuperObject[] obj) {
        for(int i = 0; i < 4; i++) {
            obj[i].collision = true;
            try {
                obj[i].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Objects/Gate(Close)__%s.png", obj[i].direction))));
            } catch (IOException e) {
                e.notify();
            }
        }
    }

    public void setOpened(SuperObject[] obj) {
        for(int i = 0; i < 4; i++) {
            obj[i].collision = false;
            try {
                obj[i].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Objects/Gate(Open)__%s.png", obj[i].direction))));
            } catch (IOException e) {
                e.notify();
            }
        }
    }

    public void setMonster(int monsterIndex, String monsterName, int monsterX, int monsterY, int roomX, int roomY){
        switch (monsterName) {
            case "Goblin":
                gp.monsters[monsterIndex] = new Goblin(gp);
                break;
            case "Hellhound":
                gp.monsters[monsterIndex] = new Hellhound(gp);
                break;
            case "Spider":
                gp.monsters[monsterIndex] = new Spider(gp);
                break;
        }
        gp.monsters[monsterIndex].worldX = monsterX;
        gp.monsters[monsterIndex].worldY = monsterY;
        gp.monsters[monsterIndex].currentRoomX = roomX;
        gp.monsters[monsterIndex].currentRoomY = roomY;
    }
    public void clearMonster() {
        for (int i = 0; i < gp.monsters.length; i++) {
            if (gp.monsters[i] != null) {
                gp.monsters[i] = null;
            }
        }
    }
    public void setMonsterRoom() {

        int startRow = gp.player.worldY / gp.tileSize;
        int startCol = gp.player.worldX / gp.tileSize;
        Level level = gp.currentLevel;
        Room room = level.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX];

        int monsterNumber = 0;
        int monsterType;
        Random rand = new Random();

        int[][] copyMapTileNum = new int[room.mapTileNum.length - 1][room.mapTileNum[0].length - 1];
        for(int i = 0; i < copyMapTileNum.length; i++) {
            for (int j = 0; j < copyMapTileNum[0].length; j++)
                if(i == 0 || j == 0 || i == copyMapTileNum.length - 1 || j == copyMapTileNum[0].length - 1)
                    copyMapTileNum[i][j] = 1;
                else copyMapTileNum[i][j] = room.mapTileNum[i][j];
        }

        int[][] dist = MatrixDistanceMap.computeDistances(copyMapTileNum, startRow, startCol);
//        for(int i = 0; i < dist.length; i++) {
//            for(int j = 0; j < dist[0].length; j++) {
//                System.out.print(dist[i][j] + " ");
//            }
//            System.out.println();
//        }


        switch (room.roomType) {
            case 1:
                monsterNumber = rand.nextInt(1, 4);
                break;
            case 2:
                monsterNumber = rand.nextInt(3,6);
                break;
            case 3:
                monsterNumber = rand.nextInt(5,8);
                break;
            case 4:
                monsterNumber = rand.nextInt(6,11);
                break;
        }

//        System.out.println(monsterNumber);
        int[] distances = MatrixDistanceMap.computeMidMaxDistance(dist);

        for(int i = 0; i < monsterNumber; i++) {

            int[] poz = MatrixDistanceMap.retrieveAverageRandomDistance(dist, distances[0], distances[1]);
            int row = poz[0];
            int col = poz[1];
            System.out.println(row + " | " + col);
            int worldY = row * gp.tileSize;
            int worldX = col * gp.tileSize;
            System.out.println(worldY + " | " + worldX  );

            switch (level.idLevel) {
                case 1:
                    setMonster(i, "Spider", worldX, worldY, room.pozX, room.pozY);
                    break;
                case 2:
                    monsterType = rand.nextInt(1,3);
                    switch (monsterType) {
                        case 1:
                            setMonster(i, "Spider", worldX, worldY, room.pozX, room.pozY);
                            break;
                        case 2:
                            setMonster(i, "Goblin", worldX, worldY, room.pozX, room.pozY);
                            break;
                    }
                    break;
                case 3:
                    monsterType = rand.nextInt(1,4);
                    switch (monsterType) {
                        case 1:
                            setMonster(i, "Spider", worldX, worldY, room.pozX, room.pozY);
                            break;
                        case 2:
                            setMonster(i, "Goblin", worldX, worldY, room.pozX, room.pozY);
                            break;
                        case 3:
                            setMonster(i, "Hellhound", worldX, worldY, room.pozX, room.pozY);
                            break;
                    }
                    break;
            }

        }
    }
}
