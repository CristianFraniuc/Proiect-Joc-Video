package map;

public class Room {

    // POSITION OF THE ROOM IN THE ENTIRE BOARD MAP
    public int pozY;
    public int pozX;

    public int roomType;
    public int roomRow;
    public int roomCol;
    public int[][] mapTileNum;

    public boolean isCleared = false;

    public boolean isTreasureRoom = false;
    public boolean isBossRoom = false;

    // FLAG THAT INDICATE IF THE ROOM IS USED OR NOT
    public boolean used = false;

    // FLAGS THAT INDICATES WHICH DOOR ARE OPENED AND WHICH NOT
    public boolean upDoor = false;
    public boolean downDoor = false;
    public boolean leftDoor = false;
    public boolean rightDoor = false;

    // CONSTRUCTOR OF ROOM CLASS
    public Room(int pozY, int pozX){
        this.pozY = pozY;
        this.pozX = pozX;
    }

    public void display() {
        System.out.printf("PozY=%d|PozX=%d\nUsed=%B\n{UpDoor|DownDoor|LeftDoor|RightDoor}={%B|%B|%B|%B}\n", pozY, pozX, used, upDoor, downDoor, leftDoor, rightDoor);
        for(int i = 0; i < this.roomRow; i++) {
            for(int j = 0; j < this.roomCol; j++)
                System.out.print(this.mapTileNum[i][j] + " ");
            System.out.println();
        }
        System.out.println();
    }
}