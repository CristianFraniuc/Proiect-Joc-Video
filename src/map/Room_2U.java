package map;

public class Room_2U extends Room{

    public Room_2U(int pozY, int pozX){
        super(pozY, pozX);
        roomType = 2;
        roomRow = 13;
        roomCol = 25;
        mapTileNum = new int[roomRow + 1][roomCol + 1];
        mapTileNum[roomRow][roomCol] = 1;
    }
}
