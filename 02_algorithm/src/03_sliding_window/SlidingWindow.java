import java.util.Arrays;

public class SlidingWindow {
    public static int maxSumFixed(int[] numbers, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += numbers[i];
        }
        int best = sum;
        for (int right = k; right < numbers.length; right++) {
            sum += numbers[right] - numbers[right - k];
            best = Math.max(best, sum);
        }
        return best;
    }

    public static int longestNoRepeat(String text) {
        int[] count = new int[26];
        int best = 0;
        int left = 0;
        for (int right = 0; right < text.length(); right++) {
            int rightChar = text.charAt(right) - 'a';
            count[rightChar]++;
            while (count[rightChar] > 1) {
                int leftChar = text.charAt(left) - 'a';
                count[leftChar]--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static int minSubArrayLen(int target, int[] numbers) {
        int best = numbers.length + 1;
        int left = 0;
        int sum = 0;
        for (int right = 0; right < numbers.length; right++) {
            sum += numbers[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= numbers[left];
                left++;
            }
        }
        return best == numbers.length + 1 ? 0 : best;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 3, 1, 2, 4, 3};
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("max sum of 3 = " + maxSumFixed(numbers, 3));

        String text = "abcabcbb";
        System.out.println("text = " + text);
        System.out.println("longest no repeat = " + longestNoRepeat(text));

        System.out.println("min len with sum >= 7 = " + minSubArrayLen(7, numbers));
        System.out.println("min len with sum >= 100 = " + minSubArrayLen(100, numbers));
    }
}
