package towerDefense.tower;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerDefense.board.Cell;
import towerDefense.board.PathCell;
import towerDefense.bloon.Bloon;
import towerDefense.tower.effectTower.IceTower;
import towerDefense.tower.effectTower.SlowTower;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IceSlowTowerTest {

    IceTower ice;
    SlowTower slow;
    List<PathCell> path;

    @BeforeEach
    void setup(){
        PathCell p1 = new PathCell(0,0);
        PathCell p2 = new PathCell(1,0);
        p1.setPosition(0);
        p2.setPosition(1);
        path = Arrays.asList(p1,p2);
        Cell c = new Cell(0, 0);
        ice = new IceTower(c);
        slow = new SlowTower(c);
    }

    @Test
    void testIceFreezesBloon(){
        Bloon b = new Bloon(2, 3, path);
        assertFalse(b.getCurrentSpeed() == 0);
        ice.attackBloon(b);
        assertEquals(0, b.getCurrentSpeed());
    }

    @Test
    void testSlowDecreasesSpeed(){
        Bloon b = new Bloon(5, 3, path);
        int before = b.getCurrentSpeed();
        slow.attackBloon(b);
        int after = b.getCurrentSpeed();
        assertTrue(after < before);
        assertTrue(after >= 1);
    }
}
