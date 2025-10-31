import junit.CheckOfElements;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CheckOfElementsTest {

    @Test
    public void containsOneAndTwo() {
        Assertions.assertTrue(CheckOfElements.elements(new int[]{1, 2}));
        Assertions.assertTrue(CheckOfElements.elements(new int[]{1, 2, 2, 1}));
    }

    @Test
    public void OnlyOnesOrTwosMissing() {
        Assertions.assertAll(
                () -> {
                    Assertions.assertFalse(CheckOfElements.elements(new int[]{1, 1}));
                },
                () -> {
                    Assertions.assertFalse(CheckOfElements.elements(new int[]{2, 2}));
                });
    }

    @Test
    public void ContainsOtherNumbers() {
        Assertions.assertFalse(CheckOfElements.elements(new int[]{1, 3}));
        Assertions.assertFalse(CheckOfElements.elements(new int[]{0, 1, 2}));
    }


}
