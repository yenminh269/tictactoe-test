package game;

public class TicTacToe {
    private final int SIZE = 3;
    private Peg[][] cells = new Peg[SIZE][SIZE];
    private Peg currentPeg;

    public Peg checkColMatch() {
        Peg tempPeg;
        for(int i =0; i < SIZE; i++){
            tempPeg = cells[0][i];
            for(int j = 0; j < SIZE; j++){
                if(cells[j][i] != tempPeg){
                    break;
                }else{
                    tempPeg = cells[j][i];
                    if(j + 1 == SIZE){
                        return tempPeg;
                    }
                }
            }
        }
        return Peg.NONE;
    }

    public enum Peg {NONE,FIRST, SECOND};

    public Peg checkRowMatch() {
        Peg tempPeg;
        for(int i =0; i < SIZE; i++){
            tempPeg = cells[i][0];
            for(int j = 0; j < SIZE; j++){
                if(cells[i][j] != tempPeg){
                    break;
                }else{
                    tempPeg = cells[i][j];
                    if(j + 1 == SIZE){
                        return tempPeg;
                    }
                }
            }
        }
        return Peg.NONE;
    }

    public TicTacToe(){
        for(int i =0; i < SIZE; i++){
            for(int j = 0; j < SIZE; j++){
                cells[i][j] = Peg.NONE;
            }
        }
        currentPeg = Peg.FIRST;
    }
    public Peg winner(){
        Peg winner = checkRowMatch();
        if(winner != Peg.NONE){
            return winner;
        }
        winner = checkColMatch();
        if(winner != Peg.NONE){
            return winner;
        }
        return Peg.NONE;
    }

    public Peg placePeg(int row, int col){
        if(cells[row][col] == Peg.NONE){
            cells[row][col] = currentPeg;
            currentPeg = togglePeg();
        }
        return cells[row][col];

    }

    private Peg togglePeg() {
        currentPeg = (currentPeg == Peg.FIRST) ? Peg.SECOND : Peg.FIRST;
        return currentPeg;
    }
}
