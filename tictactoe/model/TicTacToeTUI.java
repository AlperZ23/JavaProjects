package ss.tictactoe.ui;

import ss.tictactoe.ai.ComputerPlayer;
import ss.tictactoe.ai.NaiveStrategy;
import ss.tictactoe.ai.SmartStrategy;
import ss.tictactoe.model.*;

import java.util.Scanner;

public class TicTacToeTUI {
    public void runHumanMode() {
        AbstractPlayer pX = modeSelection1(Mark.XX);
        AbstractPlayer pO = modeSelection1(Mark.OO);
        TicTacToeGame toeGame = new TicTacToeGame(pX, pO);
        System.out.println(toeGame.board());
        while (!toeGame.isGameover()) {
            TicTacToeMove xP1 = (TicTacToeMove) pX.determineMove(toeGame);
            toeGame.doMove(xP1);
            System.out.print("***************************");
            System.out.println("\n"+toeGame.board());
            if (toeGame.getWinner() != null) {
                System.out.println("Congratulations " + pX + " you are the winner!!");
                if (desicion()) {
                    toeGame.doMove(new TicTacToeMove(Mark.EMPTY, 0));
                    toeGame.boardReset();
                    continue;
                } else {
                    break;
                }
            }
            if (toeGame.isGameover()) {
                System.out.println("The game is draw!");
                if (desicion()) {
                    toeGame.doMove(new TicTacToeMove(Mark.EMPTY, 0));
                    toeGame.boardReset();
                    continue;
                } else {
                    break;
                }
            }
            TicTacToeMove oP1 = (TicTacToeMove) pO.determineMove(toeGame);
            toeGame.doMove(oP1);
            System.out.print("***************************");
            System.out.println("\n"+toeGame.board());

            if (toeGame.getWinner() != null) {
                System.out.println("Congratulations " + pO + " you are the winner!!");
                if (desicion()) {
                    toeGame.doMove(new TicTacToeMove(Mark.EMPTY, 0));
                    toeGame.boardReset();
                } else {
                    break;
                }
            }
        }
    }
    public boolean desicion() {
        Scanner desc = new Scanner(System.in);
        System.out.print("Would you like to play one more time(Y/N)? ");
        String uInput = desc.nextLine().toUpperCase();
        if (uInput.equals("Y")) {
            return true;
        } else return false;
    }

    public static void main(String[] args) {
        TicTacToeTUI tuiGame = new TicTacToeTUI();
        tuiGame.runHumanMode();
    }

    public AbstractPlayer modeSelection1(Mark mark) {
        Scanner user = new Scanner(System.in);
        System.out.print("Please type (-N) to play with naive strategy\nPlease type (-S) to play with smart strategy\nPlease type to play in human mode\n\n");
        System.out.print("Enter your choice: ");
        String selection1 = user.nextLine().toUpperCase();
        if (selection1.equals("-N")) {
            AbstractPlayer pX = new ComputerPlayer(mark, new NaiveStrategy());
            return pX;

        }
        if (selection1.equals("-S")) {
            AbstractPlayer pX = new ComputerPlayer(mark, new SmartStrategy());
            return pX;
        } else {
            AbstractPlayer pX = new HumanPlayer(selection1);
            return pX;
        }
    }
}