public abstract class Chesspiece {
    protected char symbol;
    protected int row;
    protected int col;
    protected Chessboard board;

    public Chesspiece(char symbol) {
    }

    public abstract Chesspiece clone();

    public String toString() {
        return symbol + "[" + row + "," + col + "]";
    }

    public char getSymbol() {
    }

    public void placePiece(Chessboard board, int row, int col) {
    }

    public void removePiece() {
    }

    public abstract boolean canCapture();
}
