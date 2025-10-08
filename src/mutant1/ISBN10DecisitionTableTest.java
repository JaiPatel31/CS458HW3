package mutant1;

import org.junit.Test;

import static mutant1.ISBN10.isValidISBN;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ISBN10DecisitionTableTest {

    @Test
    public void testVariant1_LengthNot10() {
        assertFalse(isValidISBN("123456789")); // length < 10
    }

    @Test
    public void testVariant2_FirstNineNotDigits() {
        assertFalse(isValidISBN("12345A7890")); // invalid char in first 9
    }

    @Test
    public void testVariant3_Invalid10thChar() {
        assertFalse(isValidISBN("123456789#")); // 10th char invalid
    }

    @Test
    public void testVariant4_WeightedSumNotMultipleOf11_X() {
        assertFalse(isValidISBN("030640615X")); // weighted sum ≠ multiple of 11
    }

    @Test
    public void testVariant5_ValidWithDigit10thChar() {
        assertTrue(isValidISBN("0306406152")); // valid
    }

    @Test
    public void testVariant6_WeightedSumNotMultipleOf11_Digit() {
        assertFalse(isValidISBN("0471958699")); // invalid weighted sum
    }

    @Test
    public void testVariant7_ValidISBN() {
        assertTrue(isValidISBN("0471958697")); // valid ISBN-10
    }
}
