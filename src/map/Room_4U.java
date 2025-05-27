package map;

public class Room_4U extends Room{

    public Room_4U(int pozY, int pozX){
        super(pozY, pozX);
        roomType = 4;
        roomRow = 19;
        roomCol = 39;
        mapTileNum = new int[roomRow + 1][roomCol + 1];
        mapTileNum[roomRow][roomCol] = 1;
    }
}
