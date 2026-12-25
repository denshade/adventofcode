package a2026;

import java.util.*;
import java.util.stream.Collectors;

public class A6 {
    record Node(int number, Set<Integer> connected) {
        boolean isCorner() {
            return connected.size() == 2;
        }
    }

    public static Node parseLine(String line){
        var pieces = line.split("-");
        var victims = pieces[1].split(",");
        return new Node(Integer.parseInt(pieces[0]), new HashSet<>(Arrays.stream(victims).map(Integer::parseInt).collect(Collectors.toSet())));
    }

    public static Map<Integer, Node> parseNetwork(String[] lines){
        Map<Integer, Node> nodes = new HashMap<>();
        for (String line: lines) {
            var n = parseLine(line);
            nodes.putIfAbsent(n.number, n);
            nodes.get(n.number).connected.addAll(n.connected);
            for (var connectedNum : n.connected) {
                if (!nodes.containsKey(connectedNum)) {
                    nodes.put(connectedNum, new Node(connectedNum, new HashSet<>(Set.of(n.number))));
                } else {
                    nodes.get(connectedNum).connected.add(n.number);
                }
            }
        }
        return nodes;
    }

    public static Set<Integer> getCorners(Map<Integer, Node> network) {
        return network.values().stream().filter(Node::isCorner).map(e -> e.number).collect(Collectors.toSet());
    }

    public static int[][] buildMap(Map<Integer, Node> network) {
        int l = network.size();
        int square = (int)Math.sqrt(l);
        int[][] map = new int[square][square];
        var corner = getCorners(network).iterator().next();
        map[0][0] = corner;
        return buildMap(network, square, map);
    }

    private static int[][] buildMap(Map<Integer, Node> network, int square, int[][] map) {
        for (int y = 0; y < square; y++) {
            for (int x = 0; x < square; x++) {
                if (map[y][x] != 0) continue;
                //Get possible solutions around the current position.
                var solutions = getPossibleOptions(map, y, x, network);
                if (solutions.isEmpty()) {
                    return null;
                }
                if (solutions.size() == 1) {
                    map[y][x] = solutions.iterator().next();
                } else {
                    for (var solution : solutions) {
                        var clonedMap = clone(map);
                        clonedMap[y][x] = solution;
                        var v = buildMap(network, square, clonedMap);
                        if (v != null) {
                            return v;
                        }
                    }
                }
            }
        }
        return map;
    }

    public static int[][] clone(int[][] map) {
        return Arrays.stream(map).map(int[]::clone).toArray(int[][]::new);

    }

    public static Set<Integer> getPossibleOptions(int[][] map, int y, int x, Map<Integer, Node> network) {
        List<Set<Integer>> solutions = new ArrayList<>(4);
        //find the set of solutions top, left, bottom and right. and intersect.
        if (y - 1 >= 0) {
            if (map[y - 1][x] != 0) {
                solutions.add(new HashSet<>(network.get(map[y - 1][x]).connected));
            }
        }
        if (y + 1 < map.length) {
            if (map[y + 1][x] != 0) {
                solutions.add(new HashSet<>(network.get(map[y + 1][x]).connected));
            }
        }
        if (x - 1 >= 0) {
            if (map[y][x - 1] != 0) {
                solutions.add(new HashSet<>(network.get(map[y][x - 1]).connected));
            }
        }
        if (x + 1 < map[y].length) {
            if (map[y][x + 1] != 0) {
                solutions.add(new HashSet<>(network.get(map[y][x + 1]).connected));
            }
        }
        if (solutions.isEmpty()) {
            return Set.of();
        }
        //Filter out if the solution is already in the matrix.
        var result = solutions.get(0);
        for (Set s : solutions) {
            result.retainAll(s);
        }

        for (int cy = 0; cy < map.length; cy++)
            for (int cx = 0; cx < map.length; cx++) {
                result.remove(map[cy][cx]);
        }
        return result;
    }
}
