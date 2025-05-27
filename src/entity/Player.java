package entity;

import main.GamePanel;
import main.KeyHandler;
import map.Room;
import object.HealthPotion;
import object.MovementPotion;
import object.SuperObject;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Player extends Entity {
    GamePanel gp;
    KeyHandler keyH;

    public int screenX;
    public int screenY;

    final int dashSpeed = 45;
    public double dashTime = 0;
    public final int dashCooldown = 3;
    public long lastDashTime = 0;
    public final long dashCooldown_ms = 3000; // 3 secunde în milisecunde

    public boolean isDashOnCooldown() {
        return System.currentTimeMillis() - lastDashTime < dashCooldown_ms;
    }

    public boolean isParrying = false;

    public boolean isChangingRoom = false;

    public boolean hasKey = false;

    public boolean slowed = false;


    public int parrySpriteCounter = 0;

    public ArrayList<SuperObject> inventory = new ArrayList<>();
    public final int inventorySize = 20;
    public Player(GamePanel gp, KeyHandler keyH)
    {
        this.gp = gp;
        this.keyH = keyH;

        getPlayerImage();
        setDefaultValues();
        // Rectangle for checking collisions
    }

    // Setare pozitie jucator + viteza
    public void setDefaultValues(){

        worldX = gp.tileSize * 9;
        worldY = gp.tileSize * 3;

        screenY = gp.screenHeight / 2 - gp.tileSize / 2 ;
        screenX = gp.screenWidth / 2 - gp.tileSize / 2;

        sizeX = gp.tileSize + 24;
        sizeY = 2 * gp.tileSize - 32;

        solidArea.x = 34;
        solidArea.y = 80;
        solidArea.width = 20;
        solidArea.height = 20;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        attackingArea.width = gp.tileSize;
        attackingArea.height = 2 * gp.tileSize - 24;

        maxLife = 100;
        currentLife = maxLife;
        damage = 10;
        speed = 6;
        defaultSpeed = speed;

        direction = "default";
        image = down__F1;

    }

    public void addItemSlot(SuperObject obj) {
        inventory.add(obj);

    }

    public void useSelectedItem() {
        System.out.println("Using item " + gp.ui.itemSlot);
        if(inventory.size() >= gp.ui.itemSlot + 1) {
            SuperObject obj = inventory.get(gp.ui.itemSlot);
            switch (obj.name) {
                case "Health_Potion":
                    if(currentLife < maxLife)
                        currentLife += 10;
                    inventory.remove(gp.ui.itemSlot);
                    break;
                case "Movement_Potion":
                    speed += 1;
                    inventory.remove(gp.ui.itemSlot);
                    break;
            }
        }
    }

    public void getPlayerImage(){
        try{
            up__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F1.png")));
            up__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F2.png")));
            up__F3 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F3.png")));
            up__F4 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F4.png")));
            up__F5 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F5.png")));
            up__F6 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_W__F6.png")));
            down__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F1.png")));
            down__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F2.png")));
            down__F3 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F3.png")));
            down__F4 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F4.png")));
            down__F5 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F5.png")));
            down__F6 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_S__F6.png")));
            left__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F1.png")));
            left__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F2.png")));
            left__F3 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F3.png")));
            left__F4 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F4.png")));
            left__F5 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F5.png")));
            left__F6 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_A__F6.png")));
            right__F1 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F1.png")));
            right__F2 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F2.png")));
            right__F3 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F3.png")));
            right__F4 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F4.png")));
            right__F5 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F5.png")));
            right__F6 = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Textures/Jin/Jin_D__F6.png")));
        } catch (IOException e){
            e.notify();
        }
    }

    public void update(){


//        System.out.println(worldX + "|" + worldY)
        // KEY PRESSED --> PLAYER DIRECTION
        double currentTime = (System.nanoTime() - gp.startTime) / Math.pow(10,9);

        if(keyH.K_Pressed) {
            isParrying = true;
        }
        if(keyH.J_Pressed) {
            isAttacking = true;
        }
        if(keyH.SHIFT_Pressed) {
            gp.ui.itemSlot = (gp.ui.itemSlot + 1) % 4;
            keyH.SHIFT_Pressed = false;
        }
        if(keyH.Q_Pressed) {
            useSelectedItem();
//            if(inventory.size() >= gp.ui.itemSlot + 1)
//                inventory.remove(gp.ui.itemSlot);
            keyH.Q_Pressed = false;
        }

        updateDash(currentTime);

        //CHECK TILE COLLISION
        collisionOn = false;
        gp.cChecker.checkTile(this);

        interactGround();

        int objIndex = gp.cChecker.checkObject(this, true);
        interactObject(objIndex);

        int monsterIndex = gp.cChecker.checkEntity(this, gp.monsters);
        contactMonster(monsterIndex);

        if(keyH.W_Pressed || keyH.S_Pressed || keyH.D_Pressed || keyH.A_Pressed)
        {
            updateMovement();
            updateMovementSprite();
        }

        if(isParrying) {
            updateParry();
            updateParrySprite();
        }
        else if(isAttacking) {
            updateAttacking();
            updateAttackingSprite();
        }

        if(currentLife <= 0) {
            gp.gameState = gp.titleState;
        }

        if(slowed) {
            speed = defaultSpeed;
            slowed = false;
        }

        if (currentTime <= dashTime - 2.75 && currentTime >= dashTime - 2.95)
        {
            speed = defaultSpeed;
        }
        updateInvicibleStatus();
        //System.out.printf("WorldRow = %d | WorldCol = %d\n\n", worldY / gp.tileSize, worldX / gp.tileSize);
        checkRoomTransition();

    }

    public void interactGround() {

        int entityLeftWorldX = worldX + solidArea.x;
        int entityRightWorldX = worldX + solidArea.x + solidArea.width;
        int entityTopWorldY = worldY + solidArea.y;
        int entityBottomWorldY = worldY + solidArea.y + solidArea.height;

        // DETERMINES ROW AND COLUMN FOR COLLSION RECTANGLE
        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        int tile_TopLeft = gp.currentLevel.generatedLv.board[currentRoomY][currentRoomX].mapTileNum[entityTopRow][entityLeftCol];
        int tile_BotLeft = gp.currentLevel.generatedLv.board[currentRoomY][currentRoomX].mapTileNum[entityBottomRow][entityLeftCol];
        int tile_BotRight = gp.currentLevel.generatedLv.board[currentRoomY][currentRoomX].mapTileNum[entityBottomRow][entityRightCol];
        int tile_TopRight = gp.currentLevel.generatedLv.board[currentRoomY][currentRoomX].mapTileNum[entityTopRow][entityRightCol];

        if(tile_TopLeft == 1 || tile_BotLeft == 1 | tile_BotRight == 1 || tile_TopRight == 1) {
            switch (gp.currentLevel.idLevel) {
                case 2:
                    speed = 3;
                    slowed = true;
                    break;
                case 3:
                    if(!invincible) {
                        currentLife -= 10;
                        invincible = true;
                    }
                    break;
            }
        }
    }

    public void interactObject(int index) {
        if(index != 999) {
            switch (gp.objects[index].name) {
                case "Key":
                    addItemSlot(gp.objects[index]);
                    hasKey = true;
                    gp.objects[index] = null;
                    gp.key.taken = true;
                    break;
                case "Chest":
                    if(gp.keyH.E_Pressed && !gp.treasure.opened) {
                        Random random = new Random();
                        int potionType = random.nextInt(2);
                        SuperObject potion = null;
                        switch (potionType) {
                            case 0:
                                potion = new HealthPotion(gp);
                                break;
                            case 1:
                                potion = new MovementPotion(gp);
                        }
                        addItemSlot(potion);
                        gp.treasure.image = gp.treasure.F2;
                        gp.treasure.opened = true;
                        gp.keyH.E_Pressed = false;
                    }
                    break;
                case "BossGate":
                    if(gp.keyH.E_Pressed && hasKey && inventory.size() >= gp.ui.itemSlot + 1) {
                        gp.objects[index].image = gp.objects[index].F2;
                        gp.objects[index].collision = false;
                        inventory.remove(gp.ui.itemSlot);
                        gp.changeLevel();
                        gp.keyH.E_Pressed = false;
                    }
                    break;
            }
        }
    }

    private void updateDash(double currentTime) {

        if (keyH.SPACE_Pressed && currentTime >= dashTime) {
            Dash();
            gp.playSE(4);
            dashTime = currentTime + dashCooldown;
            lastDashTime = System.currentTimeMillis();
        }
    }

    private void updateMovement() {

        if(keyH.W_Pressed) {
            direction = "up";
        }
        if(keyH.S_Pressed) {
            direction = "down";
        }
        if(keyH.A_Pressed) {
            direction = "left";
        }
        if(keyH.D_Pressed) {
            direction = "right";
        }
        if(!collisionOn){
            if(keyH.W_Pressed && keyH.A_Pressed) {

                worldY += (int)(0.21 * speed);
                worldX += (int)(0.21 * speed);
            }
            if(keyH.A_Pressed && keyH.S_Pressed) {

                worldX += (int)(0.21 * speed);
                worldY -= (int)(0.21 * speed);
            }
            if(keyH.S_Pressed && keyH.D_Pressed) {

                worldY -= (int)(0.21 * speed);
                worldX -= (int)(0.21 * speed);
            }
            if(keyH.D_Pressed && keyH.W_Pressed) {

                worldX -= (int)(0.21 * speed);
                worldY += (int)(0.21 * speed);
            }
            if(keyH.W_Pressed) {
                worldY -= speed;
            }
            if(keyH.S_Pressed) {
                worldY += speed;
            }
            if(keyH.A_Pressed) {
                worldX -= speed;
            }
            if(keyH.D_Pressed) {
                worldX += speed;
            }
        }
    }

    private void updateMovementSprite() {
        // CHANGE FRAME OF PLAYER MOVEMENT

        movementSpriteCounter++;
        if(movementSpriteCounter % 12 == 0)
        {
            if(movementSpriteNumber == 1)
                movementSpriteNumber = 2;
            else if(movementSpriteNumber == 2)
                movementSpriteNumber = 1;

            if(movementSpriteCounter > 640)
                movementSpriteCounter = 0;
        }
    }

    private void updateParry() {
        invincible = true;
    }

    private void updateParrySprite() {

        parrySpriteCounter++;
        if(parrySpriteCounter > 25){
            parrySpriteCounter = 0;
            isParrying = false;
            gp.playSE(8);
        }
    }

    private void updateAttacking() {


        int solidAreaWidth = solidArea.width;
        int solidAreaHeight = solidArea.height;

        switch (direction) {
            case "up":

                solidArea.y = -45;
                solidArea.x = 10;
                solidArea.height = gp.tileSize + 48;
                solidArea.width = gp.tileSize + 8;
                break;
            case "down":

                solidArea.y = +35;
                solidArea.x = 10;
                solidArea.height = gp.tileSize + 48;
                solidArea.width = gp.tileSize + 8;
                break;
            case "left":

                solidArea.y = +32;
                solidArea.x = -45;
                solidArea.height = gp.tileSize + 8;
                solidArea.width = gp.tileSize + 48;
                break;
            case "right":
                solidArea.y = +32;
                solidArea.x = +25;
                solidArea.height = gp.tileSize + 8;
                solidArea.width = gp.tileSize + 48;
                break;
        }

        int monsterIndex = gp.cChecker.checkEntity(this, gp.monsters);
        damageMonster(monsterIndex);


        solidArea.width = attackingArea.width;
        solidArea.height = attackingArea.height;


        solidArea.width = solidAreaWidth;
        solidArea.height = solidAreaHeight;
        solidArea.x = solidAreaDefaultX;
        solidArea.y = solidAreaDefaultY;
    }

    private void updateAttackingSprite() {

        attackSpriteCounter++;
        if(attackSpriteCounter == 1) {
            gp.playSE(3);
        }
        if(attackSpriteCounter > 10){
            attackSpriteCounter = 0;
            isAttacking = false;
        }
    }

    public void contactMonster(int index) {
        if(index != 999) {
            if (!invincible) {
                currentLife -= gp.monsters[index].damage;
                invincible = true;
                Random random = new Random();
                gp.playSE(random.nextInt(3) + 5);
            }
        }
    }

    public void updateInvicibleStatus() {
        if(invincible) {
            invicibleCounter++;
            if(invicibleCounter > 60) {
                invincible = false;
                invicibleCounter = 0;
            }
        }
    }

    public void damageMonster(int index) {
        if(index != 999) {
            if(!gp.monsters[index].invincible) {
                gp.monsters[index].currentLife -= this.damage;
                gp.monsters[index].invincible = true;
            }
        }
        else {
            System.out.println("MISS!!!");
        }
    }


    public void draw(Graphics2D g2){
        //g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize)

        pickFrame();

        Room room = gp.currentLevel.generatedLv.board[currentRoomY][currentRoomX];

        int centerX = this.worldX + solidArea.x + solidArea.width / 2;
        int centerY = this.worldY + solidArea.y + solidArea.height / 2;

        int roomX = room.roomCol * gp.tileSize;
        int roomY = room.roomRow * gp.tileSize;

        int offsetX = 10 * gp.tileSize - gp.tileSize / 2;
        int offsetY = 5 * gp.tileSize - gp.tileSize / 2;

//        System.out.println("CenterX = " + centerX + " | " + "CenterY = " + centerY);
//        System.out.println("RoomX = " + roomX + " | " + "RoomY = " + roomY);

        if(centerY > offsetY && centerX > offsetX && centerY < roomY - offsetY && centerX < roomX - offsetX) {
            drawX = screenX;
            drawY = screenY - gp.tileSize;
        } else {
            if (centerY <= offsetY && centerX <= offsetX) {

                drawX = worldX + 2 * gp.tileSize;
                drawY = worldY + 2 * gp.tileSize;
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
                }
                if (centerX <= offsetX) {
                    drawX = worldX + 2 * gp.tileSize;
                    drawY = screenY - gp.tileSize;
                }
                if (centerY >= roomY - offsetY) {

                    drawX = screenX;
                    drawY = worldY + 2 * gp.tileSize - (roomY - 2 * offsetY);
                }
                if (centerX >= roomX - offsetX) {

                    drawX = worldX + 2 * gp.tileSize - (roomX - 2 * offsetX);
                    drawY = screenY - gp.tileSize;
                }
            }
        }
        if(invincible) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        }
        g2.drawImage(image, drawX, drawY, sizeX, sizeY, null);
        g2.drawRect(drawX + solidArea.x, drawY + solidArea.y, solidArea.width, solidArea.height);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    private void pickFrame() {

        screenX = gp.screenWidth / 2 - gp.tileSize / 2;
        switch (direction) {
            case "up": {
                if(isParrying) {
                    if (movementSpriteNumber == 1)
                        image = up__F3;
                    if (movementSpriteNumber == 2)
                        image = up__F4;
                }
                else if(isAttacking) {
                    if (movementSpriteNumber == 1)
                        image = up__F5;
                    if (movementSpriteNumber == 2)
                        image = up__F6;
                }
                else {
                    if (movementSpriteNumber == 1)
                        image = up__F1;
                    if (movementSpriteNumber == 2)
                        image = up__F2;
                }
                break;
            }
            case "down": {
                if(isParrying) {
                    if (movementSpriteNumber == 1)
                        image = down__F3;
                    if (movementSpriteNumber == 2)
                        image = down__F4;
                }
                else if(isAttacking) {
                    if (movementSpriteNumber == 1)
                        image = down__F5;
                    if (movementSpriteNumber == 2)
                        image = down__F6;
                }
                else {
                    if (movementSpriteNumber == 1)
                        image = down__F1;
                    if (movementSpriteNumber == 2)
                        image = down__F2;
                }
                break;
            }
            case "left": {
                if(isParrying) {
                    if (movementSpriteNumber == 1)
                        image = left__F3;
                    if (movementSpriteNumber == 2)
                        image = left__F4;
                }
                else if(isAttacking) {
                    if (movementSpriteNumber == 1)
                        image = left__F5;
                    if (movementSpriteNumber == 2)
                        image = left__F6;
                }
                else {
                    if (movementSpriteNumber == 1)
                        image = left__F1;
                    if (movementSpriteNumber == 2)
                        image = left__F2;
                }
                break;
            }
            case "right": {
                if(isParrying) {
                    if (movementSpriteNumber == 1)
                        image = right__F3;
                    if (movementSpriteNumber == 2)
                        image = right__F4;
                }
                else if(isAttacking) {
                    if (movementSpriteNumber == 1)
                        image = right__F5;
                    if (movementSpriteNumber == 2)
                        image = right__F6;
                }
                else {
                    if (movementSpriteNumber == 1)
                        image = right__F1;
                    if (movementSpriteNumber == 2)
                        image = right__F2;
                }
                break;
            }
        }
    }

    public void checkRoomTransition() {
        Room currentRoom = gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX];
        int maxRoomY = currentRoom.roomRow * gp.tileSize;
        int maxRoomX = currentRoom.roomCol * gp.tileSize;
        int offset = gp.tileSize / 8;
        //System.out.println(worldY + solidArea.y);

        //UP TRANSITION
        if(worldY + solidArea.y < offset) {
            isChangingRoom = true;
            currentRoomY -= 1;
            Room nextRoom = gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX];
            worldX = ((nextRoom.roomCol - 1) / 2) * gp.tileSize;
            worldY = (nextRoom.roomRow - 2) * gp.tileSize - gp.tileSize / 2;
