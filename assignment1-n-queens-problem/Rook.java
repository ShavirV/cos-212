
public class Rook extends Chesspiece {

    public Rook() {
        super('R');
    }

    @Override
    public Chesspiece clone() {
        Rook ret = new Rook();
        ret.row = this.row;
        ret.col = this.col;
        return ret;
    }

    @Override
    public boolean canCapture() {
        return vertCap(1);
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
