import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Chessboard {
    private int size;
    private Chesspiece pieceType;
    private Chesspiece[][] board;
    private int numPieces;

    public Chessboard(int size, Chesspiece pieceType) {
    }

    public Chessboard(String filename) {
    }

    public Chessboard clone() {
    }

    @Override
    public String toString() {
        return pieceType.toString() + "\n" + toStringRowHelper(0) + numPieces + " pieces";
    }

    public String toStringRowHelper(int row) {
        if (row == size) {
            return "";
        }
        return toStringColHelper(row, 0) + "\n" + toStringRowHelper(row + 1);
    }

    public String toStringColHelper(int row, int col) {
        if (col == size) {
            return "";
        }
        return (board[row][col] == null ? "-" : board[row][col].getSymbol()) + toStringColHelper(row, col + 1);
    }

    public int getSize() {
    }

    public Chesspiece getPieceAt(int row, int col) {
    }

    public boolean placePiece(int row, int col) {
    }

    public Chessboard maxNumPieces() {
    }
}
