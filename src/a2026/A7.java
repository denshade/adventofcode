package a2026;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class A7 {
    record Point(int x, int y) {

    }

    static class Node {
        String name;
        Point absoluteLocation;
        Point relativePoint;
        String relativeTo;
        String betweenPointA;
        String betweenPointB;

        boolean isAbsolute() {
            return absoluteLocation != null;
        }
        void setAbsolute(Point p) {
            absoluteLocation = p;
        }

        void setName(String name) {
            this.name = name;
        }

        void setBetween(String pointA, String pointB){
            betweenPointA = pointA;
            betweenPointB = pointB;
        }

        String getName() {
            return name;
        }

        void setRelativeTo(int x, int y, String relativeTo) {
            relativePoint = new Point(x, y);
            this.relativeTo = relativeTo;
        }

        static Node fromString(String s) {
            var n = new Node();
            var name = s.split(" ")[0];
            n.setName(name);
            if (s.contains("from")) {
                var location = s.split(" ")[2];
                var x = Integer.parseInt(location.split(",")[0]);
                var y = Integer.parseInt(location.split(",")[1]);
                var from = s.split(" ")[4];
                n.setRelativeTo(x, y, from);
            }
            if (s.contains("is at")) {
                var location = s.split(" ")[3];
                var x = Integer.parseInt(location.split(",")[0]);
                var y = Integer.parseInt(location.split(",")[1]);
                n.setAbsolute(new Point(x, y));
            }
            if (s.contains("between")) {
                var locationA = s.split(" ")[3];
                var locationB = s.split(" ")[5];
                n.setBetween(locationA, locationB);
            }
            return n;
        }

        boolean tryResolve(Map<String, Node> nodesMap) {
            boolean changed= false;
            if (isAbsolute()) return false;
            if (relativePoint != null) {
                Node node = nodesMap.get(relativeTo);
                if (node == null) {
                    System.out.println("Cannot find "+ relativeTo);
                    return false;
                }
                if (node.isAbsolute()) {
                    setAbsolute(new Point(node.absoluteLocation.x + relativePoint.x, node.absoluteLocation.y + relativePoint.y));
                }
                changed = true;
            }
            if (betweenPointA != null) {
                Node nodeA = nodesMap.get(betweenPointA);
                Node nodeB = nodesMap.get(betweenPointB);
                if (nodeA == null || nodeB == null) {
                    System.out.println(name + " has A:" +nodeA + " vs. B:" +  nodeB);
                    return false;
                }
                if (nodeA.isAbsolute() && nodeB.isAbsolute()) {
                    var maxX1 = Math.max(nodeA.absoluteLocation.x, nodeB.absoluteLocation.x);
                    var minX1 = Math.min(nodeA.absoluteLocation.x, nodeB.absoluteLocation.x);
                    var maxY1 = Math.max(nodeA.absoluteLocation.y, nodeB.absoluteLocation.y);
                    var minY1 = Math.min(nodeA.absoluteLocation.y, nodeB.absoluteLocation.y);
                    setAbsolute(new Point(minX1 + (maxX1 - minX1)/2, minY1 + (maxY1 - minY1)/2));
                }
                changed = true;
            }
            return changed;
        }


    }

    static Map<String, Node> getNetwork(String locations) {
        var network = new HashMap<String, Node>();
        for (String s : locations.split("\n")) {
            var n = Node.fromString(s);
            network.put(n.name, n);
        }
        var nodesToRemove = new ArrayList<String>();
        for (Node node: network.values()) {
            if (node.relativeTo != null && !network.containsKey(node.relativeTo)) {
                nodesToRemove.add(node.name);
            }
            if (node.betweenPointA != null && !network.containsKey(node.betweenPointA)) {
                nodesToRemove.add(node.betweenPointA);
            }
            if (node.betweenPointB != null && !network.containsKey(node.betweenPointB)) {
                nodesToRemove.add(node.betweenPointB);
            }
        }
        for (String nodeName : nodesToRemove) {
            network.remove(nodeName);
        }
        return network;
    }

    static Point findShovel(String locations) {
        var nodesMap = getNetwork(locations);
        while (!nodesMap.get("SHOVEL").isAbsolute()) {
            for (var node : nodesMap.values()) {
                node.tryResolve(nodesMap);
            }
        }
        //Find the first point that is absolute.
        //Find the next point that is relative but can be resolved
        return nodesMap.get("SHOVEL").absoluteLocation;
    }
}
