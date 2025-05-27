package main;

import GUI.UI;
import entity.Monster;
import entity.Player;
import entity.StatueGod;
import map.BossRoom;
import map.Level;
import map.Map;
import map.Room;
import object.Chest;
import object.Key;
import object.SuperObject;
import save.DatabaseManager;
import scripts.AssetSetter;
import tile.TileManager;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class GamePanel extends JPanel implements Runnable{

    JFrame window;

        //TILE SETUP
    final int originalTileSize = 32; // 32 x 32 tile
    final double scale = 2;
    public final int tileSize = (int)(originalTileSize * scale); // 64 x 64 tile

        //SCREEN SETUP
    public final int maxScreenCol = 23;
    public final int maxScreenRow = 13;
    public final int screenWidth = tileSize * maxScreenCol; // 1280 pixels
    public final int screenHeight = tileSize * maxScreenRow; // 768 pixels


    // INSTANCES OF VARY CLASS OBJECTS

    // KEYHANDLERS
    public KeyHandler keyH = new KeyHandler();

    // THREAD
    Thread gameThread;

    // COLLISION CHECKER
    public CollisionChecker cChecker = new CollisionChecker(this);

    // LEVEL + MAP + TILEMANAGER
    public Level currentLevel = new Level(1);
    public TileManager tileManager = new TileManager(this, currentLevel);
    Map map = new Map(currentLevel, this);
    public Room bossRoom= new BossRoom(5,5);

    // ASSETSETTER
    public AssetSetter assetSetter = new AssetSetter(this);

    // USER INTERFACE
    public UI ui = new UI(this);

    // OBJECTS
    public SuperObject[] objects = new SuperObject[10];
    public Chest treasure = new Chest(this);
    public Key key = new Key(this);

    // ENEMIES
    public Monster[] monsters = new Monster[10];

    // PLAYER
    public Player player = new Player(this, keyH);

    // SOUND + SFX
    public Sound sound = new Sound();

    // GAME STATES
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int settingsState = 2;
    public final int pauseState = 3;
    public final int gameFinishedState = 4;

    // TIME
    public long startTime = System.nanoTime();
    public long currentTime;
    public int score = 0;
    public long finishTime;
    public static boolean saved;

    // CONSTRUCTOR OF GAMEPANEL
    public GamePanel(JFrame window){
        DBChecker();
        DatabaseManager.createTables();
        this.window = window;
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.gray);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

    }

    public static void DBChecker() {
        File dbFile = new File("game.db"); // sau "folder/nume.db" dacă e într-un subfolder
        if (dbFile.exists()) {
            saved = true;
        } else {
            saved = false;
        }
    }

    // Plays the selected music after setting it
    public void playMusic(int i){
        sound.setMusic(i);
        sound.playMusic();
    }

    // Stops the current played music
    public void stopMusic(){
        sound.stopMusic();
    }

    // Plays the selected Sound effect
    public void playSE(int i){
        sound.playSE(i);
    }

    // Creates a setup for the game before the starting the game Thread
    public void setupGame() {

        // Creates and loads a random generated map
        map.loadMap();

        // Instanciate the gates
        assetSetter.setGates();

        // Set the first gamestate
        gameState = titleState;

        // Plays the first music
        playMusic(currentLevel.idLevel - 1);
        
        tileManager.loadBossMap();
    }

    // Creates a setup for the next level
    public void setupNewLevel() {

        // Stop current music and plays next music
        stopMusic();
        playMusic(currentLevel.idLevel - 1);

        // Resets
        player.currentRoomX = 5;
        player.currentRoomY = 5;
        player.worldX = (currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].roomCol / 2) * tileSize;
        player.worldY = (currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].roomRow / 2) * tileSize;
        player.image = player.down__F1;
        player.hasKey = false;
        objects[7] = null;
        if(key.taken) {
            key.image = key.F1;
            key.taken = false;
        }
        if(treasure.opened) {
            treasure.image = treasure.F1;
            treasure.opened = false;
        }
    }
    
    public void setupBossFight() {
        stopMusic();
        playMusic(9);
        player.currentRoomX = 5;
        player.currentRoomY = 5;
        player.worldX = (bossRoom.roomCol / 2) * tileSize;
        player.worldY = (bossRoom.roomRow - 3) * tileSize;
        player.image = player.up__F1;
        objects[7] = null;
        currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX] = bossRoom;
        assetSetter.setBoss();
    }

    public void toggleFullscreen(boolean fullscreen) {
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();

        if (fullscreen) {
            window.dispose();
            window.setUndecorated(true);
            gd.setFullScreenWindow(window);
            window.setVisible(true);
        } else {
            gd.setFullScreenWindow(null);
            window.dispose();
            window.setUndecorated(false);
            window.setVisible(true);
        }
    }

    public void changeLevel() {
        if(currentLevel.idLevel == 1) {
            currentLevel = new Level(2);
            tileManager = new TileManager(this, currentLevel);
            map.lv = currentLevel;
            map.loadMap();
            setupNewLevel();
        }
        else if(currentLevel.idLevel == 2) {
            currentLevel = new Level(3);
            tileManager = new TileManager(this, currentLevel);
            map.lv = currentLevel;
            map.loadMap();
            setupNewLevel();
        }
        else if(currentLevel.idLevel == 3) {
            currentLevel.generatedLv.resetBoard();
            tileManager = new TileManager(this, currentLevel);
            setupBossFight();
        }

    }

    public void newGame() {
        // Oprește muzica curentă
        stopMusic();

        // Resetează nivelul la cel inițial (de exemplu Level 1)
        currentLevel = new Level(1);

        // Reinițializează tileManager și map-ul
        tileManager = new TileManager(this, currentLevel);
        map = new Map(currentLevel, this);
        map.loadMap();

        // Resetează poziția și starea jucătorului
        player.inventory.clear();
        player.worldX = tileSize * 5;  // Exemplu: poziția inițială pe hartă
        player.worldY = tileSize * 5;
        player.currentRoomX = 5;
        player.currentRoomY = 5;
        player.currentLife = player.maxLife;  // Viață maximă la start
        player.hasKey = false;

        // Resetează obiectele
//        for (int i = 0; i < objects.length; i++) {
//            objects[i] = null;
//        }
        key.taken = false;
        key.image = key.F1;  // Imagine inițială pentru cheia
        treasure.opened = false;
        treasure.image = treasure.F1;

        // Resetează monștrii
//        for (int i = 0; i < monsters.length; i++) {
//            monsters[i] = null;
//        }

        // Inițializează din nou obiectele și monștrii în nivel
        assetSetter.setGates();
        assetSetter.clearMonster();
        assetSetter.clearBossRoom();
        assetSetter.clearTreasureRoom();

        // Resetează starea jocului la play
        gameState = playState;

        // Pornește muzica pentru nivelul 1
        playMusic(currentLevel.idLevel - 1);

        // Forțează repaint
        repaint();
    }

    public void saveGame() {
        DatabaseManager.saveGame(
                currentLevel.idLevel,
                player.worldX,
                player.worldY,
                player.currentRoomX,
                player.currentRoomY,
                player.currentLife,
                key.taken,
                treasure.opened,
                player.hasKey
        );
        DatabaseManager.saveRooms(this.map.lv.generatedLv.board);
    }

    public void loadGame() {
        int[] data = DatabaseManager.loadGame();
        if (data != null) {
            ui.isPaused = false;
            if (currentLevel.idLevel != data[0]) {
                currentLevel = new Level(data[0]);
                tileManager = new TileManager(this, currentLevel);
                map.lv = currentLevel;
                map.loadMap();
                stopMusic();
                playMusic(currentLevel.idLevel - 1);
            }
            player.worldX = data[1];
            player.worldY = data[2];
            player.currentRoomX = data[3];
            player.currentRoomY = data[4];
            player.currentLife = data[5];
            key.taken = data[6] != 0;
            treasure.opened = data[7] != 0;
            player.hasKey = data[8] != 0;
        }
        this.map.lv.generatedLv.board = DatabaseManager.loadRooms(
                map.lv.generatedLv.maxDngSzX,
                map.lv.generatedLv.maxDngSzY
        );

        if (this.map.lv.generatedLv.board == null) {
            this.map.lv.generatedLv.board = new Room[map.lv.generatedLv.maxDngSzX][map.lv.generatedLv.maxDngSzY];
        }
    }

    // METHOD THAT STARTS THE GAME THREAD
    public void startGameThread(){

        setupGame();
        gameThread = new Thread(this);
        gameThread.start();
    }

    // METHOD THAT RUNS EVERY ONE FRAME OF 60 FRAME PER SECONDS
    @Override
    public void run() {

        final int framesPerSecond   = 60; /*!< Constanta intreaga initializata cu numarul de frame-uri pe secunda.*/
        final double timeFrame      = 1000000000.0 / framesPerSecond; /*!< Durata unui frame in nanosecunde.*/
        double nextDrawTime = System.nanoTime() + timeFrame;
        while(gameThread != null){

            // System.out.println("Game loop");


            // CALL UPDATE METHOD
            update();

            // CALL REPAINT METHOD (METHOD THAT DELETES PREAVIOUS DRAWED IMAGE AND CALLS THE PAINTCOMPONENT METHOD)
            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;

                if(remainingTime < 0)
                    remainingTime = 0;

                Thread.sleep((long) remainingTime);

                nextDrawTime += timeFrame;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // GAMEPANEL UPDATE METHOD
    public void update(){


        currentTime = System.nanoTime();
        // CALLING PLAYER UPDATE METHOD
        if (gameState == playState){

            boolean cleared = true;
            assetSetter.setGatesPosition();
            player.update();

            if(player.isChangingRoom) {
                assetSetter.clearTreasureRoom();
                assetSetter.clearMonster();
                assetSetter.clearBossRoom();

                if(currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isTreasureRoom) {
                    assetSetter.setTreasureRoom();
                    assetSetter.setTreasurePosition();
                    currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isCleared = true;
                    System.out.println("TREASURE ROOM");
                }
                else if(currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isBossRoom) {
                    assetSetter.setBossRoom();
                    assetSetter.setBossPosition();
                    currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isCleared = true;
                    System.out.println("BOSS ROOM");
                }
                else if(!this.currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isCleared) {

                    assetSetter.setMonsterRoom();
                }
            }

            for (int i = 0; i < monsters.length; i++) {
                if (monsters[i] != null) {
                    if(monsters[i].currentLife <= 0) {
                        score += monsters[i].giveScore;
                        if(monsters[i] instanceof StatueGod) {
                            gameState = gameFinishedState;
                        }
                        monsters[i] = null;
                    }
                    else monsters[i].update();
                    cleared = false;
                }
            }

            if(cleared)
                this.currentLevel.generatedLv.board[player.currentRoomY][player.currentRoomX].isCleared = true;
            assetSetter.update();

            ui.update();
//            System.out.println(cleared);

        }
        if (gameState == pauseState){
            ui.update();
        }
        if (gameState == titleState){
            ui.update();
        }
        if (gameState == settingsState) {
            ui.update();
        }

    }

    // GAMEPANEL PAINTCOMPONENT METHOD
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        // Dimensiunile curente ale JPanel-ului (care pot fi diferite de screenWidth, screenHeight)
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Calculăm offset pentru a centra conținutul fix (screenWidth x screenHeight)
        int offsetX = (panelWidth - screenWidth) / 2;
        int offsetY = (panelHeight - screenHeight) / 2;

        // Translate grafica pentru a desena în centru
        g2.translate(offsetX, offsetY);

        // Desenează harta, monștri, obiecte, jucător, UI etc
        map.draw(g2, player.currentRoomY, player.currentRoomX);

        for (int i = 0; i < monsters.length; i++) {
            if (monsters[i] != null) {
                monsters[i].draw(g2);
            }
        }

        for (int i = 0; i < objects.length; i++) {
            if (objects[i] != null)
                objects[i].draw(g2, this);
        }


        player.draw(g2);
        ui.drawHUD(g2);

        // Stări diferite
        if (gameState == pauseState){
            ui.drawPauseScreen(g2);
        }
        else if (gameState == titleState){
            ui.drawTitleScreen(g2);
        }
        else if (gameState == settingsState) {
            ui.drawSettingsScreen(g2);
        }
        else if (gameState == gameFinishedState) {
            ui.isPaused = true;
            finishTime = ui.pausedTime;
            ui.drawGameFinishedScreen(g2);
        }
        g2.dispose();
    }

}