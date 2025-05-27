package map;

public class Level {
    public int idLevel;
    public String levelName;
    int totalRooms;
    public DungeonGenerator generatedLv;

    public Level(int level){
        switch (level) {
            case 1: {
                idLevel = level;
                levelName = "Island Level";
                totalRooms = 8;
                break;
            }
            case 2:{
                idLevel = level;
                levelName = "Cave Level";
                totalRooms = 12;
                break;
            }
            case 3:{
                idLevel = level;
                levelName = "Castle Level";
                totalRooms = 15;
                break;
            }
        }
        generatedLv = new DungeonGenerator(this, this.totalRooms);
    }
}
