import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */

public class GameTest
{
    @Test
    public void testGetTitle()
    {
        Game g = new Game("GTA", 18, 9.0, "PC");
        assertEquals("GTA", g.getTitle());
    }

    @Test
    public void testToString()
    {
        Game g = new Game("Fifa", 12, 8.5, "PS5");
        assertTrue(g.toString().contains("Fifa"));
    }
}