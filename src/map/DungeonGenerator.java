package map;
import scripts.MatrixDistanceMap;

import java.util.*;

public class DungeonGenerator{

    Level lv;
    public final int maxDngSzX = 12;
    public final int maxDngSzY = 12;
    int totalRooms;
    public Room[][] board;
    public int startPos = 5;

    // CONTRUCTOR OF DUNGEONGENERATOR CLASS
    public DungeonGenerator(Level lv, int totalRooms) {

        this.lv = lv;
        this.totalRooms = totalRooms;

    }

    public void resetBoard() {
        for(int i = 0; i < this.maxDngSzY; i++) {
            for (int j = 0; j < this.maxDngSzX; j++) {
                board[i][j].used = false;
                board[i][j].isCleared = false;
                board[i][j].isTreasureRoom = false;
                board[i][j].isBossRoom = false;
                board[i][j].upDoor = false;
                board[i][j].downDoor = false;
                board[i][j].leftDoor = false;
                board[i][j].rightDoor = false;
            }
        }
    }

    // GENERATE THE MAZE PROCEDURALLY
    public void mazeGenerator(Random random){

        // INSTANCIATE A MATRIX WITH ONLY UNUSED ROOMS
        this.board = new Room[this.maxDngSzY][this.maxDngSzX];
        for(int i = 0; i < this.maxDngSzY; i++) {
            for (int j = 0; j < this.maxDngSzX; j++) {
                int roomType = random.nextInt(4) + 1;
                if (i == startPos && j == startPos)
                    roomType = 1;
                switch (roomType) {
                    case 1:
                        board[i][j] = new Room_1U(i, j);
                        break;
                    case 2:
                        board[i][j] = new Room_2U(i, j);
                        break;
                    case 3:
                        board[i][j] = new Room_3U(i, j);
                        break;
                    case 4:
                        board[i][j] = new Room_4U(i, j);
                        break;
                }
            }
        }

        board[startPos][startPos].isCleared = true;
        // Iterator
        int k = 1;

        // Coada pentru obiectele de tip Camera
        Queue<Room> roomQueue = new LinkedList<Room>();

        // Se adauga prima camera in coada
        roomQueue.add(board[startPos][startPos]);

        // Construirea unei liste cu directiile pentru crearea mapei
        Integer[] rndDirection = {1, 2, 3, 4};
        List<Integer> rndDirectionList = Arrays.asList(rndDirection);

        // MAP GENERATION LOOP
        // Se genereaza pana cand avem numarul total de camere folosite in matrice
        while(k < totalRooms) {

            Room r;
            if(roomQueue.isEmpty())
                r = board[startPos][startPos];
            else
                r = roomQueue.remove();
            // Seteaza camera curenta ca fiind valida
            if(!r.used) {
                r.used = true;
            }

            // Interchimba ordinea alegeri directiilor in mod randomic
            Collections.shuffle(rndDirectionList);

            // Se parcurge fiecare directie
            for (Integer integer : rndDirectionList) {

                // Se incearca crearea unei camere valide pentru fiecare directie aleasa aleatoriu
                switch (integer) {
                    case 1: {
                        // UPROOM
                        // Se verifica daca se mai pot crea camere si daca coordonatele lor nu depasesc limitele matricei
                        if (k < totalRooms && r.pozY > 0) {
                            boolean doesEnterRoom = random.nextBoolean();
                            if (doesEnterRoom) {

                                if (!r.upDoor) {

                                    r.upDoor = true;
                                }
                                if (!board[r.pozY - 1][r.pozX].downDoor) {

                                    board[r.pozY - 1][r.pozX].downDoor = true;
                                }
                                if (!board[r.pozY - 1][r.pozX].used) {

                                    // Se incrementeaza numarul de camere curent valide
                                    k++;
                                    board[r.pozY - 1][r.pozX].used = true;

                                }

                                roomQueue.add(board[r.pozY - 1][r.pozX]);

                            }
                        }
                        break;
                    }
                    case 2: {
                        // DOWNROOM
                        if (k < totalRooms && r.pozY < maxDngSzY - 1) {
                            boolean doesEnterRoom = random.nextBoolean();
                            if (doesEnterRoom) {
                                if (!r.downDoor) {
                                    r.downDoor = true;
                                }
                                if (!board[r.pozY + 1][r.pozX].upDoor) {
                                    board[r.pozY + 1][r.pozX].upDoor = true;
                                }
                                if (!board[r.pozY + 1][r.pozX].used) {
                                    board[r.pozY + 1][r.pozX].used = true;
                                    k++;
                                }
                                roomQueue.add(board[r.pozY + 1][r.pozX]);
                            }
                        }
                        break;
                    }
                    case 3: {
                        // LEFTROOM
                        if (k < totalRooms && r.pozX > 0) {
                            boolean doesEnterRoom = random.nextBoolean();
                            if (doesEnterRoom) {
                                if (!r.leftDoor) {
                                    r.leftDoor = true;
                                }
                                if (!board[r.pozY][r.pozX - 1].rightDoor) {
                                    board[r.pozY][r.pozX - 1].rightDoor = true;
                                }
                                if (!board[r.pozY][r.pozX - 1].used) {
                                    board[r.pozY][r.pozX - 1].used = true;
                                    k++;

                                }
                                roomQueue.add(board[r.pozY][r.pozX - 1]);
                            }
                        }
                        break;
                    }
                    case 4: {
                        // RIGHTROOM
                        if (k < totalRooms && r.pozX < maxDngSzX - 1) {
                            boolean doesEnterRoom = random.nextBoolean();
                            if (doesEnterRoom) {
                                if (!r.rightDoor) {
                                    r.rightDoor = true;
                                }
                                if (!board[r.pozY][r.pozX + 1].leftDoor) {
                                    board[r.pozY][r.pozX + 1].leftDoor = true;
                                }
                                if (!board[r.pozY][r.pozX + 1].used) {
                                    board[r.pozY][r.pozX + 1].used = true;
                                    k++;
                                }
                                roomQueue.add(board[r.pozY][r.pozX + 1]);
                            }
                        }
                        break;
                    }
                }
            }
            if(r.pozY > 0 && board[r.pozY - 1][r.pozX].used) {
                r.upDoor = true;
                board[r.pozY - 1][r.pozX].downDoor = true;
            }
            if(r.pozY < maxDngSzY - 1 && board[r.pozY + 1][r.pozX].used) {
                r.downDoor = true;
                board[r.pozY + 1][r.pozX].upDoor = true;
            }
            if(r.pozX > 0 && board[r.pozY][r.pozX - 1].used) {
                r.leftDoor = true;
                board[r.pozY][r.pozX - 1].rightDoor = true;
            }
            if(r.pozX < maxDngSzX - 1 && board[r.pozY][r.pozX + 1].used) {
                r.rightDoor = true;
                board[r.pozY][r.pozX + 1].leftDoor = true;
            }

        }
        while(!roomQueue.isEmpty()) {
            Room r = roomQueue.remove();
            if(!r.used)
                r.used = true;
            if(r.pozY > 0 && board[r.pozY - 1][r.pozX].used) {
                r.upDoor = true;
                board[r.pozY - 1][r.pozX].downDoor = true;
            }
            if(r.pozY < maxDngSzY - 1 && board[r.pozY + 1][r.pozX].used) {
                r.downDoor = true;
                board[r.pozY + 1][r.pozX].upDoor = true;
            }
            if(r.pozX > 0 && board[r.pozY][r.pozX - 1].used) {
                r.leftDoor = true;
                board[r.pozY][r.pozX - 1].rightDoor = true;
            }
            if(r.pozX < maxDngSzX - 1 && board[r.pozY][r.pozX + 1].used) {
                r.rightDoor = true;
                board[r.pozY][r.pozX + 1].leftDoor = true;
            }
        }
    }

