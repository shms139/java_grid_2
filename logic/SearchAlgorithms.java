package logic;

import java.util.*;
import model.*;

public class SearchAlgorithms {

    public static List<Position> bfs(GameState start) {
        Queue<GameState> q = new LinkedList<>();
        Map<Position, Position> parent = new HashMap<>();
        Set<Position> vis = new HashSet<>();
        q.add(start);
        vis.add(start.getRobot());
        parent.put(start.getRobot(), null);

        while (!q.isEmpty()) {
            GameState cur = q.poll();
            if (cur.isGoal())
                return build(parent, cur.getRobot());
            for (Move mv : cur.getMoves()) {
                GameState nxt = cur.copy();
                nxt.apply(mv);
                Position p = nxt.getRobot();
                if (!vis.contains(p)) {
                    vis.add(p);
                    parent.put(p, cur.getRobot());
                    q.add(nxt);
                }
            }
        }
        return null;
    }

    public static List<Position> dfs(GameState start) {
        Stack<GameState> st = new Stack<>();
        Map<Position, Position> parent = new HashMap<>();
        Set<Position> vis = new HashSet<>();
        st.push(start);
        vis.add(start.getRobot());
        parent.put(start.getRobot(), null);

        while (!st.isEmpty()) {
            GameState cur = st.pop();
            if (cur.isGoal())
                return build(parent, cur.getRobot());
            for (Move mv : cur.getMoves()) {
                GameState nxt = cur.copy();
                nxt.apply(mv);
                Position p = nxt.getRobot();
                if (!vis.contains(p)) {
                    vis.add(p);
                    parent.put(p, cur.getRobot());
                    st.push(nxt);
                }
            }
        }
        return null;
    }

    private static List<Position> build(Map<Position, Position> parent, Position g) {
        List<Position> path = new ArrayList<>();
        while (g != null) {
            path.add(g);
            g = parent.get(g);
        }
        Collections.reverse(path);
        return path;
    }
}