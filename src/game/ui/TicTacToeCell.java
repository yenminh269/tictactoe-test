package game.ui;

import javax.swing.*;
import java.awt.*;

public class TicTacToeCell extends JButton {
    public final int row;
    public final int col;
    public TicTacToeCell(int theRow, int theCol){
        row = theRow;
        col = theCol;
        setSize(50,50);
    }
}
