package model;

public enum CellType {
    START('S'), GOAL('G'), EMPTY('.'), WALL('#'), WEIGHTED('W'), ROBOT('R');

    private final char symbol;

    CellType(char s) {
        symbol = s;
    }

    public char getSymbol() {
        return symbol;
    }
}