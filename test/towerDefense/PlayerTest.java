package towerDefense;

import java.lang.reflect.Array;
import java.util.ArrayList;
import jdk.jfr.Timestamp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import towerDefense.board.*;
import towerDefense.util.*;
import java.util.Arrays;
import java.util.List;
import towerDefense.Player;
import towerDefense.tower.projectileTower.*;
import towerDefense.tower.util.TowersUpgrades;
import towerDefense.tower.effectTower.*;
import towerDefense.tower.*;

class PlayerTest {
    @BeforeEach
    void setup(){
        Cell c1 = new Cell(0,0);
        Cell c2 = new Cell(1,0);
        Cell c3 = new Cell(5,6);
        Player p = new Player();
    }

    @Test
    void testBuyTower() throws NoMoneyException{
        Player p = new Player();
        Cell c1 = new Cell(0,0);
        ArrayList<Tower> assertList = new ArrayList();
        assertEquals(2500, p.getCredits());
        assertEquals(assertList, p.getBuyTowers());
        p.buyATower(Towers.DartMonkey, c1);
        assertList.add(new MonkeyTower(c1));
        assertTrue(assertList.get(0).equals(p.getBuyTowers().get(0)));
        assertEquals(2150, p.getCredits());
    }


    /**  
    @Test
    void testUpgradeTower() {
    Player p = new Player();
    Cell c1 = new Cell(0,0);

    // Acheter BombTower
    p.buyATower(Towers.BombTower, c1); // -600 

    ProjectileTower tower = (ProjectileTower)p.getBuyTowers().get(0);
    assertNotNull(tower);

    int creditsAfterPurchase = p.getCredits(); 

    // Upgrade RADUIS
    int upgradeCost = BombTower.upgrades.get(TowersUpgrades.RADUIS); 
    assertNotNull(upgradeCost, "upgradeCost est null");

    p.upgradeATower(0, TowersUpgrades.RADUIS); // -250 

    assertEquals(creditsAfterPurchase - upgradeCost , p.getCredits());
 
    }
    */
}   
