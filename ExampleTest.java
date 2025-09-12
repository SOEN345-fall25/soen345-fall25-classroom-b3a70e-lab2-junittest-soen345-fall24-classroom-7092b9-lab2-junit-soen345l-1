import org.junit.Test;
import static org.junit.Assert.*;
public class ExampleTest {
// FOR ME TO UNDERSTAND: The purpose of these codes is to test every functions that are in the example file.
    // in fact, i need to create an object with the constructor example in order to check each functions.


    // WHEN FUNCTION A IS POSITIVE SO y > 0
    @Test
    public void testFunctionAPositive() {
        Example obj1 = new Example(5, 3);
        int result = obj1.Function_A(10); // goes to if so
        assertEquals(15, result);      // ans = y + a -> 10 + 5 = 15
    }

    // WHEN FUNCTION A IS NEGATIVE SO y <= 0
    @Test
    public void testFunctionANonPositive() {
        Example obj2 = new Example(5, 3);
        int result = obj2.Function_A(-2); // goes to else so
        assertEquals(-7, result);     // ans = y - a -> -2 - 5 = -7
    }

    @Test
    public void testFunctionBLessThanSix() {
        Example obj3 = new Example(5, 3);
        int result = obj3.Function_B(4); // goes to if so...
        assertEquals(7, result);      // 4 + 3 = 7
    }

    @Test
    public void testFunctionBGreaterOrEqualSix() {
        Example obj4 = new Example(5, 3);
        int result = obj4.Function_B(6); // goes to else so...
        assertEquals(3, result);      // 6 - 3 = 3
    }
}
