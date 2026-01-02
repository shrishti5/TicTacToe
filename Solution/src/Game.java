import java.util.Scanner;

public class Game {
    Player player1;
    Player player2;
    Board board;
    GameStatus gameStatus;

    Game(Player player1, Player player2, Board board){
        this.player1=player1;
        this.player2=player2;
        this.board=board;
        this.gameStatus=GameStatus.IN_PROGRESS;
        play(board, player1, player2);
    }

    public void play(Board board, Player player1, Player player2){

        Player currentPlayer = player1;
        while(gameStatus == GameStatus.IN_PROGRESS){
            //print board
            board.print();

            //input move
            System.out.println(currentPlayer.getName() + " , enter the move coordinates: ");
            Scanner scanner = new Scanner(System.in);
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            //validate move
            if(board.isValidMove(x, y)){

                //make move
                board.makeMove(currentPlayer, x, y);

                //check game status
                if(board.checkStatus() == GameStatus.WIN){
                    gameStatus = GameStatus.WIN;
                    board.print();
                    System.out.println(currentPlayer.getName() + " Wins!");
                }
                else if(board.checkStatus() == GameStatus.DRAW){
                    gameStatus = GameStatus.DRAW;
                    board.print();
                    System.out.println("Game Draw!");
                }
                else {
                    if(currentPlayer == player1) currentPlayer=player2;
                    else currentPlayer=player1;
                }
            }
            else{
                System.out.println("Invalid Move! Enter again: ");
            }

        }
    }

}
