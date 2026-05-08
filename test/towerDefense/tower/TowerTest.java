package towerDefense.tower;
import towerDefense.tower.util.Projectile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerDefense.board.Cell;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class TowerTest {

    static class DummyTower extends Tower {
        public DummyTower(Cell c){
            super(c);
            this.cost = 123;
            this.raduis = 10;
            this.cadence = 3;
        }

        @Override
        public void attackBloon(towerDefense.bloon.Bloon b) {
            // no-op for testing
        }
    }

    DummyTower t;

    @BeforeEach
    void setup(){
        Cell c = new Cell(2,3);
        t = new DummyTower(c);
    }

    @Test
    void testGettersAndToString(){
        assertEquals(123, t.getCost());
        assertEquals(10, t.getRaduis());
        assertEquals(3, t.getCadence());
        assertEquals(2, t.getCurrentCell().getX());
        assertEquals(3, t.getCurrentCell().getY());
        assertEquals("DummyTower at (2, 3)", t.toString());
    }

    @Test
    void testTimeAndCanAttack(){
        assertFalse(t.canAttack());
        t.increaseTime(3);
        assertTrue(t.canAttack());
        t.initialiseTime();
        assertFalse(t.canAttack());
    }

    @Test
    void testDisplayOutputs(){
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try{
            System.setOut(new PrintStream(bout));
            t.displaySimpleTower();
            String out1 = bout.toString();
            assertTrue(out1.contains("DummyTower at (2, 3)"));
            bout.reset();
            t.displayTower();
            String out2 = bout.toString();
            assertTrue(out2.contains("cost=123"));
            assertTrue(out2.contains("range=10"));
        } finally {
            System.setOut(orig);
        }
    }
}
