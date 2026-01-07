    package logic;

    import java.util.*;
    import model.*;

    public class GameState {
        private final Grid grid;
        private Position robot;
        private int cost = 0;



        // getter for grid
        public Grid getGrid() {
            return grid;
        }

        // setter for robot position
        public void setRobot(Position p) {
            robot = p;
        }


        public GameState(Grid g) {
            grid = g;
            robot = g.getStart();
        }

        public Position getRobot() {
            return robot;
        }

        public boolean isGoal() {
            return robot.equals(grid.getGoal());
        }

        private boolean valid(Position p) {
            return grid.inBounds(p) && grid.getCell(p) != CellType.WALL;
        }

        public List<Move> getMoves() {
            List<Move> m = new ArrayList<>();
            for (Move mv : Move.values()) {
                Position np = robot.move(mv.dr, mv.dc);
                if (valid(np))
                    m.add(mv);
            }
            return m;
        }

        public void apply(Move mv) {
            Position np = robot.move(mv.dr, mv.dc);
            if (!valid(np))
                return;
            robot = np;
            cost += grid.getCell(np) == CellType.WEIGHTED ? 5 : 1;
        }

        public GameState copy() {
            GameState s = new GameState(grid);
            s.robot = this.robot;
            s.cost = this.cost;
            return s;
        }

        public int getCost() {
            return cost;
        }

        public void print() {
            grid.printGrid(robot);
            System.out.println("Cost: " + cost);
        }
    }