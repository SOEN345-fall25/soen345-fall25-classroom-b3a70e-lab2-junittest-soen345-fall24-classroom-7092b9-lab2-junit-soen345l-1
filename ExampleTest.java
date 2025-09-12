import org.junit.Test;
import static org.junit.Assert.*;

public class ExampleTest {


    @Test
    public void functionA_positiveY() {
        Example e = new Example(3, 4);
        int r = e.Function_A(5);
        assertEquals(8, r);
    }


    @Test
    public void functionA_zeroY_elseBranch() {
        Example e = new Example(3, 4);
        int r = e.Function_A(0);
        assertEquals(-3, r);
    }


    @Test
    public void functionA_negativeY_elseBranch() {
        Example e = new Example(2, 7);
        int r = e.Function_A(-5);
        assertEquals(-7, r);
    }


    @Test
    public void functionB_xLessThan6() {
        Example e = new Example(3, 4);
        int r = e.Function_B(2);
        assertEquals(6, r);
    }

    @Test
    public void functionB_xEquals6_elseBranch() {
        Example e = new Example(3, 4);
        int r = e.Function_B(6);
        assertEquals(2, r);
    }


    @Test
    public void functionB_xGreaterThan6_elseBranch() {
        Example e = new Example(5, 2);
        int r = e.Function_B(10);
        assertEquals(8, r);
    }
}
