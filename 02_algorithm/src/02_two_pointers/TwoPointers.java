import java.util.Arrays;

public class TwoPointers {
    public static int[] twoSumSorted(int[] sortedNumbers, int target) {
        int left = 0;
        int right = sortedNumbers.length - 1;
        while (left < right) {
            int sum = sortedNumbers[left] + sortedNumbers[right];
            if (sum == target) {
                return new int[]{left, right};
            }
            if (sum > target) {
                right--;
            } else {
                left++;
            }
        }
        return new int[]{-1, -1};
    }

    public static int removeElement(int[] numbers, int value) {
        int write = 0;
        for (int read = 0; read < numbers.length; read++) {
            if (numbers[read] != value) {
                numbers[write] = numbers[read];
                write++;
            }
        }
        return write;
    }

    public static void moveZeroes(int[] numbers) {
        int write = 0;
        for (int read = 0; read < numbers.length; read++) {
            if (numbers[read] != 0) {
                int temp = numbers[write];
                numbers[write] = numbers[read];
                numbers[read] = temp;
                write++;
            }
        }
    }

    public static void main(String[] args) {
        int[] sorted = {2, 5, 8, 12, 17, 21};
        System.out.println("sorted = " + Arrays.toString(sorted));
        int[] pair = twoSumSorted(sorted, 19);
        System.out.println("pair of 19  = [" + pair[0] + ", " + pair[1] + "]");
        int[] missing = twoSumSorted(sorted, 100);
        System.out.println("pair of 100 = [" + missing[0] + ", " + missing[1] + "]");

        int[] numbers = {3, 7, 1, 9, 4};
        System.out.println("numbers = " + Arrays.toString(numbers));
        int[] toRemove = numbers.clone();
        int newLength = removeElement(toRemove, 7);
        int[] removed = Arrays.copyOf(toRemove, newLength);
        System.out.println("remove 7  = " + Arrays.toString(removed));

        int[] withZeros = {0, 7, 0, 1, 9, 0, 4};
        System.out.println("with zeros = " + Arrays.toString(withZeros));
        int[] moved = withZeros.clone();
        moveZeroes(moved);
        System.out.println("moveZeroes = " + Arrays.toString(moved));
    }
}
