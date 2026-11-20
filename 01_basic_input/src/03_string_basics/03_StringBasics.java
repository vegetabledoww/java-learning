import java.util.Scanner;

class StringBasics_03 {
    public static int countCharacter(String text, char target) {
        int count = 0;
        for (int index = 0; index < text.length(); index++) {
            if (text.charAt(index) == target) {
                count++;
            }
        }
        return count;
    }
    //是否为回文字符串
    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String reverse(String text) {
        StringBuilder result = new StringBuilder();
        for (int index = text.length() - 1; index >= 0; index--) {
            result.append(text.charAt(index));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text (one line):");
        String text = scanner.nextLine();
        System.out.println("Enter one target character:");
        char target = scanner.nextLine().charAt(0);
        System.out.println("text = [" + text + "]");
        System.out.println("length = " + text.length());
        System.out.println("count = " + countCharacter(text, target));
        System.out.println("palindrome = " + isPalindrome(text));
        System.out.println("reversed = [" + reverse(text) + "]");
        scanner.close();
    }
}
