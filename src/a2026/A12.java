package a2026;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class A12 {

    public record Room(String name, char[][] recursiveMap, char[][] mundane) {
        public int mapLength() {
            return mundane.length;
        }
    }

    public static char recurse(Map<String, Room> rooms, long y, long x, int recursionsLeft) {
        return recurse(rooms, rooms.get("T"), y, x, recursionsLeft);
    }

    public static char recurse(Map<String, Room> rooms, Room currentRoom, long y, long x, int recursionsLeft) {
        if (recursionsLeft == 0) {
            return currentRoom.mundane[(int)y][(int)x];
        }
        var divisor = Math.pow(currentRoom.mapLength(), recursionsLeft);
        var cy = (int)(y / divisor);
        var cx = (int)(x / divisor);
        var nextRoom = rooms.get(currentRoom.recursiveMap[cy][cx] +"");
        return recurse(rooms, nextRoom, y % (int)divisor, x % (int)divisor, recursionsLeft - 1);
    }

    public static long search(Map<String, Room> rooms) {
        var room = rooms.get("T").mapLength();
        for (int y = 0; y < 1000; y++) {
            if (recurse(rooms, y, 0, 8) == '.') {
                System.out.println(y);
            }
        }
        return 0;
    }

    public static Map<String, Room> parseBoards(String lines) {
        enum Mode {
            Room, Recursive, Mundane, MundaneExit
        }
        var rooms = new HashMap<String, Room>();
        var mode = Mode.Room;
        var roomName = "";
        var recursiveLines = new ArrayList<String>();
        var mundaneLines = new ArrayList<String>();
        for (var line: lines.split("\n")) {
            if (mode == Mode.Room && !line.isEmpty()) {
                var parts = line.split("\"");
                roomName = parts[1];
            }
            if (mode == Mode.Recursive && !line.isEmpty()) {
                recursiveLines.add(line);
            }
            if (mode == Mode.Mundane && !line.isEmpty()) {
                mundaneLines.add(line);
            }
            if (mode == Mode.MundaneExit) {
                addMap(recursiveLines, mundaneLines, rooms, roomName);
                recursiveLines.clear();
                mundaneLines.clear();
            }

            if (line.isEmpty()) {
                mode = switch (mode) {
                    case Mode.Room -> Mode.Recursive;
                    case Mode.Recursive -> Mode.Mundane;
                    case Mode.Mundane -> Mode.MundaneExit;
                    case Mode.MundaneExit -> Mode.Room;
                };
            }

        }
        addMap(recursiveLines, mundaneLines, rooms, roomName);
        return rooms;
    }

    private static void addMap(ArrayList<String> recursiveLines, ArrayList<String> mundaneLines, Map<String, Room> rooms, String roomName) {
        var recMap = new char[recursiveLines.size()][recursiveLines.get(0).length()];
        for (int y = 0; y < recursiveLines.size(); y++) {
            for (int x = 0; x < recursiveLines.get(y).length(); x++) {
                recMap[y][x] = recursiveLines.get(y).charAt(x);
            }
        }
        var mundaneMap = new char[mundaneLines.size()][mundaneLines.get(0).length()];
        for (int y = 0; y < mundaneLines.size(); y++) {
            for (int x = 0; x < mundaneLines.get(y).length(); x++) {
                mundaneMap[y][x] = mundaneLines.get(y).charAt(x);
            }
        }

        rooms.put(roomName, new Room(roomName, recMap, mundaneMap));
    }
}
