
public class Bishop extends Chesspiece {

    public Bishop() {
        super('B');
    }

    @Override
    public Chesspiece clone() {
        Bishop ret = new Bishop();
        ret.row = this.row;
        ret.col = this.col;
        //dont copy board here
        return ret;
    }

    @Override
    public boolean canCapture() {
        return diagRec(1);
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
}
