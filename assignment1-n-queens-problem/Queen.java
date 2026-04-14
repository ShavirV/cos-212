
public class Queen extends Chesspiece {

    public Queen() {
        super('Q');
    }

    @Override
    public Chesspiece clone() {
        Queen ret = new Queen();
        ret.row = this.row;
        ret.col = this.col;
        //dont copy board here
        return ret;
    }

    @Override
    public boolean canCapture() {
        return (diagRec(1) || vertCap(1));
    }

    private boolean diagRec(int i) {
        //reached end
        if (board == null || i >= board.getSize()) {
            return false;
        }

        //down right, up left, down left, up right
        if (board.getPieceAt(row + i, col + i) != null
                || board.getPieceAt(row - i, col - i) != null
                || board.getPieceAt(row + i, col - i) != null
                || board.getPieceAt(row - i, col + i) != null) {
            return true;
        }

        return diagRec(i + 1);

    }

    private boolean vertCap(int i) {
        if (board == null || i >= board.getSize()) {
            return false;
        }

        if (board.getPieceAt(row + i, col) != null
                || board.getPieceAt(row - i, col) != null
                || board.getPieceAt(row, col + i) != null
                || board.getPieceAt(row, col - i) != null) {
            return true;
        }

        return vertCap(i + 1);
    }
}
