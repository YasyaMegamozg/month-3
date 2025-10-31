import junit.ArrayOfOneAndTwo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class ArrayOfOneAndTwoTest {

    @Test
    public void testElementsAfterOne() {
        Assertions.assertAll(
                () -> {
                    int[] input = {1, 2, 1, 2, 2};
                    int[] expected = {2, 2};
                    Assertions.assertArrayEquals(expected, ArrayOfOneAndTwo.elements(input));
                },
                () -> {
                    int[] input1 = {1, 2, 3};
                    int[] expected1 = {2, 3};
                    Assertions.assertArrayEquals(expected1, ArrayOfOneAndTwo.elements(input1));

                });
    }

    @Test
    public void testThrowsExceptionIfNoOne() {
        int[] input = {2, 2, 2, 2};
        Assertions.assertThrows(RuntimeException.class, () -> ArrayOfOneAndTwo.elements(input));
    }

    @Test
    public void testyEmptyAfterOne() {
        int[] input = {2, 2, 1};
        int[] expected = {};
        Assertions.assertArrayEquals(expected, ArrayOfOneAndTwo.elements(input));
    }
}

