package tictactoe.model;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static tictactoe.model.Board.DIM;



public class TicTacToeGame implements Game{
    private static int turn=1;
    public Board board;
    public AbstractPlayer player1;
    public AbstractPlayer player2;

public TicTacToeGame(Player player1, Player player2){
    this.board=new Board();
    this.player1= (AbstractPlayer) player1;
    this.player2= (AbstractPlayer) player2;
}

public Board deepCopy(){
    return board.deepCopy();
}
    /**
     * Check if the game is over, i.e., there is a winner or no more moves are available.
     *
     * @return whether the game is over
     */
    @Override
    public boolean isGameover() {
        return board.gameOver();
    }

    /**
     * Query whose turn it is
     *
     * @return the player whose turn it is
     */
    @Override
    public Player getTurn() {
        if (turn%2!=0){
            return player1;
        } else {
            return player2;
        }
    }

    /**
     * Get the winner of the game. If the game is a draw, then this method returns null.
     *
     * @return the winner, or null if no player is the winner or the game is not over
     */
    @Override
    public Player getWinner() {
        if(board.isWinner(XX)){
            turn=1;
            return player1;
        } else if (board.isWinner(OO)){
            turn=1;
            return player2;
        }
        else if(isGameover()){
            turn=1;
            return null;
        }

        return null;

    }

    /**
     * Return all moves that are valid in the current state of the game
     *
     * @return the list of currently valid moves
     */
    @Override
    public List<Move> getValidMoves() {
        List<Move> moveList = new ArrayList<>();
        for (int i=0;i<DIM*DIM; i++){
            if (board.isEmptyField(i)) {
                TicTacToeMove mov=new TicTacToeMove (i, Mark.EMPTY);
                moveList.add(mov);
            }
        }

        return moveList;
    }

    /**
     * Check if a move is a valid move
     *
     * @param move the move to check
     * @return true if the move is a valid move
     */
    @Override
    public boolean isValidMove(Move move) {
        List <Move> tempmove;
        tempmove=getValidMoves();
        for (Move validmoves : tempmove){
            if (((TicTacToeMove)validmoves).getLocation() == ((TicTacToeMove)move).getLocation()){
                return true;
            }
        }
        return false;

    }



    /**
     * Perform the move, assuming it is a valid move.
     *
     * @param move the move to play
     */
    @Override
    public void doMove(Move move) {
       board.setField(((TicTacToeMove) move).getLocation(),((TicTacToeMove) move).getMark());
       turn++;
    }
    public String toString() {
       return this.board.toString();

    }

    public void setBoard(Board board){
        this.board=board;
    }
}