    public void createRemainingRooms() {
        int[][] usedRooms = new int[board.length][board[0].length];

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                if(board[i][j].used)
                    usedRooms[i][j] = 0;
                else usedRooms[i][j] = 1;
            }
        }

        int[][] dist = MatrixDistanceMap.computeDistances(usedRooms, startPos, startPos);
        for(int i = 0; i < dist.length; i++) {
            for(int j = 0; j < dist[0].length; j++)
            {
                if (dist[i][j] == -1)
                    System.out.print("0 ");
                else
                    System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }

        int[] distValues = MatrixDistanceMap.computeMidMaxDistance(dist);
        distValues[0] += 1;
        boolean treasureRoom = false;
        boolean bossRoom = false;

        System.out.println(distValues[0] + " " + distValues[1]);

        for(int i = 0; i < dist.length; i++) {
            for(int j = 0; j < dist[0].length; j++) {
                if(dist[i][j] == distValues[0] && !treasureRoom) {
                   // REPLACING THE CURRENT ROOM WITH TREASURE ROOM
                   replaceOldRoom(i,j);
                   board[i][j].isTreasureRoom = true;
                   treasureRoom = true;
                }
                else if(dist[i][j] == distValues[1] && !bossRoom) {
                    // REPLACING THE CURRENT ROOM WITH BOSS ROOM
                    replaceOldRoom(i, j);
                    board[i][j].isBossRoom = true;



                    bossRoom = true;
                }
            }
        }
    }

    public void replaceOldRoom(int pozY, int pozX) {

        Room oldRoom = board[pozY][pozX];
        Room newRoom = new Room_1U(pozY,pozX);

        newRoom.used = true;
        newRoom.upDoor = oldRoom.upDoor;
        newRoom.downDoor = oldRoom.downDoor;
        newRoom.leftDoor = oldRoom.leftDoor;
        newRoom.rightDoor = oldRoom.rightDoor;

        int roomCol = newRoom.mapTileNum[0].length - 1;
        int roomRow = newRoom.mapTileNum.length - 1;

        for(int i = 1; i < roomRow - 1; i++) {
            for(int j = 1; j < roomCol - 1; j++) {
                newRoom.mapTileNum[i][j] = 0;
            }
        }
        for(int i = 1; i < roomRow - 1; i++) {
            newRoom.mapTileNum[i][0] = 3;
            newRoom.mapTileNum[i][roomCol - 1] = 5;
        }
        for(int j = 1; j < roomCol - 1; j++) {
            newRoom.mapTileNum[0][j] = 4;
            newRoom.mapTileNum[roomRow - 1][j] = 2;
        }
        if(newRoom.upDoor)
            newRoom.mapTileNum[0][roomCol / 2] = 0;
        if(newRoom.downDoor)
            newRoom.mapTileNum[roomRow - 1][roomCol / 2] = 0;
        if(newRoom.leftDoor)
            newRoom.mapTileNum[roomRow / 2][0] = 0;
        if(newRoom.rightDoor)
            newRoom.mapTileNum[roomRow / 2][roomCol - 1] = 0;
        newRoom.mapTileNum[roomRow - 1][0] = 6;
        newRoom.mapTileNum[0][0] = 7;
        newRoom.mapTileNum[0][roomCol - 1] = 8;
        newRoom.mapTileNum[roomRow - 1][roomCol - 1] = 9;

        board[pozY][pozX] = newRoom;
    }

    public void display() {
        int counter = 0;
        for(int i = 0; i < maxDngSzY; i++)
        {
            for(int j = 0; j < maxDngSzX; j++)
            {
                if(board[i][j].used || board[i][j].upDoor || board[i][j].downDoor || board[i][j].leftDoor || board[i][j].rightDoor) {
                    counter++;
                    System.out.printf("Y=%d|X=%d\n", i, j);
                    board[i][j].display();
                }
            }
        }
        System.out.println(counter);
    }
}
