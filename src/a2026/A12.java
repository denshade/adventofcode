package a2026;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class A12 {

    public record Room(String name, char[][] recursiveMap, char[][] mundane) {

    }
    public static List<Room> parseBoards(String lines) {
        var rooms = new ArrayList<Room>();
        var mode = "room";
        var roomName = "";
        var recursiveLines = new ArrayList<String>();
        var mundaneLines = new ArrayList<String>();
        for (var line: lines.split("\n")) {
            if (mode.equals("room") && !line.isEmpty()) {
                var parts = line.split("\"");
                roomName = parts[1];
            }
            if (mode.equals("recursive") && !line.isEmpty()) {
                recursiveLines.add(line);
            }
            if (mode.equals("mundane") && !line.isEmpty()) {
                mundaneLines.add(line);
            }
            if (mode.equals("mundane_exit")) {
                addMap(recursiveLines, mundaneLines, rooms, roomName);
                recursiveLines.clear();
                mundaneLines.clear();
            }

            if (line.isEmpty()) {
                mode = switch (mode) {
                    case "room" -> "recursive";
                    case "recursive" -> "mundane";
                    case "mundane" -> "mundane_exit";
                    case "mundane_exit" -> "room";
                    default -> throw new IllegalStateException("Unexpected value: " + mode);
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
