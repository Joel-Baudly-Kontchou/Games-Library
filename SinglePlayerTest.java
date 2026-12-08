import static org.junit.Assert.*;
import org.junit.Test;

public class SinglePlayerTest
{
    @Test
    public void testTitle()
    {
        SinglePlayer sp = new SinglePlayer("Zelda", 10, 9.5, "Switch");
        assertEquals("Zelda", sp.getTitle());
    }

    @Test
    public void testToString()
    {
        SinglePlayer sp = new SinglePlayer("Mario", 7, 9.0, "Switch");
        assertTrue(sp.toString().contains("Mario"));
    }
}