package logic;

import java.util.*;
import model.Position;


public class UCS {

    public static List<Position> ucs(GameState startState) {

        PriorityQueue<GameState> pq = new PriorityQueue<>(Comparator.comparingInt(GameState::getCost));

        Map<Position, Position> parent = new HashMap<>();

        Map<Position, Integer> bestCost = new HashMap<>();



        pq.add(startState);

        parent.put(startState.getRobot(), null);
        
        bestCost.put(startState.getRobot(), 0);



        while (!pq.isEmpty()) {
            GameState current = pq.poll();

            Position pos = current.getRobot();
        
            int curCost = current.getCost();

        
            if (current.isGoal()) {
                return build(parent, pos);
            }


            for (Move mv : current.getMoves()) {

                GameState next = current.copy();
            
                next.apply(mv);
            
                Position np = next.getRobot();
            
                int nextCost = next.getCost();

            
            
                if (!bestCost.containsKey(np) || nextCost < bestCost.get(np)) {
            
                    bestCost.put(np, nextCost);
            
                    parent.put(np, pos);
            
                    pq.add(next);
                }
            }
        }

        return null;
            }

    private static List<Position> build(Map<Position, Position> parent, Position goal) {
        
        List<Position> path = new ArrayList<>();
        
        while (goal != null) {
        
            path.add(goal);
        
            goal = parent.get(goal);
        
        }
        
        Collections.reverse(path);
        
        return path;
    }
}
