package towerDefense.bloon;
import towerDefense.board.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;


public class BloonTest {

    Bloon bloon;
    RandomPathBoard board1;
    List<PathCell> path;
    int nbTicks;

    @BeforeEach
    public void before() throws InvalidBoardException, InvalidPositionException {

        // Create a RandomPathBoard 5*5
        board1 = new RandomPathBoard(5,5);
        // Generate the path
        board1.generatePath();
        // get the path generated
        path = board1.getPath()[0];
        // create a bloon
        bloon = new Bloon(5, 3, path);


    }

    @Test
    public void testBloonConstructorAndGetters(){

        assertEquals(5, bloon.getSpeed(),"The speed should be 5");
        assertEquals(3, bloon.getHealth(), " The value of health should be 3");
        assertEquals(path, bloon.getPath(),"assert path");
    }

    @Test
    public void testTicksbloon() {

        // Number of ticks before the movement of bloon
        int nbOfTicksBeforeMovement = bloon.getNbTicks();
        // the movement of bloon
        bloon.move();
        // Number of ticks after the movement of bloon
        int nbOfTicksAfterMovement = bloon.getNbTicks();
        assertNotEquals(nbOfTicksBeforeMovement, nbOfTicksAfterMovement,"The number of  ticks should be different");

    }


    @Test void testMovementOfTheBloon(){

        // the number of divisions
        int nbOfSubDiv = bloon.getCurrentCell().getSubdivision();

        // current Cell
        PathCell currentCell = bloon.getCurrentCell();

        // the position of bloon before movement
        int posOfTheBloonBeforeMovement = bloon.getCurrentSubdivision();

        // movement of the bloon
        bloon.move();

        // the position of bloon after movement
        int posOfTheBloonAftereMovement = bloon.getCurrentSubdivision();

        assertNotEquals(posOfTheBloonAftereMovement,posOfTheBloonBeforeMovement);

        // bloon -> move
        bloon.move();
        bloon.move();
        bloon.move();

        // next Cell
        PathCell nextCell = bloon.getCurrentCell();

        assertNotEquals(currentCell, nextCell, "The postion of the bloon should be changed ");


    }


}
