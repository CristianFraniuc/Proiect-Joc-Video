package map;

public class BossRoom extends Room{
    public BossRoom(int pozY, int pozX){
        super(pozY, pozX);
        roomType = 5;
        roomRow = 39;
        roomCol = 19;
        mapTileNum = new int[roomRow + 1][roomCol + 1];
        mapTileNum[roomRow][roomCol] = 1;
    }
}
