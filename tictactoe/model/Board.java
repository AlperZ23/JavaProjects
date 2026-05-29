package tictactoe.model;
/**
 * Board for the Tic Tac Toe game.
 */
public class Board {

    public static final int DIM = 9;
    private static final String DELIM = "     ";
    private static final String[] NUMBERING = {" 0 | 1 | 2 ", "---+---+---",
        " 3 | 4 | 5 ", "---+---+---", " 6 | 7 | 8 "};
    private static final String LINE = NUMBERING[1];


    private Piece[] fields;
    public enum Piece {

        EMPTY, BLACK, WHITE;

    }

    public Board() {
        fields = new Piece[DIM * DIM];
        reset();
    }
    /**
     * Creates a deep copy of this field.
     */
    /*@ ensures \result != this;
     ensures (\forall int i; (i >= 0 && i < DIM*DIM); \result.fields[i] == this.fields[i]);
     @*/
    public Board deepCopy() {
        Board board = new Board();
        for (int i = 0; i >= 0 && i < DIM * DIM; i++) {
            board.fields[i] = fields[i];
        }
        return board;

    }

        /**
         * Calculates the index in the linear array of fields from a (row, col)
         * pair.
         * @return the index belonging to the (row,col)-field
         */
    /*@ requires row >= 0 && row < DIM;
    requires col >= 0 && row < DIM;
     @*/
    public int index(int row, int col) {
        return (row * DIM + col);
    }


    /**
     * Returns true if index is a valid index of a field on the board.
     * @return true if 0 <= index < DIM*DIM
     */
    //@ ensures index >= 0 && index < DIM*DIM ==> \result == true;
    public boolean isField(int index) {
        return index >= 0 && index <= ((DIM * DIM) - 1);
    }

    /**
     * Returns true of the (row,col) pair refers to a valid field on the board.
     * @return true if 0 <= row < DIM && 0 <= col < DIM
     */
    //@ ensures row >= 0 && row < DIM && col >= 0 && col < DIM ==> \result == true;
    public boolean isField(int row, int col) {
        return 0 <= row && row < DIM && 0 <= col && col < DIM;
    }

    /**
     * Returns the content of the field i.
     * @param i the number of the field (see NUMBERING)
     * @return the mark on the field
     */
    /*@ requires isField(i);
    ensures \result == Mark.EMPTY || \result == Mark.OO || \result == Mark.XX;
     @*/
    public Piece getField(int i) {
         return fields[i];
    }

    /**
     * Returns the content of the field referred to by the (row,col) pair.
     * @param row the row of the field
     * @param col the column of the field
     * @return the mark on the field
     */
    /*@ requires isField(row, col);
    ensures \result == Mark.EMPTY || \result == Mark.OO || \result == Mark.XX;
     @*/
    public Piece getField(int row, int col) {
        return fields[index(row,col)];
    }

    /**
     * Returns true if the field i is empty.
     * @param i the index of the field (see NUMBERING)
     * @return true if the field is empty
     */
    /*@ requires isField(i);
    ensures getField(i) == Mark.EMPTY ==> \result == true;
     @*/
    public boolean isEmptyField(int i) {
    	 if(fields[i] == Piece.EMPTY){
             return true;
         } else {return false; }
    }



    /**
     * Returns true if the field referred to by the (row,col) pair it empty.
     * @param row the row of the field
     * @param col the column of the field
     * @return true if the field is empty
     */
    /*@ requires isField(row, col);
    ensures getField(row, col) == Mark.EMPTY ==> \result == true;
     @*/
    public boolean isEmptyField(int row, int col) {
        return fields[index(row, col)] == Piece.EMPTY;
    }

    /**
     * Tests if the whole board is full.
     * @return true if all fields are occupied
     */
    //@ ensures (\forall int i; (i >= 0 && i < DIM*DIM); fields[i] == Mark.XX || fields[i] == Mark.OO);
    public boolean isFull() {
        for (int i = 0; i >= 0 && i < DIM * DIM; i++) {
            if (fields[i] == Piece.EMPTY) {
                return false;
            }
        }
        return true;
    }






    public String toString() {
        String s = "";
        for (int i = 0; i < DIM; i++) {
            String row = "";
            for (int j = 0; j < DIM; j++) {
                row += " " + getField(i, j).toString().substring(0, 1).replace("E", " ") + " ";
                if (j < DIM - 1) {
                    row = row + "|";
                }
            }
            s = s + row + DELIM + NUMBERING[i * 2];
            if (i < DIM - 1) {
                s = s + "\n" + LINE + DELIM + NUMBERING[i * 2 + 1] + "\n";
            }
        }
        return s;
    }


    public void reset() {
        for (int i = 0; i < Board.DIM * Board.DIM; i++){
            fields[i]=Piece.EMPTY;
        }

        fields[index((DIM / 2) - 1,(DIM / 2) - 1)] = Piece.WHITE;
        fields[index((DIM / 2) - 1,DIM / 2)] = Piece.BLACK;
        fields[index(DIM / 2,(DIM / 2) - 1)] = Piece.BLACK;
        fields[index(DIM / 2,DIM / 2)] = Piece.WHITE;

    }


    /**
     * Sets the content of field i to the mark m.
     * @param i the field number (see NUMBERING)
     * @param m the mark to be placed
     */
    /*@ requires isField(i);
    ensures getField(i) == m;
     @*/
    public void setField(int i, Piece set) {
        switch (set) {
            case EMPTY:
                fields[i] = Piece.EMPTY;
                break;
            case BLACK:
                fields[i] = Piece.BLACK;
                break;
            case WHITE:
                fields[i] = Piece.WHITE;
                break;
        }
    }

    /**
     * Sets the content of the field represented by
     * the (row,col) pair to the mark m.
     * @param row the field's row
     * @param col the field's column
     * @param m the mark to be placed
     */
    /*@ requires isField(row, col);
    ensures getField(row, col) == m;
     @*/
    public void setField(int row, int col, Piece set) {
        switch (set) {
            case EMPTY:
                fields[index(row,col)] =  Piece.EMPTY;
                break;
            case BLACK:
                fields[index(row,col)] = Piece.BLACK;
                break;
            case WHITE:
                fields[index(row,col)] =  Piece.WHITE;
                break;
        }
    }
}
