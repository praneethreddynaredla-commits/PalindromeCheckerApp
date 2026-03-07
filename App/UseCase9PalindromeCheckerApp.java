public class UseCase9PalindromeCheckerApp {

    // Recursive function
    public static boolean isPalindrome(String text, int start, int end) {

        // Base condition
        if(start >= end) {
            return true;
        }

        // If characters don't match
        if(text.charAt(start) != text.charAt(end)) {
            return false;
        }

        // Recursive call
        return isPalindrome(text, start + 1, end - 1);
    }

    public static void main(String[] args) {

        String text = "madam";

        boolean result = isPalindrome(text, 0, text.length() - 1);

        if(result) {
            System.out.println(text + " is a Palindrome");
        } else {
            System.out.println(text + " is NOT a Palindrome");
        }
    }
}