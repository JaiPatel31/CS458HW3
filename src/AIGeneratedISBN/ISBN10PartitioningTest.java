package AIGeneratedISBN;

import org.junit.Test;

import static AIGeneratedISBN.ISBN10.isValidISBN10;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ISBN10PartitioningTest {
    // 1. Valid ISBN — length=10, all digits, valid checksum
    @Test
    public void testCase1_validDigitChecksum() {
        assertTrue(isValidISBN10("0471958697")); // valid
    }

    // 2. Valid ISBN — ends with 'X', valid checksum
    @Test
    public void testCase2_validEndsWithX() {
        assertTrue(isValidISBN10("097522980X")); // valid
    }

    // 3. Invalid — length < 10
    @Test
    public void testCase3_invalidLength() {
        assertFalse(isValidISBN10("123456789")); // only 9 chars
    }

    // 4. Invalid — non-digit in first 9 characters
    @Test
    public void testCase4_invalidFirstNine() {
        assertFalse(isValidISBN10("12345A7890")); // 'A' not a digit
    }

    // 5. Invalid — 10th char not digit or X
    @Test
    public void testCase5_invalid10thCharSymbol() {
        assertFalse(isValidISBN10("123456789#")); // '#' invalid
    }

    // 6. Invalid — correct format, bad checksum (weighted sum not multiple of 11)
    @Test
    public void testCase6_invalidChecksumDigit() {
        assertFalse(isValidISBN10("0471958699")); // invalid checksum
    }

    // 7. Invalid — ends with 'X' but bad checksum
    @Test
    public void testCase7_invalidChecksumX() {
        assertFalse(isValidISBN10("030640615X")); // invalid checksum
    }

    // 8. Invalid — lowercase 'x' instead of 'X'
    @Test
    public void testCase8_invalidLowercaseX() {
        assertFalse(isValidISBN10("123456789x")); // invalid (case-sensitive)
    }
}
