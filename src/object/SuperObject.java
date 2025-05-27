package object;

import main.GamePanel;
import map.Room;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class SuperObject {

    GamePanel gp;
    public BufferedImage image;
    public BufferedImage F1, F2;
    public BufferedImage F1__UP, F1__DOWN, F1__LEFT, F1__RIGHT;
    public BufferedImage F2__UP, F2__DOWN, F2__LEFT, F2__RIGHT;
    public String name;
    public boolean collision;
    public int worldY, worldX;
    public double sizeX, sizeY;
    public Rectangle solidArea = new Rectangle(0, 0, 64, 64);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public String direction;

    public void draw(Graphics2D g2, GamePanel gp){

        Room room = gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX];

        int centerX = gp.player.worldX + gp.player.solidArea.x + gp.player.solidArea.width / 2;
        int centerY = gp.player.worldY + gp.player.solidArea.y + gp.player.solidArea.height / 2;

        int roomX = room.roomCol * gp.tileSize;
        int roomY = room.roomRow * gp.tileSize;

        int offsetX = 10 * gp.tileSize - gp.tileSize / 2;
        int offsetY = 5 * gp.tileSize - gp.tileSize / 2;

        int screenX = this.worldX - gp.player.worldX + gp.player.screenX;
        int screenY = this.worldY - gp.player.worldY + gp.player.screenY - gp.tileSize;

        if(centerY > offsetY && centerX > offsetX && centerY < roomY - offsetY && centerX < roomX - offsetX) {
            g2.drawImage(image, screenX, screenY, (int) (sizeX * gp.tileSize), (int) (sizeY * gp.tileSize), null);

        }
        else {
            int drawX = 0, drawY = 0;
            if(centerY <= offsetY && centerX <= offsetX) {
                drawX = this.worldX + 2 * gp.tileSize;
                drawY = this.worldY + 2 * gp.tileSize;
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
            g2.drawImage(image, drawX, drawY, (int) (sizeX * gp.tileSize), (int) (sizeY * gp.tileSize), null);
        }
    }
}
