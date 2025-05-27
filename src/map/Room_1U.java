package map;

public class Room_1U extends Room{

    public Room_1U(int pozY, int pozX){
        super(pozY, pozX);
        roomType = 1;
        roomRow = 9;
        roomCol = 19;
        mapTileNum = new int[roomRow + 1][roomCol + 1];
        mapTileNum[roomRow][roomCol] = 1;
    }
}
