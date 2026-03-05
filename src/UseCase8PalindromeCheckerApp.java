/**
 * Use Case 10: Normalized Palindrome Validation
 * This class validates a palindrome after preprocessing the input string.
 * Normalization includes removing spaces/symbols and converting to lowercase.
 */
public class UseCase8PalindromeCheckerApp {

    /**
     * Application entry point for UC10.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Define the input string with spaces and mixed casing [cite: 172]
        String input = "A man a plan a canal Panama";

        // 1. Normalize the string: Remove non-alphanumeric characters and lowercase it [cite: 139, 150]
        // Regular expression [^a-zA-Z0-9] replaces everything that isn't a letter or digit [cite: 142]
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // 2. Apply previous logic: Compare characters from both ends [cite: 140, 165]
        boolean isPalindrome = true;

        // Loop runs until the middle of the normalized string [cite: 166]
        for (int i = 0; i < normalized.length() / 2; i++) {
            // Compare symmetric characters [cite: 168, 169]
            if (normalized.charAt(i) != normalized.charAt(normalized.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Output results [cite: 172, 173]
        System.out.println("Input: " + input);
        System.out.println("Is Palindrome?: " + isPalindrome);
    }
}