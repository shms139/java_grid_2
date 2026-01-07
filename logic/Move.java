package logic;

import model.Position;
public enum Move {
    UP(-1, 0), DOWN(1, 0), LEFT(0, -1), RIGHT(0, 1);

    public final int dr, dc;

    Move(int dr, int dc) {
        this.dr = dr;
        this.dc = dc;
    }
    public static Move fromPositions(Position from, Position to) {
        int dr = to.row - from.row;
        int dc = to.col - from.col;
    
        for (Move mv : Move.values()) {
            if (mv.dr == dr && mv.dc == dc) {
                return mv;
            }
        }
        return null; 
    }
    
}