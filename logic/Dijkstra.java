package logic;

import java.util.*;
import model.*;

public class Dijkstra {

    // Simple Dijkstra method
    public static List<Position> dijkstra(GameState start) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.cost));
        Map<Position, Integer> dist = new HashMap<>();
        Map<Position, Position> parent = new HashMap<>();

        Position startPos = start.getRobot();
        pq.add(new Node(startPos, 0));
        dist.put(startPos, 0);
        parent.put(startPos, null);

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            Position pos = current.pos;
            int costSoFar = current.cost;

            // Goal check
            if (pos.equals(start.getGrid().getGoal())) {
                return buildPath(parent, pos);
            }

            // Create temporary GameState at current position
            GameState state = new GameState(start.getGrid());
            state.setRobot(pos);

            for (Move mv : state.getMoves()) {
                Position next = state.getRobot().move(mv.dr, mv.dc);
                int moveCost = state.getGrid().getCell(next) == CellType.WEIGHTED ? 5 : 1;
                int newCost = costSoFar + moveCost;

                if (!dist.containsKey(next) || newCost < dist.get(next)) {
                    dist.put(next, newCost);
                    parent.put(next, pos);
                    pq.add(new Node(next, newCost));
                }
            }
        }

        return null; // no path found
    }

    // Build path from parent map
    private static List<Position> buildPath(Map<Position, Position> parent, Position goal) {
        List<Position> path = new ArrayList<>();
        Position p = goal;
        while (p != null) {
            path.add(p);
            p = parent.get(p);
        }
        Collections.reverse(path);
        return path;
    }

    // Node class for priority queue
    private static class Node {
        Position pos;
        int cost;

        Node(Position pos, int cost) {
            this.pos = pos;
            this.cost = cost;
        }
    }
}
