package towerDefense.tower;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerDefense.board.Cell;
import towerDefense.board.PathCell;
import towerDefense.bloon.Bloon;
import towerDefense.tower.projectileTower.DartTower;
import towerDefense.tower.util.Projectile;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DartTowerTest {

    DartTower dt;
    List<PathCell> path;

    @BeforeEach
    void setup(){
        PathCell p1 = new PathCell(0,0);
        PathCell p2 = new PathCell(1,0);
        Cell c = new Cell(5,6);
        p1.setPosition(0);
        p2.setPosition(1);
        path = Arrays.asList(p1,p2);
        dt = new DartTower(c);
    }

    @Test
    void testConstructorFields(){
        assertEquals(500, dt.getCost());
        assertEquals(100000, dt.getRaduis());
        assertEquals(2000, dt.getCadence());
        assertEquals(5, dt.getCurrentCell().getX());
        assertEquals(6, dt.getCurrentCell().getY());
        assertEquals(Projectile.VerySharpDart, dt.projectile);
    }

    @Test
    void testAttackShootsAndDamages(){
        Bloon b = new Bloon(1,2,path);
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try{
            System.setOut(new PrintStream(bout));
            dt.attackBloon(b);
            String out = bout.toString();
            assertTrue(out.contains("shoots at Bloon"));
            assertEquals(0, b.getHealth());
        } finally { System.setOut(orig); }
    }
}
