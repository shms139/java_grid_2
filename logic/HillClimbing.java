package logic;

import java.util.*;
import model.*;

public class HillClimbing {

    public static List<Position> hillClimb(GameState start) {
        Position goal = start.getGrid().getGoal();
        GameState state = start.copy();
        List<Position> path = new ArrayList<>();
        path.add(state.getRobot());

        while (!state.isGoal()) {
            List<Move> moves = state.getMoves();
            if (moves.isEmpty()) break; 

            Move bestMove = null;
            int bestHeuristic = Integer.MAX_VALUE;

            for (Move mv : moves) {
                Position next = state.getRobot().move(mv.dr, mv.dc);
                int h = manhattan(next, goal);
                if (h < bestHeuristic) {
                    bestHeuristic = h;
                    bestMove = mv;
                }
            }

            if (bestMove == null || bestHeuristic >= manhattan(state.getRobot(), goal)) {
                
                break;
            }

            state.apply(bestMove);
            path.add(state.getRobot());
        }



        if (!state.isGoal()) return null; 
        return path;
    }

    private static int manhattan(Position a, Position b) {
        return Math.abs(a.row - b.row) + Math.abs(a.col - b.col);
    }
}
