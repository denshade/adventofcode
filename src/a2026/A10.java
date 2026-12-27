package a2026;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static a2026.A10.TER_TYPE.*;

public class A10
{
    record Point(int x, int y) {}
    enum Movement {
        UP, DOWN, RIGHT, LEFT
    }
    enum TER_TYPE {
        BOT, OPEN, CRYST, GOAL
    }
    static class Map {
        TER_TYPE[][] terrain;
        int[][] distanceMap;
        public Map(TER_TYPE[][] terrain) {
            this.terrain = terrain;
            distanceMap = new int[terrain.length][terrain[0].length];
            for (int y = 0; y < distanceMap.length; y++) {
                for (int x = 0; x < distanceMap[0].length; x++) {
                    distanceMap[y][x] = Integer.MAX_VALUE;
                }
            }
        }

        public int minimalNeighbour(int y, int x) {
            var up = y - 1 < 0? Integer.MAX_VALUE : distanceMap[y - 1][x];
            var down = y + 1 >= distanceMap.length ? Integer.MAX_VALUE : distanceMap[y + 1][x];
            var left = x - 1 < 0 ? Integer.MAX_VALUE : distanceMap[y][x - 1];
            var right = x + 1 >= distanceMap[0].length ? Integer.MAX_VALUE : distanceMap[y][x + 1];
            return Math.min(up, Math.min(down, Math.min(left, right)));
        }

        public List<Point> getBots() {
            var points = new ArrayList<Point>();
            for (int y = 0; y < terrain.length; y++) {
                for (int x = 0; x < terrain[0].length; x++) {
                    if (terrain[y][x] == BOT) {
                        points.add(new Point(x, y));
                    }
                }
            }
            return points;
        }

        public List<Point> getGoals() {
            var points = new ArrayList<Point>();
            for (int y = 0; y < terrain.length; y++) {
                for (int x = 0; x < terrain[0].length; x++) {
                    if (terrain[y][x] == GOAL) {
                        points.add(new Point(x, y));
                    }
                }
            }
            return points;
        }

        public static Map fromString(String map) {
            var lines = map.split("\n");
            TER_TYPE[][] terrain = new TER_TYPE[lines.length][lines[0].length()];
            int y = 0;
            for (String line: map.split("\n")) {
                int x = 0;
                for (char element: line.toCharArray()) {
                    terrain[y][x] = switch (element) {
                        case '@' -> BOT;
                        case '#' -> CRYST;
                        case '.' -> OPEN;
                        case 'S' -> GOAL;
                        default -> OPEN;
                    };
                    x++;
                }
                y++;
            }
            return new Map(terrain);
        }
    }

    static List<Map> parseMaps(String mapLines) {
        var maps = new ArrayList<Map>();
        var mapSoFar = new StringBuilder();
        for (String line: mapLines.split("\n")) {
            if (line.isBlank()) {
                maps.add(Map.fromString(mapSoFar.toString()));
                mapSoFar = new StringBuilder();
            } else {
                mapSoFar.append(line);
                mapSoFar.append('\n');
            }
        }
        maps.add(Map.fromString(mapSoFar.toString()));
        return maps;
    }

    static void updateMinimalMoves(Map map, List<Point> startPoints) {
        //paint every point with the least amount of moves.
        for (Point p : startPoints) {
            map.distanceMap[p.y][p.x] = 0;
        }
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int y = 0; y < map.distanceMap.length;y++) {
                for (int x = 0; x < map.distanceMap[0].length;x++) {
                    if (map.terrain[y][x] == OPEN || map.terrain[y][x] == GOAL) {
                        var minimalMoves = map.minimalNeighbour(y, x);
                        if (minimalMoves < 1000000 && map.distanceMap[y][x] > minimalMoves + 1) {
                            map.distanceMap[y][x] = minimalMoves + 1;
                            changed = true;
                        }
                    }
                }
            }
        }
    }

    static long minimalMoves(Map map) {
        long sum = 0;
        updateMinimalMoves(map, map.getBots());
        for (var goalPoint: map.getGoals()) {
            var dist = map.distanceMap[goalPoint.y][goalPoint.x];
            if (dist > 10000 || dist < 0) {
                System.out.println(dist);
            } else {
                sum += dist;
            }
        }
        return sum;
    }
    static BigInteger solve(List<Map> maps) {
        var current = BigInteger.ONE;
        for (var map : maps) {
            current = current.multiply(BigInteger.valueOf(minimalMoves(map)));
        }
        return current;
    }
}
