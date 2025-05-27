package entity;

import main.GamePanel;
import map.Room;
import scripts.MatrixDistanceMap;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Monster extends Entity{

    BufferedImage F1, F2;

    int counter = 0;
    int moveX = 0;
    int moveY = 0;
    public int giveScore = 0;
    GamePanel gp;
    public Monster(GamePanel gp) {
        direction = "down";
        this.gp = gp;
    }

    public void getImage(String monsterName) {
        try{
            up__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_W__F1.png", monsterName, monsterName))));
            up__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_W__F2.png", monsterName, monsterName))));
            down__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_S__F1.png", monsterName, monsterName))));
            down__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_S__F2.png", monsterName, monsterName))));
            left__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_A__F1.png", monsterName, monsterName))));
            left__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_A__F2.png", monsterName, monsterName))));
            right__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_D__F1.png", monsterName, monsterName))));
            right__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(String.format("/Textures/%s/%s_D__F2.png", monsterName, monsterName))));
        }catch (IOException e){
            e.notify();
        }
    }

    public void setAction() {

        int monsterCol = (this.worldX + this.solidArea.x + this.solidArea.width / 2) / gp.tileSize;
        int monsterRow = (this.worldY + this.solidArea.y + this.solidArea.height / 2) / gp.tileSize;

        int playerCol = (gp.player.worldX + gp.player.solidArea.x + gp.player.solidArea.width / 2) / gp.tileSize;
        int playerRow = (gp.player.worldY + gp.player.solidArea.y + gp.player.solidArea.height / 2) / gp.tileSize;

        switch (direction) {
            case "up":
                monsterCol = (this.worldX + this.solidArea.x + this.solidArea.width / 2) / gp.tileSize;
                monsterRow = (this.worldY + this.solidArea.y + this.solidArea.height + 10) / gp.tileSize;
                break;
            case "down":
                monsterCol = (this.worldX + this.solidArea.x + this.solidArea.width / 2) / gp.tileSize;
                monsterRow = (this.worldY + this.solidArea.y - 10) / gp.tileSize;
                break;
            case "left":
                monsterCol = (this.worldX + this.solidArea.x + this.solidArea.width + 10) / gp.tileSize;
                monsterRow = (this.worldY + this.solidArea.y + this.solidArea.height / 2) / gp.tileSize;
                break;
            case "right":
                monsterCol = (this.worldX + this.solidArea.x - 10) / gp.tileSize;
                monsterRow = (this.worldY + this.solidArea.y + this.solidArea.height / 2) / gp.tileSize;
                break;
        }

        int[][] entireMap = gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].mapTileNum;
        int[][] map = new int[entireMap.length - 1][entireMap[0].length - 1];
        for(int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if(i == 0 || j == 0 || i == map.length - 1 || j == map[0].length - 1)
                    map[i][j] = 1;
                else map[i][j] = entireMap[i][j];
            }
        }

        int[][] dist = MatrixDistanceMap.computeDistances(map, monsterRow, monsterCol);


        int[] dir = MatrixDistanceMap.computeFastestPath(dist, playerRow, playerCol);


        if(dir[0] == -1 && dir[1] == 0) {
            direction = "up";
        }
        else if(dir[0] == 1 && dir[1] == 0) {
            direction = "down";
        }
        else if(dir[0] == 0 && dir[1] == -1) {
            direction = "left";
        }
        else if(dir[0] == 0 && dir[1] == 1) {
            direction = "right";
        }

        counter++;
        if(counter >= 240) {
            System.out.print(dir[0] + " | " + dir[1]);
            System.out.println();
            System.out.println();
            System.out.println();
            counter = 0;
        }

