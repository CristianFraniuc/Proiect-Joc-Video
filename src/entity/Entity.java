package entity;

import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity {

    GamePanel gp;
    // ENTITY POSITION
    public int worldX, worldY;

    public int sizeX;
    public int sizeY;

    public int drawX = 0;
    public int drawY = 0;

    // ENTITY COLLISION RECTANGLE
    public Rectangle solidArea = new Rectangle(0, 0, 64, 64);
    public Rectangle attackingArea = new Rectangle(0, 0, 0, 0);
    public int solidAreaDefaultX;
    public int solidAreaDefaultY;

    // ENTITY SPEED
    public int defaultSpeed;
    public int speed;

    // ENTITY ROOM POSITION
    public int currentRoomY = 5;
    public int currentRoomX = 5;

    // ENTITY IMAGES FRAME
    public BufferedImage up__F1, up__F2, up__F3, up__F4, up__F5, up__F6;
    public BufferedImage down__F1, down__F2, down__F3, down__F4, down__F5, down__F6;
    public BufferedImage left__F1, left__F2, left__F3, left__F4, left__F5, left__F6;
    public BufferedImage right__F1, right__F2, right__F3, right__F4, right__F5, right__F6;
    // ENTITY POINTING DIRECTION
    public String direction;

    // ENTITY NUMBER + COUNTER OF SPRITE FRAMES
    public int movementSpriteCounter = 0;
    public int movementSpriteNumber = 1;

    public int attackSpriteCounter = 0;

    // STATS
    public int maxLife;
    public int currentLife;
    public int damage;

    // ENTITY COLLISION CHECKER
    public boolean collisionOn = false;
    public boolean isAttacking = false;

    public boolean invincible = false;
    int invicibleCounter = 0;

    public int actionLockCounter = 0;

    public BufferedImage image;

}
