package towerDefense;


//package towerDefense;




import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import towerDefense.bloon.Bloon;

// import static org.junit.Assert.assertFalse;

import towerDefense.board.*;
import towerDefense.tower.Tower;
import towerDefense.tower.projectileTower.BombTower;
import towerDefense.tower.projectileTower.DartTower;
import towerDefense.tower.projectileTower.GorillaTower;
import towerDefense.tower.projectileTower.MonkeyTower;

public class GameTest {
    
    Board board;
    Game game;
    Bloon b1;
    Bloon b2;
    Bloon b3;
    Bloon b4;
    Tower t1;
    Tower t2;
    Tower t3;
    Tower t4;

    

    @BeforeEach
    public void before() throws InvalidBoardException, InvalidPositionException{

        board = new RandomPathBoard(6, 6);
        board.generatePath();
        game = new Game(board);
        List<PathCell> path = board.getPath()[0];
        b1 = new Bloon(2, 2, path);
        b2 = new Bloon(1, 1, path);
        b3 = new Bloon(2, 1, path);
        b4 = new Bloon(1, 2, path);
        t1 = new BombTower(new Cell(0, 0));
        t2 = new DartTower(new Cell(0, 5));
        t3 = new GorillaTower(new Cell(5, 0));
        t4 = new MonkeyTower(new Cell(5, 5));
        
    }


    @Test
    public void testGetters() throws InvalidBoardException{

        assert(game.getBoard() instanceof Board);
        assertFalse(!game.getTowers().isEmpty());

    }

    @Test
    public void testAddBloons(){
        game.addBloons(b1);
        game.addBloons(b2);
        game.addBloons(b3);

        assertTrue(game.getBloons().contains(b1));
        assertEquals(game.getBloons().size(), 3);
        assertFalse(game.getBloons().contains(b4));

    }

    @Test
    public void testAddTowers(){
        game.addTowers(t1);
        game.addTowers(t2);
        game.addTowers(t3);

        assertTrue(game.getTowers().contains(t1));
        assertEquals(game.getTowers().size(), 3);
        assertFalse(game.getTowers().contains(t4));
    }
        
    
}