//            System.out.printf("WorldRow = %d | WorldCol = %d\n\n", worldY / gp.tileSize, worldX / gp.tileSize);
//            System.out.printf("CurrentRoomY = %d | CurrentRoomX = %d\n", this.currentRoomY, this.currentRoomX);
//            System.out.printf("RoomType = %d\n", gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX].roomType);
        }

        //DOWN TRANSITION
        else if(worldY + solidArea.y + solidArea.height > maxRoomY - offset) {
            isChangingRoom = true;
            currentRoomY += 1;
            Room nextRoom = gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX];
            worldX = ((nextRoom.roomCol - 1) / 2) * gp.tileSize;
            worldY = - offset;
        }

        //LEFT TRANSITION
        else if(worldX + solidArea.x < offset) {
            isChangingRoom = true;
            currentRoomX -= 1;
            Room nextRoom = gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX];
            worldX = (nextRoom.roomCol - 2) * gp.tileSize + offset;
            worldY = ((nextRoom.roomRow - 3) / 2) * gp.tileSize;
        }

        //RIGHT TRANSITION
        else if(worldX + solidArea.x + solidArea.width > maxRoomX - offset) {
            isChangingRoom = true;
            currentRoomX += 1;
            Room nextRoom = gp.currentLevel.generatedLv.board[this.currentRoomY][this.currentRoomX];
            worldX = gp.tileSize - offset;
            worldY = ((nextRoom.roomRow - 3) / 2) * gp.tileSize;
        }
        else {
            isChangingRoom = false;
        }
    }

    public void Dash() {

        int pozBoundary = speed + dashSpeed;
        this.speed = dashSpeed;
        double c1 = 0;
        double c2;
        double dif;
        for (double i = 0.1; i < 1; i = i + 0.02) {
            c2 = (1.0 - Math.pow(1 - i, 4));
            dif = c2 - c1;
            c1 = c2;
            int coeficient = (int) (dif * dashSpeed);
            if (this.speed < pozBoundary) {
                this.speed += coeficient;
            }
        }
    }
}

