package entity;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Projectile extends Monster{
    GamePanel gp;

    public int speed;
    public int fireCount = 0;
    BufferedImage image;

    public Projectile(int x, int y, GamePanel gp) {
        super(gp);
        this.worldX = x;
        this.worldY = y;
        this.sizeX = 128;
        this.sizeY = 128;
        solidArea.width = sizeX;
        solidArea.height = sizeY;
        this.speed = 35; // move downward by 5 units per update
        this.gp = gp;
        direction = "down";
        movementSpriteNumber = 1;
        getImage();
    }

    public void getImage() {
        try {
            image = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/StatueGod/FireProjectile.png")));
            up__F1 = image;
            up__F2 = image;
            down__F1 = image;
            down__F2 = image;
            left__F1 = image;
            left__F2 = image;
            right__F1 = image;
            right__F2 = image;
        }catch (IOException e) {
            e.notify();
        }
    }


    public void update() {
        fireCount++;
        if(fireCount >= 10) {
            worldY += speed; // move down
            fireCount = 0;
        }
        collisionOn = false;
        gp.cChecker.checkPlayer(this, gp.player);
        if(collisionOn) {
            if(!gp.player.invincible) {
                gp.player.currentLife -= gp.monsters[0].damage;
                gp.player.invincible = true;
            }
        }
    }

    public boolean isOffScreen() {
        return worldY > gp.currentLevel.generatedLv.board[gp.player.currentRoomY][gp.player.currentRoomX].roomRow;
    }

    public void draw(Graphics2D g2) {
        super.draw(g2);
    }
}
