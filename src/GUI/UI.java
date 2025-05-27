package GUI;

import main.GamePanel;
import main.Sound;
import map.Room;
import object.SuperObject;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class UI {

    GamePanel gp;
    Font arial_40;
    BufferedImage healtBar;
    BufferedImage dashIcon;

    BufferedImage slot_Key;
    BufferedImage slot_Potion_Healt;
    BufferedImage slot_Potion_Movement;

    public int commandNum = 0;
    public boolean isPaused = false;
    long startTime = System.currentTimeMillis();
    public long pausedTime = 0;
    public static float volume = 0.1F;
    int settingsCommandNum = 0;
    int pauseCommandNum = 0;
    boolean fullscreen = false;
    public int itemSlot = 0;

    Sound sound = new Sound();
    int previousState = 0;

    public UI(GamePanel gp) {
        this.gp = gp;
        arial_40 = new Font("Arial", Font.PLAIN, 40);
        getImage();
    }

    public void getImage() {
        try {
            dashIcon = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/dash_icon.png")));
            healtBar = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/HealtBarContainer.png")));
            slot_Key = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/KeySlot.png")));
            slot_Potion_Healt = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/Health_Potion.png")));
            slot_Potion_Movement = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/Movement_Potion.png")));

        } catch (IOException e) {
            e.notify();
        }
    }

    public void update() {

        if (gp.gameState == gp.settingsState) {
            if (gp.keyH.W_Pressed) {
                settingsCommandNum--;
                if (settingsCommandNum < 0)
                    settingsCommandNum = 2;
                gp.keyH.W_Pressed = false;
            }
            if (gp.keyH.S_Pressed) {
                settingsCommandNum++;
                if (settingsCommandNum > 2)
                    settingsCommandNum = 0;
                gp.keyH.S_Pressed = false;
            }

            if (settingsCommandNum == 1) {
                if (gp.keyH.A_Pressed) {
                    volume -= 0.05f;
                    Sound.setVolume(gp.sound.musicClip);
                    if (volume < 0f)
                        volume = 0f;
                    gp.keyH.A_Pressed = false;
                }
                if (gp.keyH.D_Pressed) {
                    volume += 0.05f;
                    Sound.setVolume(gp.sound.musicClip);
                    if (volume > 1f)
                        volume = 1f;
                    gp.keyH.D_Pressed = false;
                }
            }

            if (gp.keyH.ENTER_Pressed) {
                if(settingsCommandNum == 0){
                    fullscreen = !fullscreen;
                    gp.toggleFullscreen(fullscreen);
                    gp.keyH.ENTER_Pressed = false;
                }
                if(settingsCommandNum == 2){
                    gp.gameState = previousState;
                    gp.keyH.ENTER_Pressed = false;// sau altă stare anterioară
                }

            }
        }

        if(gp.gameState == gp.pauseState){
            if(gp.keyH.W_Pressed) {
                pauseCommandNum--;
                if(pauseCommandNum < 0){
                    pauseCommandNum = 4;
                }
                gp.keyH.W_Pressed = false;
            }
            if(gp.keyH.S_Pressed) {
                pauseCommandNum++;
                if(pauseCommandNum > 4){
                    pauseCommandNum = 0;
                }
                gp.keyH.S_Pressed = false;
            }
            if(gp.keyH.ENTER_Pressed){
                if(pauseCommandNum == 0){
                    gp.gameState = gp.playState;
                    gp.keyH.ENTER_Pressed = false;
                }
                if(pauseCommandNum == 1){
                    gp.saveGame();
                    gp.keyH.ENTER_Pressed = false;
                }
                if(pauseCommandNum == 2){
                    gp.gameState = gp.settingsState;
                    previousState = gp.pauseState;
                    gp.keyH.ENTER_Pressed = false;
                }
                if (pauseCommandNum == 3){
                    gp.gameState = gp.titleState;
                    gp.keyH.ENTER_Pressed = false;
                }
                if(pauseCommandNum == 4){
                    System.exit(0);
                }
            }
        }

        if(gp.gameState == gp.titleState){
            if(gp.keyH.W_Pressed) {
                gp.ui.commandNum--;
                if(gp.ui.commandNum < 0){
                    gp.ui.commandNum = 3;
                }
                gp.keyH.W_Pressed = false;
            }
            if(gp.keyH.S_Pressed) {
                gp.ui.commandNum++;
                if(gp.ui.commandNum > 3){
                    gp.ui.commandNum = 0;
                }
                gp.keyH.S_Pressed = false;
            }
            if(gp.keyH.ENTER_Pressed){
                if(gp.ui.commandNum == 0){
                    gp.newGame();
                    gp.gameState = gp.playState;
                }
                if(gp.ui.commandNum == 1){
                    if(gp.saved) {
                        gp.gameState = gp.playState;
                        gp.loadGame();
                    }
                    gp.keyH.ENTER_Pressed = false;
                }
                if(gp.ui.commandNum == 2) {
                    gp.gameState = gp.settingsState;
                    previousState = gp.titleState;

                }
                if(gp.ui.commandNum == 3){
                    System.exit(0);
                }
                gp.keyH.ENTER_Pressed = false;
            }
        } else {
            if (gp.keyH.P_Pressed) {
                if (gp.gameState == gp.playState) {
                    pausedTime = System.currentTimeMillis() - startTime;
                    isPaused = true;
                    gp.gameState = gp.pauseState;
                } else if (gp.gameState == gp.pauseState) {
                    startTime = System.currentTimeMillis() - pausedTime;
                    isPaused = false;
                    gp.gameState = gp.playState;
                }
                gp.keyH.P_Pressed = false;
            }
        }
        if (gp.gameState == gp.gameFinishedState) {
            if (gp.keyH.ENTER_Pressed) {
                gp.gameState = gp.titleState;
                gp.keyH.ENTER_Pressed = false;
            }
        }
    }

    public int getXforCenteredText(Graphics2D g2, String text){
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - length/2;
        return x;
    }
    public void drawGameFinishedScreen(Graphics2D g2){

        g2.setColor(Color.white);
        g2.fillRect(-300, -200, gp.screenWidth * 3, gp.screenHeight * 3);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));
        g2.setColor(Color.BLACK);
        String text = "GAME FINISHED";
        int x = getXforCenteredText(g2, text);
        int y = gp.screenHeight/2 - 150;

        g2.drawString(text, x, y);

        text = "SCORE: " + gp.score;
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);

        text = "TIME: " + String.format("%02d:%02d", (int)(gp.finishTime / 60000), (int)((gp.finishTime % 60000) / 1000));
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);

        text = "RETURN TO MENU";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize ;
        g2.drawString(text,x,y);
        g2.drawString(">", x-gp.tileSize, y);
    }

    public void drawTitleScreen(Graphics2D g2){

        g2.setColor(Color.blue);
        g2.fillRect(-300, -200, gp.screenWidth*3, gp.screenHeight*3);

        //TITLE NAME
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 96F));
        String text = "Solo Leveling Game";
        int x = getXforCenteredText(g2, text);
        int y = gp.tileSize*3;

        //SHADOW
        g2.setColor(Color.black);
        g2.drawString(text,x+5,y+5);

        //MAIN COLOR
        g2.setColor(Color.white);
        g2.drawString(text,x,y);

        //JIN IMAGE
        x = gp.screenWidth/2 - gp.tileSize;
        y += gp.tileSize - 40;
        g2.drawImage(gp.player.down__F1, x, y, gp.tileSize*2, gp.tileSize*4, null);

        //MENU
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));

        text = "NEW GAME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize * 5;
        g2.drawString(text,x,y);
        if(commandNum == 0) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "LOAD GAME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);
        if(commandNum == 1) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "SETTINGS";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);
        if(commandNum == 2) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "QUIT GAME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);
        if(commandNum == 3) {
            g2.drawString(">", x-gp.tileSize, y);
        }
    }

    public void drawPauseScreen(Graphics2D g2){

        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRect(-300, -200, gp.screenWidth * 3, gp.screenHeight * 3);

        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));
        g2.setColor(Color.BLACK);
        String text = "PAUSED";
        int x = getXforCenteredText(g2, text);
        int y = gp.screenHeight/2 - 150;

        g2.drawString(text, x, y);

        text = "RESUME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);
        if(pauseCommandNum == 0) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "SAVE GAME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize ;
        g2.drawString(text,x,y);
        if(pauseCommandNum == 1) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "SETTINGS";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize;
        g2.drawString(text,x,y);
        if(pauseCommandNum == 2) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "RETURN TO MENU";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize ;
        g2.drawString(text,x,y);
        if(pauseCommandNum == 3) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        text = "QUIT GAME";
        x = getXforCenteredText(g2, text);
        y += gp.tileSize ;
        g2.drawString(text,x,y);
        if(pauseCommandNum == 4) {
            g2.drawString(">", x-gp.tileSize, y);
        }
    }

    public void drawHUD(Graphics2D g2){

        drawPlayerLife(g2);
        drawCurrentLevel(g2);
        drawScore(g2);
        drawTime(g2);
        drawMiniMap(g2);
        drawDashCooldown(g2);
        drawItemSlot(g2);
        drawCommands(g2);
    }

    public void drawPlayerLife(Graphics2D g2) {

        int maxLife = gp.player.maxLife;
        int totalMaxLife = 200;
        int currentLife = gp.player.currentLife;

        int screenX = 130;
        int screenY = 80;

        int width = 320;
        int height = 16;

        double percentage_MaxLifeToTotalMaxLife = (double) maxLife / totalMaxLife;
        double percentageToTotalMaxLife = (double) currentLife / totalMaxLife;

        // HealtBarBackground
        g2.setColor(Color.BLACK);
        g2.fillRect(screenX, screenY, width, height);

        // HealtFillBackground
        g2.setColor(Color.GREEN);
        g2.fillRect(screenX, screenY, (int) (width * percentage_MaxLifeToTotalMaxLife), height);

        // Health fill
        g2.setColor(Color.RED);
        g2.fillRect(screenX, screenY, (int)(width * percentageToTotalMaxLife), height);

        g2.drawImage(healtBar, screenX - 3, screenY - 2, width + 5, height + 6, null);
    }

    public void drawCurrentLevel(Graphics2D g2) {
        g2.setColor(Color.BLACK);
        Font font = new Font("Comic Sans MS", Font.BOLD, 18);
        g2.setFont(font);
        String levelID = Integer.toString(gp.currentLevel.idLevel);
        String levelName = gp.currentLevel.levelName;
        g2.drawString(levelID + " - " + levelName, 130, 60);
    }

    public void drawScore(Graphics2D g2) {
        g2.setFont(new Font("Comic Sans MS", Font.PLAIN, 32));
        g2.setColor(Color.WHITE);
        g2.drawString("Score = " + gp.score, 480, 100);
    }

    public void drawTime(Graphics2D g2) {
        long currentTime = System.currentTimeMillis();

        // Dacă jocul este în pauză, nu mai actualizăm startTime
        long elapsed;
        if (isPaused) {
            elapsed = pausedTime; // Folosim timpul salvat
        } else {
            elapsed = currentTime - startTime; // Continuăm de la momentul inițial
        }

        int minutes = (int) (elapsed / 60000);
        int seconds = (int) ((elapsed % 60000) / 1000);

        String timeText = String.format("%02d:%02d", minutes, seconds);

        g2.setFont(new Font("Comic Sans MS", Font.PLAIN, 32));
        g2.setColor(Color.WHITE);

        FontMetrics metrics = g2.getFontMetrics();
        int textWidth = metrics.stringWidth(timeText);

        int x = 480;
        int y = 60;

        g2.drawString(timeText, x, y);
    }

    public void drawMiniMap(Graphics2D g2) {
        try {
            Room[][] room = gp.currentLevel.generatedLv.board;
            int col = room[0].length;
            int row = room.length;
            BufferedImage usedRoom = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/UsedCell.png")));
            BufferedImage unusedRoom = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/UnusedCell.png")));
            BufferedImage clearedRoom = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/ClearedCell.png")));
            BufferedImage playerCurrentLocation = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/HUD/PlayerCurrentLocation.png")));
            int x;
            int y = 30;
            for(int i = 0; i < row; i++) {
                x = 1250;
                for(int j = 0; j < col; j++) {
                    if(room[i][j].isCleared)
                        g2.drawImage(clearedRoom, x, y, gp.tileSize / 4, gp.tileSize / 4, null);
                    else {
                        if (room[i][j].used)
                            g2.drawImage(usedRoom, x, y, gp.tileSize / 4, gp.tileSize / 4, null);
                        else
                            g2.drawImage(unusedRoom, x, y, gp.tileSize / 4, gp.tileSize / 4, null);
                    }
                    if(i == gp.player.currentRoomY && j == gp.player.currentRoomX)
                        g2.drawImage(playerCurrentLocation, x, y, gp.tileSize / 4, gp.tileSize /4, null);
                    x = x + gp.tileSize / 4;
                }
                y = y + gp.tileSize / 4;
            }


        } catch (IOException e) {
            e.notify();
        }
    }

    public void drawDashCooldown(Graphics2D g2) {
        int iconSize = 92;
        int x = gp.screenWidth - iconSize - 20;
        int y = gp.screenHeight - iconSize - 20;

        // Desenăm iconul de dash
        g2.drawImage(dashIcon, x, y, iconSize, iconSize, null);

        // Verificăm cooldown
        if (gp.player.isDashOnCooldown()) {
            // Cât timp a trecut
            long elapsed = System.currentTimeMillis() - gp.player.lastDashTime;
            double cooldownRatio = 1.0 - (double) elapsed / gp.player.dashCooldown_ms;
            int overlayHeight = (int) (iconSize * cooldownRatio);

            // Suprapunere semi-transparentă
            g2.setColor(new Color(0, 0, 0, 150)); // negru transparent
            g2.fillRect(x, y, iconSize, overlayHeight);
        }
    }

    public void drawItemSlot(Graphics2D g2) {
        Dimension dimension = new Dimension(64, 64);
        BasicStroke stroke = new BasicStroke(5);
        g2.setColor(Color.black);
        g2.setStroke(stroke);

        int startX = 130;

        int X = startX, Y = 730;
        int offsetX = 100;

        for(int i = 0; i < gp.player.inventory.size(); i++) {
            SuperObject obj = gp.player.inventory.get(i);
            switch (obj.name) {
                case "Key":
                    g2.drawImage(slot_Key, X, Y, gp.tileSize, gp.tileSize, null);
                    break;
                case "Health_Potion":
                    g2.drawImage(slot_Potion_Healt, X, Y, gp.tileSize, gp.tileSize, null);
                    break;
                case "Movement_Potion":
                    g2.drawImage(slot_Potion_Movement, X, Y, gp.tileSize, gp.tileSize, null);
                    break;

            }
            X += offsetX;
        }
        g2.drawRect(130, 730, dimension.width, dimension.height);
        g2.drawRect(230, 730, dimension.width, dimension.height);
        g2.drawRect(330, 730, dimension.width, dimension.height);
        g2.drawRect(430, 730, dimension.width, dimension.height);

        int selectedX = startX + offsetX * itemSlot;
        g2.setColor(Color.ORANGE);
        g2.drawRect(selectedX, Y, dimension.width, dimension.height);
    }

    public void drawCommands(Graphics2D g2) {

        BasicStroke stroke = new BasicStroke(5);
        g2.setColor(Color.black);
        g2.setStroke(stroke);

        Font font = new Font("Comic Sans MS", Font.BOLD, 16);
        g2.setFont(font);

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f)); // 50% opacity
        g2.setColor(Color.BLACK);
        g2.fillRect(-1, 130, 127, 572);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1));
        g2.drawRect(-1, 130, 127, 572);

        for (int i = 8; i >= 1; i--) {
            g2.setColor(new Color(0, 255, 255, 25)); // Cyan glow with low alpha
            g2.setStroke(new BasicStroke(i));
            g2.drawString("COMMANDS", 15, 160);
        }

        g2.setColor(Color.BLACK);
        g2.setStroke(stroke);
        g2.drawRect(-1, 180, 126, 185);
        g2.setFont(font.deriveFont(10F));

        for (int i = 8; i >= 1; i--) {
            g2.setColor(new Color(0, 255, 255, 25)); // Cyan glow with low alpha
            g2.setStroke(new BasicStroke(i));

            g2.drawString("ESC = PAUSE GAME", 9, 200);

            g2.drawString("W|A|S|D = MOVE", 9, 230);

            g2.drawString("SPACE = DASH", 9, 260);

            g2.drawString("J = ATTACK", 9, 290);

            g2.drawString("K = PARRY", 9, 320);

            g2.drawString("Q = DROP ITEM", 9, 350);
        }

        g2.setColor(Color.BLACK);
        g2.setStroke(stroke);
        g2.drawRect(-1, 470, 126, 200);

        for (int i = 8; i >= 1; i--) {
            g2.setColor(new Color(0, 255, 255, 25)); // Cyan glow with low alpha
            g2.setStroke(new BasicStroke(i));
            g2.drawString("E = ", 9, 500);
            g2.drawString("PICK UP ITEM", 39, 490);
            g2.drawString("-------------", 34, 500);
            g2.drawString("INTERACT", 47, 510);

            g2.drawString("RSHIFT =", 9, 550);
            g2.drawString("SWITCH", 64, 535);
            g2.drawString("ITEM", 72, 550);
            g2.drawString("RIGHT", 69, 565);

            g2.drawString("LSHIFT =", 9, 610);
            g2.drawString("SWITCH", 64, 595);
            g2.drawString("ITEM", 72, 610);
            g2.drawString("LEFT", 72, 625);
            g2.drawString("F = USE ITEM", 9, 655);
        }
    }

    public void drawSettingsScreen(Graphics2D g2){
        g2.setColor(Color.blue);
        g2.fillRect(-500, -200, gp.screenWidth * 2, gp.screenHeight * 2);
        // TITLE
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 96F));
        String text = "Settings";
        int x = getXforCenteredText(g2, text);
        int y = gp.tileSize*2;

        g2.setColor(Color.black);
        g2.drawString(text, x+5, y+5);
        g2.setColor(Color.white);
        g2.drawString(text, x, y);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 48F));
        y += gp.tileSize*2;

        // FULLSCREEN OPTION
        text = "Fullscreen: " + (fullscreen ? "ON" : "OFF");
        x = getXforCenteredText(g2, text);
        g2.drawString(text, x, y);
        if(settingsCommandNum == 0) g2.drawString(">", x - gp.tileSize, y);

        // VOLUME OPTION
        y += gp.tileSize;
        text = "Volume: " + (int)(volume * 100);
        x = getXforCenteredText(g2, text);
        g2.drawString(text, x, y);
        if(settingsCommandNum == 1) g2.drawString(">", x - gp.tileSize, y);

        // BACK
        y += gp.tileSize;
        text = "Back";
        x = getXforCenteredText(g2, text);
        g2.drawString(text, x, y);
        if(settingsCommandNum == 2) g2.drawString(">", x - gp.tileSize, y);
    }
}
