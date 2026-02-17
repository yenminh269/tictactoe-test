package game;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TicTacToeTest {
    TicTacToe tictactoe;
    @Before
    public void setUp(){
        tictactoe = new TicTacToe();
    }
    //every test is sandwiched between Before and After(tear down)
    @Test
    public void Canary(){
        assertTrue(true);
    }

    @Test
    public void GameWonByNone(){
        assertEquals(TicTacToe.Peg.NONE, tictactoe.winner());
    }

    @Test
    public void placeFirstPeg(){
        assertEquals(TicTacToe.Peg.FIRST, tictactoe.placePeg(0, 1));
    }

    @Test
    public void placeSecondPeg(){
        tictactoe.placePeg(0,2);
        assertEquals(TicTacToe.Peg.SECOND, tictactoe.placePeg(0, 1));
    }

    @Test
    public void PlacePegAtOccupiedPosition(){
        tictactoe.placePeg(2,1);
        assertEquals(TicTacToe.Peg.FIRST, tictactoe.placePeg(2, 1));
    }

    @Test
    public void PlacePegOutOfRange(){
        try{
            tictactoe.placePeg(2,7);
            fail("Expected exception out of bound");
        }catch(IndexOutOfBoundsException i) {
            //:)
        }
    }

    @Test
    public void winByRowMatch(){
        tictactoe.placePeg(0,0);
        tictactoe.placePeg(1,2);
        tictactoe.placePeg(0,1);
        tictactoe.placePeg(1,1);
        tictactoe.placePeg(0,2);
        assertEquals(TicTacToe.Peg.FIRST, tictactoe.checkRowMatch());
    }

    @Test
    public void noWinByRowMatch(){
        tictactoe.placePeg(0,0);
        tictactoe.placePeg(0,1);
        tictactoe.placePeg(0,2);
        tictactoe.placePeg(1,2);
        assertEquals(TicTacToe.Peg.NONE,tictactoe.checkRowMatch());
    }

    @Test
    public void winByColMatch(){
        tictactoe.placePeg(0,0);
        tictactoe.placePeg(0,1);
        tictactoe.placePeg(1,0);
        tictactoe.placePeg(1,1);
        tictactoe.placePeg(0,2);
        tictactoe.placePeg(2,1);
        assertEquals(TicTacToe.Peg.SECOND, tictactoe.checkColMatch());
    }

    @Test
    public void noWinByColMatch(){
        tictactoe.placePeg(0,0);
        tictactoe.placePeg(0,1);
        tictactoe.placePeg(1,0);
        tictactoe.placePeg(1,1);
        tictactoe.placePeg(0,2);
        assertEquals(TicTacToe.Peg.NONE, tictactoe.checkColMatch());
    }

    @Test
    public void winnerReportColMatch(){
        tictactoe = new TicTacToe(){
            @Override
            public Peg checkRowMatch(){
                return Peg.NONE;
            }
            @Override
            public Peg checkColMatch(){
                return Peg.FIRST;
            }
        };
        assertEquals(TicTacToe.Peg.FIRST, tictactoe.winner());
    }

    @Test
    public void winnerReportRowMatch(){
        tictactoe = new TicTacToe(){
            @Override
            public Peg checkRowMatch(){
                return Peg.SECOND;
            }
        };
        assertEquals(TicTacToe.Peg.SECOND, tictactoe.winner());
    }
}
