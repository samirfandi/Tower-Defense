package towerDefense.tower;

import towerDefense.tower.projectileTower.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerDefense.board.Cell;
import towerDefense.board.PathCell;
import towerDefense.bloon.Bloon;
import towerDefense.tower.util.Projectile;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileTowerTest {

    static class DummyProjectileTower extends ProjectileTower {
        public DummyProjectileTower(Cell c){
            super(c);
            this.cost = 50;
            this.raduis = 20;
            this.cadence = 10;
        }
    }

    DummyProjectileTower t;
    List<PathCell> path;

    @BeforeEach
    void setup(){
        PathCell p1 = new PathCell(0,0);
        PathCell p2 = new PathCell(1,0);
        p1.setPosition(0);
        p2.setPosition(1);
        path = Arrays.asList(p1,p2);
        t = new DummyProjectileTower(p1);
        
    }

    @Test
    void testChangeProjectileAndDisplay(){
        t.changeProjectile(Projectile.SharpDart);
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        PrintStream orig = System.out;
        try{
            System.setOut(new PrintStream(bout));
            t.displayTower();
            String out = bout.toString();
            assertTrue(out.contains("SharpDart"));
            assertTrue(out.contains("damage="));
        } finally { System.setOut(orig); }
    }

    @Test
    void testAttackReducesBloonHealth(){
        t.changeProjectile(Projectile.Dart); // damage 1
        Bloon b = new Bloon(1, 3, path);
        t.attackBloon(b);
        assertEquals(2, b.getHealth());
    }

    @Test
    void evolution(){
        Cell p1 = new Cell(0,0);
        Cell p2 = new Cell(1,0);
        NeedleTower t2 = new NeedleTower(p1);
        assertEquals(80, t2.getRaduis());
        t2.upgradeRaduis();
        assertEquals(96, t2.getRaduis());
        t2.downgradeRaduis();
        assertEquals(80, t2.getRaduis());

        assertEquals(1200, t2.getCadence());
        t2.upgradeCadence();
        assertEquals(960, t2.getCadence());
        t2.downgradeCadence();
        assertEquals(1200, t2.getCadence());


        DartTower t3 = new DartTower(p2);
        assertEquals(2000, t3.getCadence());
        t3.upgradeCadence();
        assertEquals(t3.getCadence(), 1600);

        assertEquals(4, t3.getDamage());
        t3.upgradeDamage();
        assertEquals(6, t3.getDamage());
    }
}
