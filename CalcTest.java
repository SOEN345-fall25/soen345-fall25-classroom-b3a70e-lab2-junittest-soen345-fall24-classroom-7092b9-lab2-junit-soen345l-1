import org.junit.Test;
import static org.junit.Assert.*;

public class CalcTest {
    @Test
    public void testFunctionA_PositiveY() {
        Example ex = new Example(3, 5);
        assertEquals(7, ex.Function_A(4));
    }
    @Test
    public void testFunctionA_NegativeY() {
        Example ex = new Example(3, 5);
        assertEquals(-7, ex.Function_A(-4));
    }

    @Test
    public void testFunctionB_BiggerSix() {
        Example ex = new Example(3, 5);
        assertEquals(4, ex.Function_B(9));
    }

    @Test
    public void testFunctionB_SmallerSix() {
        Example ex = new Example(3, 5);
        assertEquals(9, ex.Function_B(4));
    }

    @Test
    public void testFunctionA_PosiitveY_NegativeConstOne() {
        Example ex = new Example(-3, 5);
        assertEquals(9, ex.Function_B(4));
    }


}
