import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class SinglePlayerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */



public class SinglePlayerTest
{
    @Test
    public void testGetEstimatedHours()
    {
        SinglePlayer sp = new SinglePlayer("Zelda", 10, 9.5, "Switch");
        assertEquals(10, sp.getEstimatedHours());
    }

    @Test
    public void testToString()
    {
        SinglePlayer sp = new SinglePlayer("Mario", 7, 8.0, "Switch");
        assertTrue(sp.toString().contains("Single Player"));
    }
}