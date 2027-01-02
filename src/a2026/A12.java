package a2026;

import java.math.BigInteger;
import java.util.*;

public class A12 {

    public static final int RECURSIONS = 10;

    record Point(long y, long x) {
        public static Point right(Point current) {
            return new Point(current.y, current.x + 1);
        }
        public static Point left(Point current) {
            return new Point(current.y, current.x - 1);
        }
        public static Point up(Point current) {
            return new Point(current.y - 1, current.x);
        }
        public static Point down(Point current) {
            return new Point(current.y + 1, current.x);
        }
    }

    public record Room(String name, char[][] recursiveMap, char[][] mundane) {
        public int mapLength() {
            return mundane.length;
        }
    }

    public static char recurse(Map<String, Room> rooms, long y, long x, int recursionsLeft) {
        return recurse(rooms, rooms.get("T"), y, x, recursionsLeft);
    }

    public static char getValueAt(Map<String, Room> rooms, Point point) {
        return recurse(rooms, rooms.get("T"), point.y, point.x, RECURSIONS);
    }

    public static char recurse(Map<String, Room> rooms, Room currentRoom, long y, long x, int recursionsLeft) {
        if (y < 0 || x < 0) {
            return '#';
        }
        if (recursionsLeft == 0) {
            return currentRoom.mundane[(int)y][(int)x];
        }
        var divisor = BigInteger.valueOf(currentRoom.mapLength()).pow(recursionsLeft).longValue(); //9765625
        if (divisor != 9765625 && recursionsLeft == RECURSIONS) {
            throw new RuntimeException("Invalid");
        }
        var cy = (int)(y / divisor);
        var cx = (int)(x / divisor);
        var nextRoom = rooms.get(String.valueOf(currentRoom.recursiveMap[cy][cx]));
        return recurse(rooms, nextRoom, y % (int)divisor, x % (int)divisor, recursionsLeft - 1);
    }

    public static long search(Map<String, Room> rooms) {
        var roomLength = rooms.get("T").mapLength();
        long maxSize = BigInteger.valueOf(roomLength).pow(RECURSIONS).longValue();
        for (long y = 0; y < maxSize; y++) {
            if (recurse(rooms, y, 0, RECURSIONS) == '.') {
                var res = search(rooms, y, 0);
                if (res.isPresent()) {
                    return res.get();
                }
            }
        }
        return 0;
    }
    public static Optional<Long> search(Map<String, Room> rooms, long cy, long cx) {
        var p = new Point(cy, cx);
        HashSet<Point> history = new HashSet<>();
        history.add(p);
        return search(rooms, new Point(cy, cx), history, 0);
    }

    public static Optional<Long> search(Map<String, Room> rooms, Point current, Set<Point> history, long steps) {
        var roomLength = rooms.get("T").mapLength();
        var roomLengthPow =  BigInteger.valueOf(roomLength).pow(RECURSIONS).subtract(BigInteger.ONE); // BigInteger.valueOf(9765625);

        long best = Long.MAX_VALUE;
        while (BigInteger.valueOf(current.x).compareTo(roomLengthPow) < 0) {
            var rightPoint = Point.right(current);
            var leftPoint = Point.left(current);
            var upPoint = Point.up(current);
            var downPoint = Point.down(current);
            var options = new ArrayList<Point>();
            for (Point p : List.of(rightPoint, leftPoint, upPoint, downPoint)) {
                if (history.contains(p)) continue;
                if (getValueAt(rooms, p) == '#') continue;
                options.add(p);
            }

            if (options.isEmpty()) {
                return Optional.empty();
            }
            if (options.size() == 1) {
                Point option = options.getFirst();
                history.add(option);
                current = new Point(option.y, option.x);
                steps++;
            } else {
                for (var option : options) {
                    var newHistory = new HashSet<>(history);
                    newHistory.add(option);
                    var res = search(rooms, option, newHistory, steps + 1);
                    if (res.orElse(Long.MAX_VALUE) < best) {
                        best = res.get();
                    }
                }
                return best < Long.MAX_VALUE ? Optional.of(best) : Optional.empty();
            }
        }
        return Optional.of(steps);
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
        var recMap = new char[recursiveLines.size()][recursiveLines.getFirst().length()];
        for (int y = 0; y < recursiveLines.size(); y++) {
            for (int x = 0; x < recursiveLines.get(y).length(); x++) {
                recMap[y][x] = recursiveLines.get(y).charAt(x);
            }
        }
        var mundaneMap = new char[mundaneLines.size()][mundaneLines.getFirst().length()];
        for (int y = 0; y < mundaneLines.size(); y++) {
            for (int x = 0; x < mundaneLines.get(y).length(); x++) {
                mundaneMap[y][x] = mundaneLines.get(y).charAt(x);
            }
        }

        rooms.put(roomName, new Room(roomName, recMap, mundaneMap));
    }
}
