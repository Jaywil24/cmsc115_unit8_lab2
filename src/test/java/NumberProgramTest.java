import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberProgramTest {
    @Test void largestInMixedArray()   { assertEquals(9, NumberProgram.findResult(new int[]{3, 7, 2, 9, 4})); }
    @Test void largestAtStart()        { assertEquals(10, NumberProgram.findResult(new int[]{10, 1, 5})); }
    @Test void allNegativeNumbers()    { assertEquals(-2, NumberProgram.findResult(new int[]{-5, -2, -9})); }
    @Test void singleElement()         { assertEquals(42, NumberProgram.findResult(new int[]{42})); }
    @Test void emptyArray()            { assertEquals(Integer.MIN_VALUE, NumberProgram.findResult(new int[]{})); }
}
