package map;

public class Room_3U extends Room{

    public Room_3U(int pozY, int pozX){
        super(pozY, pozX);
        roomType = 3;
        roomRow = 15;
        roomCol = 31;
        mapTileNum = new int[roomRow + 1][roomCol + 1];
        mapTileNum[roomRow][roomCol] = 1;
    }
}
