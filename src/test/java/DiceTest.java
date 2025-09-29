import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceTest {
    @Test
    public void testRoll() {
        Dice dice = new Dice();
        dice.roll();
        assertTrue(dice.getDie1() >= 1 && dice.getDie1() <= 6);
        assertTrue(dice.getDie2() >= 1 && dice.getDie2() <= 6);
    }
    @Test
    public void testIsDouble() {
        Dice dice = new Dice();
        while(!dice.isDouble()){
            dice.roll();
        }
        assertTrue(dice.isDouble());
    }
    @Test
    public void testRollUntilDouble() {
        Dice dice = new Dice();
        int rolls = dice.rollUntilDouble();
        assertTrue(rolls >= 1);
        assertTrue(dice.isDouble());
    }
}