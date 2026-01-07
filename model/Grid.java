package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import logic.Move;

public class Grid {
    private final int rows, cols;
    private CellType[][] cells;
    private Position start, goal;

    public Grid(int r, int c) {
        rows = r;
        cols = c;
        cells = new CellType[r][c];
        gen();
    }

    public Position getStart() {
        return start;
    }

    public Position getGoal() {
        return goal;
    }

    public CellType getCell(Position p) {
        return cells[p.row][p.col];
    }

    public boolean inBounds(Position p) {
        return p.row >= 0 && p.row < rows && p.col >= 0 && p.col < cols;
    }

    private void gen() {
        Random rand = new Random();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++) {
                int t = rand.nextInt(5); 
                cells[r][c] = t == 0 ? CellType.WALL 
                : t == 1 ? CellType.WEIGHTED 
                : CellType.EMPTY;
                
            }
        start = new Position(0, 0);
        goal = new Position(rows - 1, cols - 1);
        cells[start.row][start.col] = CellType.START;
        cells[goal.row][goal.col] = CellType.GOAL;
    }

    public void printGrid(Position robot) {
        List<Position> possibleMoves = getPossibleMoves(robot); // الحصول على الحركات الممكنة

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Position currentPos = new Position(r, c);
                if (robot.row == r && robot.col == c) {
                    System.out.print("R "); // طباعة الروبوت
                } else if (possibleMoves.contains(currentPos)) {
                    System.out.print("P "); // طباعة الخلايا التي يمكن للروبوت الانتقال إليها
                } else {
                    System.out.print(cells[r][c].getSymbol() + " "); // طباعة باقي الخلايا
                }
            }
            System.out.println();
        }
    }
    public List<Position> getPossibleMoves(Position robot) {
        List<Position> possibleMoves = new ArrayList<>();
        
     
        for (Move move : Move.values()) {
            int newRow = robot.row + move.dr;
            int newCol = robot.col + move.dc;
            Position newPos = new Position(newRow, newCol);
         
            if (inBounds(newPos)) {
                CellType cell = getCell(newPos);
                
                if (cell == CellType.EMPTY ||  cell == CellType.WEIGHTED || cell == CellType.GOAL) {
                    possibleMoves.add(newPos);
                }
            }
        }
        
        return possibleMoves;
    }
    private Position pickRandomEmptyCell() {
        Random rnd = new Random();
        while (true) {
            int r = rnd.nextInt(rows);
            int c = rnd.nextInt(cols);
            if (cells[r][c] == CellType.EMPTY) {
                return new Position(r, c);
            }
        }
    }

}
