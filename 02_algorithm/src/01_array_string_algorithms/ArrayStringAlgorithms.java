import java.util.Arrays;

public class ArrayStringAlgorithms {
    public static int max(int[] numbers) {
        int result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > result) {
                result = numbers[i];
            }
        }
        return result;
    }

    public static int min(int[] numbers) {
        int result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < result) {
                result = numbers[i];
            }
        }
        return result;
    }

    public static int countGreaterThan(int[] numbers, int threshold) {
        int count = 0;
        for (int number : numbers) {
            if (number > threshold) {
                count++;
            }
        }
        return count;
    }

    public static void reverseArray(int[] numbers) {
        for (int i = 0; i < numbers.length / 2; i++) {
            int opposite = numbers.length - 1 - i;
            int temp = numbers[i];
            numbers[i] = numbers[opposite];
            numbers[opposite] = temp;
        }
    }

    public static int removeDuplicates(int[] sortedNumbers) {
        if (sortedNumbers.length == 0) {
            return 0;
        }
        int write = 1;
        for (int read = 1; read < sortedNumbers.length; read++) {
            if (sortedNumbers[read] != sortedNumbers[write - 1]) {
                sortedNumbers[write] = sortedNumbers[read];
                write++;
            }
        }
        return write;
    }

    public static String reverseString(String text) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length / 2; i++) {
            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = temp;
        }
        return new String(chars);
    }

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

    public static int countChar(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 7, 1, 9, 4};
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("max = " + max(numbers));
        System.out.println("min = " + min(numbers));
        System.out.println("count greater than 4 = " + countGreaterThan(numbers, 4));

        int[] reversed = numbers.clone();
        reverseArray(reversed);
        System.out.println("reversed = " + Arrays.toString(reversed));

        int[] sortedWithDuplicates = {1, 1, 2, 3, 3, 3, 4};
        int newLength = removeDuplicates(sortedWithDuplicates);
        int[] deduplicated = Arrays.copyOf(sortedWithDuplicates, newLength);
        System.out.println("before dedup = [1, 1, 2, 3, 3, 3, 4]");
        System.out.println("after dedup  = " + Arrays.toString(deduplicated));

        String word = "level";
        System.out.println("word = " + word);
        System.out.println("reversed word = " + reverseString(word));
        System.out.println("is palindrome = " + isPalindrome(word));
        System.out.println("count of 'l' = " + countChar(word, 'l'));
    }
}
