package AIGeneratedISBN;

public class ISBN10 {

    public static boolean isValidISBN10(String isbn) {
        if (isbn == null) {
            return false;
        }

        // Remove any hyphens
        isbn = isbn.replace("-", "");

        // Must be exactly 10 characters
        if (isbn.length() != 10) {
            return false;
        }

        int total = 0;

        // Loop through first 9 characters
        for (int i = 0; i < 9; i++) {
            char ch = isbn.charAt(i);
            if (!Character.isDigit(ch)) {
                return false;
            }
            total += (ch - '0') * (10 - i);
        }

        // Check last character (could be 'X' or a digit)
        char lastChar = isbn.charAt(9);
        if (lastChar == 'X') {
            total += 10;
        } else if (Character.isDigit(lastChar)) {
            total += (lastChar - '0');
        } else {
            return false;
        }

        // Valid ISBN-10 if total modulo 11 is 0
        return total % 11 == 0;
    }
}
