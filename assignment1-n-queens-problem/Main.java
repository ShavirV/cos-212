// Output for this Main is given in output.txt

public class Main {

    public static void main(String[] args) {
        Chessboard board1 = new Chessboard(4, new Queen());
        System.out.println(board1.maxNumPieces());
        System.out.println("======================================");
        Chessboard board2 = new Chessboard("initialState.txt");
        System.out.println(board2.maxNumPieces());
        System.out.println("======================================");
        Chessboard board3 = new Chessboard(4, new Bishop());
        System.out.println(board3.maxNumPieces());
        System.out.println("======================================");
        Chessboard board4 = new Chessboard("init.txt");
        System.out.println(board4.maxNumPieces());
        System.out.println("======================================");
        Chessboard board5 = new Chessboard("empty.txt");
        System.out.println(board5.maxNumPieces());
        System.out.println("======================================");
        //board that does not exist
        Chessboard board6 = new Chessboard("dne.txt");
        System.out.println(board6.maxNumPieces());
    }
}
