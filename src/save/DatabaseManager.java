package save;

import map.Room;

import java.sql.*;

/// Clasa DatabaseManager este responsabilă pentru gestionarea conexiunii la baza de date SQLite și pentru operațiunile de salvare și încărcare a datelor jocului.
/// Aceasta include crearea tabelelor necesare, salvarea stării jocului, încărcarea stării jocului și gestionarea camerelor din joc.
/// Clasa oferă metode pentru a crea tabelele `rooms` și `save_data`, pentru a salva și încărca datele de joc, precum și pentru a salva și încărca camerele.
/// Metodele utilizează JDBC pentru a interacționa cu baza de date SQLite, permițând astfel stocarea și recuperarea eficientă a datelor.

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:game.db";

    public static void createTables() {
        String sqlRooms = "CREATE TABLE IF NOT EXISTS rooms (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "pozY INTEGER," +
                "pozX INTEGER," +
                "roomType INTEGER," +
                "roomRow INTEGER," +
                "roomCol INTEGER," +
                "used BOOLEAN," +
                "upDoor BOOLEAN," +
                "downDoor BOOLEAN," +
                "leftDoor BOOLEAN," +
                "rightDoor BOOLEAN," +
                "mapTileNum TEXT," +
                "isCleared BOOLEAN," +
                "isTreasureRoom BOOLEAN," +
                "isBossRoom BOOLEAN" +
                ")";

        String sqlSaveData = "CREATE TABLE IF NOT EXISTS save_data (" +
                "id INTEGER PRIMARY KEY," +
                "idLevel INTEGER," +
                "worldX INTEGER," +
                "worldY INTEGER," +
                "roomX INTEGER," +
                "roomY INTEGER," +
                "life INTEGER," +
                "taken BOOLEAN," +
                "opened BOOLEAN," +
                "hasKey BOOLEAN" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlRooms);
            stmt.execute(sqlSaveData);
            System.out.println("Tabele create (dacă nu existau deja).");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // numele fișierului bazei tale SQLite

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void saveGame(int idLevel, int worldX, int worldY, int roomX, int roomY, int life, boolean taken, boolean opened, boolean hasKey) {
        try (Connection conn = getConnection()) {
            String sql = """
                INSERT INTO save_data (id, idLevel, worldX, worldY, roomX, roomY, life, taken, opened, hasKey)
                VALUES (1, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT(id) DO UPDATE SET
                    idLevel=excluded.idLevel,
                    worldX=excluded.worldX,
                    worldY=excluded.worldY,
                    roomX=excluded.roomX,
                    roomY=excluded.roomY,
                    life=excluded.life,
                    taken=excluded.taken,
                    opened=excluded.opened,
                    hasKey=excluded.hasKey
            """;
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idLevel);
            pstmt.setInt(2, worldX);
            pstmt.setInt(3, worldY);
            pstmt.setInt(4, roomX);
            pstmt.setInt(5, roomY);
            pstmt.setInt(6, life);
            pstmt.setBoolean(7, taken);
            pstmt.setBoolean(8, opened);
            pstmt.setBoolean(9, hasKey);
            pstmt.executeUpdate();
            System.out.println("Joc salvat în baza de date.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static int[] loadGame() {
        int[] data = new int[9];
        try (Connection conn = getConnection()) {
            String sql = "SELECT idLevel, worldX, worldY, roomX, roomY, life, taken, opened, hasKey FROM save_data WHERE id = 1";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                data[0] = rs.getInt("idLevel");
                data[1] = rs.getInt("worldX");
                data[2] = rs.getInt("worldY");
                data[3] = rs.getInt("roomX");
                data[4] = rs.getInt("roomY");
                data[5] = rs.getInt("life");
                data[6] = rs.getBoolean("taken") ? 1 : 0;
                data[7] = rs.getBoolean("opened") ? 1 : 0;
                data[8] = rs.getBoolean("hasKey") ? 1 : 0;
                System.out.println("Joc încărcat din baza de date.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    public static void saveRoom(Room room) {
        int i = 0;
        try (Connection conn = getConnection()) {
            String sql = "INSERT OR REPLACE INTO rooms (pozX, pozY, roomType, roomRow, roomCol, used, upDoor, downDoor, leftDoor, rightDoor, mapTileNum, isCleared, isTreasureRoom, isBossRoom)" +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(++i, room.pozX);
                ps.setInt(++i, room.pozY);
                ps.setInt(++i, room.roomType);
                ps.setInt(++i, room.roomRow);
                ps.setInt(++i, room.roomCol);
                ps.setBoolean(++i, room.used);
                ps.setBoolean(++i, room.upDoor);
                ps.setBoolean(++i, room.downDoor);
                ps.setBoolean(++i, room.leftDoor);
                ps.setBoolean(++i, room.rightDoor);
                ps.setString(++i, serializeMapTileNum(room.mapTileNum));
                ps.setBoolean(++i, room.isCleared);
                ps.setBoolean(++i,room.isTreasureRoom);
                ps.setBoolean(++i, room.isBossRoom);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static String serializeMapTileNum(int[][] mapTileNum) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mapTileNum.length; i++) {
            for (int j = 0; j < mapTileNum[i].length; j++) {
                sb.append(mapTileNum[i][j]);
                if (j < mapTileNum[i].length - 1) sb.append(",");
            }
            sb.append(";");
        }
        return sb.toString();
    }

    public static int[][] deserializeMapTileNum(String s, int rows, int cols) {
        int[][] mapTileNum = new int[rows][cols];
        String[] rowStrings = s.split(";");
        for (int i = 0; i < rows && i < rowStrings.length; i++) {
            String[] colStrings = rowStrings[i].split(",");
            for (int j = 0; j < cols && j < colStrings.length; j++) {
                mapTileNum[i][j] = Integer.parseInt(colStrings[j]);
            }
        }
        return mapTileNum;
    }

    public static void saveRooms(Room[][] map) {
        try (Connection conn = getConnection()) {
            // șterge vechile camere
            String deleteSql = "DELETE FROM rooms";
            try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // salvează fiecare cameră
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[j][i] != null) {
                    saveRoom(map[j][i]);
                }
            }
        }
    }

    public static Room[][] loadRooms(int rows, int cols) {
        Room[][] map = new Room[rows][cols];
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM rooms";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Room room = new Room(rs.getInt("pozY"), rs.getInt("pozX"));
                    room.roomType = rs.getInt("roomType");
                    room.roomRow = rs.getInt("roomRow");
                    room.roomCol = rs.getInt("roomCol");
                    room.used = rs.getBoolean("used");
                    room.upDoor = rs.getBoolean("upDoor");
                    room.downDoor = rs.getBoolean("downDoor");
                    room.leftDoor = rs.getBoolean("leftDoor");
                    room.rightDoor = rs.getBoolean("rightDoor");
                    String mapTileNumStr = rs.getString("mapTileNum");
                    room.mapTileNum = deserializeMapTileNum(mapTileNumStr, room.roomRow, room.roomCol);
                    room.isCleared = rs.getBoolean("isCleared");
                    room.isTreasureRoom = rs.getBoolean("isTreasureRoom");
                    room.isBossRoom = rs.getBoolean("isBossRoom");

                    // poziția în matrice
                    int x = room.pozX;
                    int y = room.pozY;
                    if (x >= 0 && x < rows && y >= 0 && y < cols) {
                        map[y][x] = room;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

}