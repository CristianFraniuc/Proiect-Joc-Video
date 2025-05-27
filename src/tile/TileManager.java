package tile;

import main.GamePanel;
import map.Level;
import map.Room;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

public class TileManager {
    GamePanel gp;
    public Level lv;

    // CONTAINS ALL THE TILES THAT ARE USED
    public Tile[] tile;

    // CONSTRUCTOR
    public TileManager(GamePanel gp, Level lv) {
        this.gp = gp;
        this.lv = lv;
        tile = new Tile[14];
        getTileImage(this.lv.idLevel);
    }

    // METHOD THAT GETS THE TILES IMAGES AND SET THE APPROPRIATE COLLISION FLAG
    public void getTileImage(int levelID){
        try{
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Filler_Tile.png", levelID))));
            tile[1] = new Tile();
            tile[1].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Obstacle_Tile.png", levelID))));
            if(levelID == 1)
                tile[1].collision = true;
            else tile[1].collision = false;
            tile[2] = new Tile();
            tile[2].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Side_Tile__V1.png", levelID))));
            tile[2].collision = true;
            tile[3] = new Tile();
            tile[3].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Side_Tile__V2.png", levelID))));
            tile[3].collision = true;
            tile[4] = new Tile();
            tile[4].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Side_Tile__V3.png", levelID))));
            tile[4].collision = true;
            tile[5] = new Tile();
            tile[5].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Side_Tile__V4.png", levelID))));
            tile[5].collision = true;
            tile[6] = new Tile();
            tile[6].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Corner_Tile__V1.png", levelID))));
            tile[6].collision = true;
            tile[7] = new Tile();
            tile[7].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Corner_Tile__V2.png", levelID))));
            tile[7].collision = true;
            tile[8] = new Tile();
            tile[8].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Corner_Tile__V3.png", levelID))));
            tile[8].collision = true;
            tile[9] = new Tile();
            tile[9].image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Tiles/Level%d/Corner_Tile__V4.png", levelID))));
            tile[9].collision = true;


        }catch (IOException e) {
            e.notify();
        }
    }

    // LOAD THE TILES FOR ONE SPECIFIED ROOM
    public void loadTileMap(int roomY, int roomX, int pickLevel, int pickTypeRoom, int pickRoom, String[] door){
        try{
            Room room = lv.generatedLv.board[roomY][roomX];

            // PARSING THE TILE MATRIX TEXT FILE OF SPECIFIED TYPE OF ROOM
            InputStream is = getClass().getResourceAsStream(String.format("/Maps/Level%d/%dUnitRoom/Room__%s%s%s%s__%d.txt", pickLevel, pickTypeRoom, door[0], door[1], door[2], door[3], pickRoom));
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;
            int maxRoomCol = room.roomCol;
            int maxRoomRow = room.roomRow;

            while(col < maxRoomCol && row < maxRoomRow) {
                String line = br.readLine();
                //System.out.println(line);
                String[] numbers = line.split(" ");

                while(col < maxRoomCol){
                    int num = Integer.parseInt(numbers[col]);
                    lv.generatedLv.board[roomY][roomX].mapTileNum[row][col] = num;
                    col++;
                }

                if(col == maxRoomCol){
                    col = 0;
                    row++;
                }
            }
            br.close();
        }catch (IOException e){
            e.notify();
        }
    }
    public void loadBossMap() {
        try{

            // PARSING THE TILE MATRIX TEXT FILE OF SPECIFIED TYPE OF ROOM
            InputStream is = getClass().getResourceAsStream("/Maps/BossRoom/BossRoomMap.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;
            int maxRoomCol = gp.bossRoom.roomCol;
            int maxRoomRow = gp.bossRoom.roomRow;

            while(col < maxRoomCol && row < maxRoomRow) {
                String line = br.readLine();
                //System.out.println(line);
                String[] numbers = line.split(" ");

                while(col < maxRoomCol){
                    int num = Integer.parseInt(numbers[col]);
                    gp.bossRoom.mapTileNum[row][col] = num;
                    col++;
                }

                if(col == maxRoomCol){
                    col = 0;
                    row++;
                }
            }
            br.close();
        }catch (IOException e){
            e.notify();
        }
    }

    public void draw(Graphics2D g2, Room room){

        int worldCol = 0;
        int worldRow = 0;
//        double currentTime = (System.nanoTime() - gp.currentTime) / Math.pow(10,9);
//        if((int)currentTime % 7 == 0)
//        {System.out.println("Room display from drawNonStatic:");
//        room.display();}
        while(worldCol < room.roomCol && worldRow < room.roomRow){

            int tileNum = room.mapTileNum[worldRow][worldCol];

            int centerX = gp.player.worldX + gp.player.solidArea.x + gp.player.solidArea.width / 2;
            int centerY = gp.player.worldY + gp.player.solidArea.y + gp.player.solidArea.height / 2;

            int roomX = room.roomCol * gp.tileSize;
            int roomY = room.roomRow * gp.tileSize;

            int offsetX = 10 * gp.tileSize - gp.tileSize / 2;
            int offsetY = 5 * gp.tileSize - gp.tileSize / 2;

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY - gp.tileSize;
//        System.out.println("CenterX = " + centerX + " | " + "CenterY = " + centerY);
//        System.out.println("RoomX = " + roomX + " | " + "RoomY = " + roomY);

            if(centerY > offsetY && centerX > offsetX && centerY < roomY - offsetY && centerX < roomX - offsetX) {
                g2.drawImage(tile[tileNum].image, screenX, screenY, gp.tileSize, gp.tileSize, null);
            }
            else {
                int drawX = 0, drawY = 0;
                if(centerY <= offsetY && centerX <= offsetX) {
                    drawX = worldX + 2 * gp.tileSize;
                    drawY = worldY + 2 * gp.tileSize;
                }
                else if(centerX <= offsetX && centerY >= roomY - offsetY) {
                    drawX = worldX + 2 * gp.tileSize;
                    drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
                }
                else if(centerX >= roomX - offsetX && centerY >= roomY - offsetY) {
                    drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                    drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
                }
                else if(centerX >= roomX - offsetX && centerY <= offsetY) {
                    drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                    drawY = worldY + 2 * gp.tileSize;
                }
                else {
                    if (centerY <= offsetY) {

                        drawX = screenX;
                        drawY = worldY + 2 * gp.tileSize;
                    }
                    else if (centerX <= offsetX) {

                        drawX = worldX + 2 * gp.tileSize;
                        drawY = screenY;
                    }
                    else if (centerY >= roomY - offsetY) {

                        drawX = screenX;
                        drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
                    }
                    else if (centerX >= roomX - offsetX) {

                        drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                        drawY = screenY;
                    }
                }
                g2.drawImage(tile[tileNum].image, drawX, drawY, gp.tileSize, gp.tileSize, null);
            }
            worldCol++;
            if(worldCol == room.roomCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
