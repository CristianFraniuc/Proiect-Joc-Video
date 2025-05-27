package main;

import entity.Entity;

public class CollisionChecker {

    GamePanel gp;

    public CollisionChecker(GamePanel gp) {

        this.gp = gp;
    }

    public void checkTile(Entity entity) {


        // DETERMINES COORDINATES FOR COLLISION RECTANGLE
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;

        // DETERMINES ROW AND COLUMN FOR COLLSION RECTANGLE
        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        int tileNum1, tileNum2;
//        System.out.println("ROOM_Y: " + entity.currentRoomY);
//        System.out.println("ROOM_X: " + entity.currentRoomX);
//        if(entity instanceof Player) {
//            System.out.println("LEFT: " + entityLeftWorldX + "|" + entityLeftCol);
//            System.out.println("RIGHT: " + entityRightWorldX + "|" + entityRightCol);
//            System.out.println("TOP: " + entityTopWorldY + "|" + entityTopRow);
//            System.out.println("BOTTOM: " + entityBottomWorldY + "|" + entityBottomRow);
//            System.out.println();
//            System.out.println();
//            }

        // VERIFIES IF COLLSION HAPPENS
        if (gp.keyH.W_Pressed || entity.direction.equals("up")) {
            entityTopRow = (int) (entityTopWorldY - entity.speed) / gp.tileSize;
            tileNum1 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityTopRow][entityLeftCol];
            tileNum2 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityTopRow][entityRightCol];
            if (gp.tileManager.tile[tileNum1].collision || gp.tileManager.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
        if (gp.keyH.S_Pressed || entity.direction.equals("down")) {
            entityBottomRow = (int) (entityBottomWorldY + entity.speed) / gp.tileSize;
            tileNum1 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityBottomRow][entityLeftCol];
            tileNum2 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityBottomRow][entityRightCol];
            if (gp.tileManager.tile[tileNum1].collision || gp.tileManager.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
        if (gp.keyH.A_Pressed || entity.direction.equals("left")) {
            entityLeftCol = (int) (entityLeftWorldX - entity.speed) / gp.tileSize;
            tileNum1 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityTopRow][entityLeftCol];
            tileNum2 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityBottomRow][entityLeftCol];
            if (gp.tileManager.tile[tileNum1].collision || gp.tileManager.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
        if (gp.keyH.D_Pressed || entity.direction.equals("right")) {
            entityRightCol = (int) (entityRightWorldX + entity.speed) / gp.tileSize;
            tileNum1 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityTopRow][entityRightCol];
            tileNum2 = gp.currentLevel.generatedLv.board[entity.currentRoomY][entity.currentRoomX].mapTileNum[entityBottomRow][entityRightCol];
            if (gp.tileManager.tile[tileNum1].collision || gp.tileManager.tile[tileNum2].collision) {
                entity.collisionOn = true;
            }
        }
    }

    public int checkObject(Entity entity, boolean player)
    {
        int index = 999;

        //Use a temporal direction when it's being knockbacked
        String direction = entity.direction;

        for(int i = 0; i < gp.objects.length; i++)
        {
            if(gp.objects[i] != null)
            {
                // get entity's solid area position
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // get the object's solid area position
                gp.objects[i].solidArea.x = gp.objects[i].worldX + gp.objects[i].solidArea.x;       //entity's solid area and obj's solid area is different.
                gp.objects[i].solidArea.y = gp.objects[i].worldY + gp.objects[i].solidArea.y;

                if (gp.keyH.W_Pressed || entity.direction.equals("up")) {
                    entity.solidArea.y -= entity.speed;
                }
                if (gp.keyH.S_Pressed || entity.direction.equals("down")) {
                    entity.solidArea.y += entity.speed;
                }
                if (gp.keyH.A_Pressed || entity.direction.equals("left")) {
                    entity.solidArea.x -= entity.speed;
                }
                if (gp.keyH.D_Pressed || entity.direction.equals("right")) {
                    entity.solidArea.x += entity.speed;
                }

                if(entity.solidArea.intersects(gp.objects[i].solidArea)) //Checking if Entity rectangle and Object rectangle intersects.
                {
                    if(gp.objects[i].collision) //Collision (Player can't enter through a door.)
                    {
                        entity.collisionOn = true;
                    }
                    if(player == true) // Checking this because no one can receive items except the player.
                    {
                        index = i;   // Non-player characters cannot pickup objects.
                    }
                }
                entity.solidArea.x = entity.solidAreaDefaultX; // Reset
                entity.solidArea.y = entity.solidAreaDefaultY;

                gp.objects[i].solidArea.x = gp.objects[i].solidAreaDefaultX;     // Reset
                gp.objects[i].solidArea.y = gp.objects[i].solidAreaDefaultY;
            }
        }
        return index;
    }

    //NPC OR MONSTER
    public int checkEntity(Entity entity, Entity[] target) {
        int index = 999;   // no collision returns 999;
        //Use a temporal direction when it's being knockbacked
        String direction = entity.direction;

        for (int i = 0; i < target.length; i++) {
            if (target[i] != null) {
                // get entity's solid area position
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // get the object's solid area position
                target[i].solidArea.x = target[i].worldX + target[i].solidArea.x;       //entity's solid area and obj's solid area is different.
                target[i].solidArea.y = target[i].worldY + target[i].solidArea.y;

                if (gp.keyH.W_Pressed || entity.direction.equals("up")) {
                    entity.solidArea.y -= entity.speed;
                }
                if (gp.keyH.S_Pressed || entity.direction.equals("down")) {
                    entity.solidArea.y += entity.speed;
                }
                if (gp.keyH.A_Pressed || entity.direction.equals("left")) {
                    entity.solidArea.x -= entity.speed;
                }
                if (gp.keyH.D_Pressed || entity.direction.equals("right")) {
                    entity.solidArea.x += entity.speed;
                }

                if ((entity.solidArea.intersects(target[i].solidArea)) || (entity.solidArea.contains(target[i].solidArea))) {
                    if (target[i] != entity) // avoid entity includes itself as a collision target
                    {
                        entity.collisionOn = true;
                        index = i;   // Non-player characters cannot pickup objects.
                    }
                }
                entity.solidArea.x = entity.solidAreaDefaultX; //Reset
                entity.solidArea.y = entity.solidAreaDefaultY;

                target[i].solidArea.x = target[i].solidAreaDefaultX;     //Reset
                target[i].solidArea.y = target[i].solidAreaDefaultY;
            }
        }
        return index;
    }

    public void checkPlayer(Entity entity, Entity player) {

        //Use a temporal direction when it's being knockbacked
        String direction = entity.direction;

        if ( player != null) {
            // get entity's solid area position
            entity.solidArea.x = entity.worldX + entity.solidArea.x;
            entity.solidArea.y = entity.worldY + entity.solidArea.y;

            // get the object's solid area position
            player.solidArea.x =  player.worldX +  player.solidArea.x;       //entity's solid area and obj's solid area is different.
            player.solidArea.y =  player.worldY +  player.solidArea.y;

            switch (direction) {
                case "up":
                    entity.solidArea.y -= entity.speed;
                    break;
                case "down":
                    entity.solidArea.y += entity.speed;
                    break;
                case "left":
                    entity.solidArea.x -= entity.speed;
                    break;
                case "right":
                    entity.solidArea.x += entity.speed;
                    break;
            }

            if (entity.solidArea.intersects(player.solidArea)) {
                    entity.collisionOn = true;
            }

            entity.solidArea.x = entity.solidAreaDefaultX; //Reset
            entity.solidArea.y = entity.solidAreaDefaultY;

            player.solidArea.x =  player.solidAreaDefaultX;     //Reset
            player.solidArea.y =  player.solidAreaDefaultY;
        }
    }

}