import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WildKingdomTest {

    @Test
    void timePasses() {
        WildKingdom kingdom = new WildKingdom(0,0,0);
        kingdom.timePasses();
        assertEquals(0,kingdom.getWolfCount(), "Number of wolves should be 0");
        assertEquals(0,kingdom.getRabbitCount(), "Number of rabbits should be 0");

    }
    @Test
    void TimePassesOneWolfFourRabbits() {
        WildKingdom kingdom = new WildKingdom(0,4,2);
        kingdom.timePasses();
        assertEquals(1,kingdom.getWolfCount(), "Number of wolves should be 1");
        assertEquals(15,kingdom.getRabbitCount(), "Number of rabbits should be 15");
    }
}