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
}