//        int monsterCenterX = this.worldX + this.sizeY / 2;
//        int monsterCenterY = this.worldY + this.sizeY / 2;
//
//        int playerCenterX = gp.player.worldX + gp.player.sizeY / 2;
//        int playerCenterY = gp.player.worldY + gp.player.sizeY / 2;
//
//        int deltaX = playerCenterX - monsterCenterX;
//        int deltaY = playerCenterY - monsterCenterY;
//
//        // Setăm moveX
//        if (deltaX > 0) moveX = 1;
//        else if (deltaX < 0) moveX = -1;
//        else moveX = 0;
//
//        // Setăm moveY
//        if (deltaY > 0) moveY = 1;
//        else if (deltaY < 0) moveY = -1;
//        else moveY = 0;
//
//        // Setăm direction pentru animație
//        if (moveX == 1 && moveY == -1) direction = "up-right";
//        else if (moveX == 1 && moveY == 1) direction = "down-right";
//        else if (moveX == -1 && moveY == -1) direction = "up-left";
//        else if (moveX == -1 && moveY == 1) direction = "down-left";
//        if (moveX == 0 && moveY == -1) direction = "up";
//        else if (moveX == 0 && moveY == 1) direction = "down";
//        else if (moveX == 1 && moveY == 0) direction = "right";
//        else if (moveX == -1 && moveY == 0) direction = "left";
//        else direction = "down"; // default
    }

    public void update() {

//        int distanceX = Math.abs((this.worldX + sizeY / 2) - (gp.player.worldX + gp.player.sizeY / 2));
//        int distanceY = Math.abs((this.worldY + sizeY / 2) - (gp.player.worldY + gp.player.sizeY / 2));
//        int threshold = gp.tileSize / 2;
//
//        if (distanceX < threshold && distanceY < threshold) {
//            // Monstrul e aproape, nu se mai mișcă
//            return;
//        }

        setAction();
        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        gp.cChecker.checkPlayer(this, gp.player);
        if (!collisionOn) {
            switch (direction) {
                case "up":
                    worldY -= speed;
                    break;
                case "down":
                    worldY += speed;
                    break;
                case "left":
                    worldX -= speed;
                    break;
                case "right":
                    worldX += speed;
                    break;
            }
        }

        updateInvicibleStatus();

        // CHANGE FRAME OF PLAYER MOVEMENT
        movementSpriteCounter++;
        if (movementSpriteCounter > 12) {
            if (movementSpriteNumber == 1)
                movementSpriteNumber = 2;
            else if (movementSpriteNumber == 2)
                movementSpriteNumber = 1;
            movementSpriteCounter = 0;
        }
    }

    public void updateInvicibleStatus() {
        if(invincible) {
            invicibleCounter++;
            if(invicibleCounter > 30) {
                invincible = false;
                invicibleCounter = 0;
            }
        }
    }

    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        switch (direction) {
            case "up":
                if(this instanceof Hellhound) {
                    sizeX = gp.tileSize;
                    sizeY = gp.tileSize + gp.tileSize / 2;
                }
                if (movementSpriteNumber == 1)
                    image = up__F1;
                if (movementSpriteNumber == 2)
                    image = up__F2;
                break;
            case "down":
                if(this instanceof Hellhound) {
                    sizeX = gp.tileSize;
                    sizeY = gp.tileSize + gp.tileSize / 2;
                }
                if (movementSpriteNumber == 1)
                    image = down__F1;
                if (movementSpriteNumber == 2)
                    image = down__F2;
                break;
            case "left":
                if (movementSpriteNumber == 1)
                    image = left__F1;
                if (movementSpriteNumber == 2)
                    image = left__F2;
                break;
            case "right":
                if (movementSpriteNumber == 1)
                    image = right__F1;
                if (movementSpriteNumber == 2)
                    image = right__F2;
                break;
        }


        Room room = gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX];

        int centerX = gp.player.worldX + gp.player.solidArea.x + gp.player.solidArea.width / 2;
        int centerY = gp.player.worldY + gp.player.solidArea.y + gp.player.solidArea.height / 2;

        int roomX = room.roomCol * gp.tileSize;
        int roomY = room.roomRow * gp.tileSize;

        int offsetX = 10 * gp.tileSize - gp.tileSize / 2;
        int offsetY = 5 * gp.tileSize - gp.tileSize / 2;

        int screenX = this.worldX - gp.player.worldX + gp.player.screenX;
        int screenY = this.worldY - gp.player.worldY + gp.player.screenY - gp.tileSize;

        if (centerY > offsetY && centerX > offsetX && centerY < roomY - offsetY && centerX < roomX - offsetX) {
            drawX = screenX;
            drawY = screenY;
        } else {
            if (centerY <= offsetY && centerX <= offsetX) {
                drawX = this.worldX + 2 * gp.tileSize;
                drawY = this.worldY + 2 * gp.tileSize;
            } else if (centerX <= offsetX && centerY >= roomY - offsetY) {
                drawX = worldX + 2 * gp.tileSize;
                drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
            } else if (centerX >= roomX - offsetX && centerY >= roomY - offsetY) {
                drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
            } else if (centerX >= roomX - offsetX && centerY <= offsetY) {
                drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                drawY = worldY + 2 * gp.tileSize;
            } else {
                if (centerY <= offsetY) {

                    drawX = screenX;
                    drawY = worldY + 2 * gp.tileSize;
                } else if (centerX <= offsetX) {

                    drawX = worldX + 2 * gp.tileSize;
                    drawY = screenY;
                } else if (centerY >= roomY - offsetY) {

                    drawX = screenX;
                    drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
                } else if (centerX >= roomX - offsetX) {

                    drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                    drawY = screenY;
                }
            }
        }

        int width = sizeX;
        int height = 10;

        double percentageLife = (double) currentLife / maxLife;

        // HealtFillBackground
        g2.setColor(Color.BLACK);
        g2.fillRect(drawX, drawY-20, width, height);

        // Health fill
        g2.setColor(Color.RED);
        g2.fillRect(drawX, drawY-20, (int)(width * percentageLife), height);

        if (this.isAttacking && this.direction.equals("left")) {
            drawX -= 12;
        }
        if(invincible) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        }

        g2.drawImage(image, drawX, drawY, sizeX, sizeY, null);
//        g2.setColor(Color.RED);
        g2.drawRect(drawX + solidArea.x, drawY + solidArea.y, solidArea.width, solidArea.height);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

}
