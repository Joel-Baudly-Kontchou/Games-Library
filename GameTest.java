import static org.junit.Assert.*;
import org.junit.Test;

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
        Game g = new Game("Fifa", 3, 8.5, "PS5");
        assertTrue(g.toString().contains("Fifa"));
    }
}