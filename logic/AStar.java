package logic;

import java.util.*;
import model.*;

public class AStar {

    private static class Node {
        Position pos;
        int g;
        int f;

        Node(Position pos, int g, int f) {
            this.pos = pos;
            this.g = g;
            this.f = f;
        }
    }

    public static List<Position> aStar(GameState start) {

        Position startPos = start.getRobot();
        Position goal = start.getGrid().getGoal();

        PriorityQueue<Node> open =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.f));

        Map<Position, Integer> bestG = new HashMap<>();
        Map<Position, Position> parent = new HashMap<>();

        open.add(new Node(startPos, 0, heuristic(startPos, goal)));
        bestG.put(startPos, 0);
        parent.put(startPos, null);

        while (!open.isEmpty()) {

            Node current = open.poll();
            Position pos = current.pos;

            if (pos.equals(goal)) {
                return buildPath(parent, pos);
            }

            GameState state = new GameState(start.getGrid());
            state.setRobot(pos);

            for (Move mv : state.getMoves()) {

                Position next = pos.move(mv.dr, mv.dc);

                int moveCost =
                        state.getGrid().getCell(next) == CellType.WEIGHTED ? 5 : 1;

                int newG = bestG.get(pos) + moveCost;

                if (!bestG.containsKey(next) || newG < bestG.get(next)) {
                    bestG.put(next, newG);
                    parent.put(next, pos);
                    int f = newG + heuristic(next, goal);
                    open.add(new Node(next, newG, f));
                }
            }
        }

        return null;
    }

    private static int heuristic(Position a, Position b) {
        return Math.abs(a.row - b.row) + Math.abs(a.col - b.col);
    }

    private static List<Position> buildPath(
            Map<Position, Position> parent, Position goal) {

        List<Position> path = new ArrayList<>();
        while (goal != null) {
            path.add(goal);
            goal = parent.get(goal);
        }
        Collections.reverse(path);
        return path;
    }
}
