public class TicTacToeDemo {
    public static void main(String[] args) {
        Player player1 = new Player("Shri", Symbol.X);
        Player player2 = new Player("Dri", Symbol.O);

        Board board = new Board(3);

        new Game(player1, player2, board);
    }

}
