package tictactoe.model;

public class TicTacToeMove implements Move{
private int location;
private Mark mark;

    public int getLocation(){
        return location;
    }

    public Mark getMark() {
        return mark;
    }

    public TicTacToeMove(int location, Mark mark){
        this.location=location;
        this.mark=mark;
}


}





