package tiktaktoe;


import java.util.Scanner;

public class HumanPlayer extends AbstractPlayer {
    /**
     * Creates a new Player object.
     *
     * @param name of the player
     */
    public HumanPlayer(String name) {
        super(name);
    }

    /**
     *
     * @param game the current game.
     * @return the move if it is valid
     */

    @Override
    public Move determineMove(Game game) {
        System.out.print("Enter the index number: ");
        Scanner pInput = new Scanner(System.in);
        boolean status = true;
        while (status) {
            int index = pInput.nextInt();
            if (game.isTurn()) {
                if (game.isValidMove(new TicTacToeMove(Mark.XX, index))) {
                    status = false;
                    return (new TicTacToeMove(Mark.XX, index));
                }
            }
            if (game.isTurn() == false) {
                if (game.isValidMove(new TicTacToeMove(Mark.OO, index))) {
                    status = false;
                    return (new TicTacToeMove(Mark.OO, index));
                }
            } else {
                System.out.print("Please enter a valid index number: ");
            }
        }
        return null;
    }
}