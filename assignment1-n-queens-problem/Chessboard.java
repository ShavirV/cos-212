
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
//i did this entire assignment veryh much drunk so i dont even expect it to compile ngl

public class Chessboard {

    private int size;
    private Chesspiece pieceType;
    private Chesspiece[][] board;
    private int numPieces;

    public Chessboard(int size, Chesspiece pieceType) {
        this.size = (size >= 0 && size < 5) ? size : 0; //size restriction
        //this.size = size; //remove restriction
        this.pieceType = pieceType;
        this.board = new Chesspiece[this.size][this.size];
        this.numPieces = 0;
    }

    public Chessboard(String filename) {
        try {
            File open = new File(filename);
            Scanner fscan = new Scanner(open);
            //get datta 
            size = Integer.parseInt(fscan.nextLine());
            size = (size >= 0 && size < 5) ? size : 0; //restrict size

            switch (fscan.nextLine().trim()) {
                case "Rook":
                    this.pieceType = new Rook();
                    break;
                case "Bishop":
                    this.pieceType = new Bishop();
                    break;
                default:
                    this.pieceType = new Queen();
                    break;
            }
            //handle the placement recursively
            board = new Chesspiece[size][size];
            numPieces = 0; //added now maybe issue
            this.place(fscan);
            fscan.close(); //forgot this is just good practice

        } catch (FileNotFoundException ex) {
            size = 0;
            //numPieces = 0; added and didnt submit with this, trying to fix nullpointer in tostring
            //i missed the above line maybe i screwed that up
            pieceType = new Queen();
            board = new Chesspiece[0][0];
            numPieces = 0; //also added now maybe also issue
        }
    }

    //helper function to place pieces becuase iteration bad :(
    private void place(Scanner fscan) {
        //end of file, stop trying to scan
        if (!fscan.hasNextLine()) {
            return;
        }
        //get row and col since theyre split by a space
        String[] parts = fscan.nextLine().split(" ");
        int row = Integer.parseInt(parts[0]);
        int col = Integer.parseInt(parts[1]);
        this.placePiece(row, col);
        //my dumbass made a recursive function to not add the recursive bit
        place(fscan);
    }

    public Chessboard clone() {
        Chessboard newBoard = new Chessboard(this.size, this.pieceType);
        newBoard.numPieces = this.numPieces; // Copy the piece count
        newBoard.board = new Chesspiece[size][size];
        this.clonePieces(0, 0, newBoard);
        return newBoard;
    }

    private void clonePieces(int i, int j, Chessboard clone) {
        //end of board (outer loop terminate)
        if (i >= size) {
            return;
        }
        //end of inner loop, go to new row
        if (j >= size) {
            clonePieces(i + 1, 0, clone);
            return;
        }
        //clone current index
        if (board[i][j] != null) {
            clone.board[i][j] = board[i][j].clone();
            clone.board[i][j].placePiece(clone, i, j);
        }
        //next column in row
        clonePieces(i, j + 1, clone);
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
        return size;
    }

    public Chesspiece getPieceAt(int row, int col) {
        //invalid input
        if (row < 0 || col < 0 || row >= size || col >= size) {
            return null;
        }
        return board[row][col];
    }

    //these 2 are cooking me 
    public boolean placePiece(int row, int col) {
        //invalid input
        if (row < 0 || col < 0 || row >= size || col >= size
                || getPieceAt(row, col) != null) {
            return false;
        }
        //clone the piece
        //first get piecetype (instanceof checks type)
        //or this might work
        Chesspiece toPlace = pieceType.clone();
        //place it temporarily and remove if it can capture
        toPlace.placePiece(this, row, col);

        if (toPlace.canCapture()) {
            toPlace.removePiece();
            return false;
        }
        board[row][col] = toPlace;
        numPieces++;
        return true;
    }

    public Chessboard maxNumPieces() {
        //start at top left, cols then rows
        return recMax(0, 0, this.clone());
    }

    private Chessboard recMax(int i, int j, Chessboard currentBest) {
        //conditions to stop
        if (i >= size) {
            return currentBest;
        }
        if (j >= size) {
            //go to next row
            return recMax(i + 1, 0, currentBest);
        }

        //clone current board
        Chessboard newBoard = this.clone();

        //try to place (empty should be handled by place function)
        if (newBoard.placePiece(i, j)) {
            Chessboard result = newBoard.recMax(i, j + 1, newBoard);
            //more pieces in new?
            if (result.numPieces > currentBest.numPieces) {
                currentBest = result;
            }
        } else {
            //backtrack
            newBoard.board[i][j] = null;
            newBoard.numPieces--;
        }
        return recMax(i, j + 1, currentBest);
    }
}
