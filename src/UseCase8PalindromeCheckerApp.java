
public class UseCase8PalindromeCheckerApp {

    public static void main(String[] args) {
        // Define the input string [cite: 91]
        String input = "madam";

        // Flow: Recursive call compares start & end [cite: 57]
        boolean isPalindrome = check(input, 0, input.length() - 1);

        // Print results to the console
        System.out.println("Input: " + input);
        System.out.println("Is Palindrome?: " + isPalindrome);
    }

    /**
     * Recursively checks whether a string is palindrome[cite: 80].
     * @param s Input string [cite: 82]
     * @param start Starting index [cite: 83]
     * @param end Ending index [cite: 85]
     * @return true if palindrome, otherwise false [cite: 87]
     */
    private static boolean check(String s, int start, int end) {
        // Base Condition: Prevents infinite recursion [cite: 60]
        // Stops when all characters are matched [cite: 70]
        if (start >= end) {
            return true;
        }

        // Comparison: If mismatch is found, return false [cite: 71]
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }

        // Recursive call: moving inward using the Call Stack [cite: 61, 68]
        return check(s, start + 1, end - 1);
    }
}