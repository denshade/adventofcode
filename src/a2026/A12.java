package a2026;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class A12 {

    public record Room(String name, char[][] recursiveMap, char[][] mundane) {
    }

    public static List<Room> parseBoards(String lines) {
        enum Mode{
            Room, Recursive, Mundane, MundaneExit
        }
        var rooms = new ArrayList<Room>();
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

    private static void addMap(ArrayList<String> recursiveLines, ArrayList<String> mundaneLines, ArrayList<Room> rooms, String roomName) {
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

        rooms.add(new Room(roomName, recMap, mundaneMap));
    }
}
