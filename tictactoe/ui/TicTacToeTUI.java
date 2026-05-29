package tictactoe.ui;



import tictactoe.ai.ComputerPlayer;
import tictactoe.ai.NaiveStrategy;
import tictactoe.ai.SmartStrategy;
import tictactoe.ai.Strategy;
import tictactoe.model.*;

import java.util.Scanner;

public class TicTacToeTUI {

    public void run() {
        Strategy naiv = new NaiveStrategy();
        Strategy smart = new SmartStrategy();

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a name for player 1: ");
        String pname1 = input.nextLine();
        AbstractPlayer player1;
        AbstractPlayer player2;
        if ("-N".equals(pname1)) {
            player1 = new ComputerPlayer(Mark.XX, naiv);
        } else if ("-S".equals(pname1)){
            player1 = new ComputerPlayer(Mark.XX, smart);
        } else {
            player1 = new HumanPlayer(pname1);
        }
        System.out.print("Enter a name for player 2: ");
        String pname2 = input.nextLine();
        if ("-N".equals(pname2)) {
            player2 = new ComputerPlayer(Mark.OO, naiv);
        } else if ("-S".equals(pname2)){
            player2 = new ComputerPlayer(Mark.OO, smart);
        } else {
            player2 = new HumanPlayer(pname2);
        }
        TicTacToeGame game = new TicTacToeGame(player1, player2);

        while (true) {
            boolean continuing = true;
            System.out.println(game.toString());
            while (!game.isGameover()) {
                System.out.println("Enter the cordinates");
                Move m = player1.determineMove(game);
                game.doMove(m);
                System.out.println(game.toString());
                if (!game.isGameover()) {
                    System.out.println("Enter the cordinates");
                    Move m2 = player2.determineMove(game);
                    game.doMove(m2);
                    System.out.println(game.toString());
                }
            }
            System.out.println("Game is over ");
            if (game.getWinner() != null) {
                System.out.println(game.getWinner() + " is the winner!");
            } else {
                System.out.println("It's a draw!");
            }

            while (continuing) {
                System.out.println("Do you want to play another round? (y/n)");
                String another = input.nextLine();
                switch (another) {
                    case ("n"):
                        System.out.println("Goodbye!");
                        System.exit(0);
                    case ("y"):
                        System.out.println("New game incoming!");
                        game.board.reset();
                        continuing = false;
                    default:
                        System.out.println("Enter a valid command!");
                }
            }
        }
    }
    public static void main(String[] args) {
        TicTacToeTUI tic = new TicTacToeTUI();
        tic.run();
    }


}




