import java.util.Arrays;
import java.util.Scanner;

class ArrayBasics_02 {
    public static long calculateSum(int[] numbers) {
        long sum = 0;
        for (int index = 0; index < numbers.length; index++) {
            sum += numbers[index];
        }
        return sum;
    }

    public static double calculateAverage(int[] numbers) {
        return (double) calculateSum(numbers) / numbers.length;
    }

    public static int findMax(int[] numbers) {
        int maximum = numbers[0];
        for (int index = 1; index < numbers.length; index++) {
            maximum = Math.max(maximum, numbers[index]);
        }
        return maximum;
    }

    public static int findMin(int[] numbers) {
        int minimum = numbers[0];
        for (int index = 1; index < numbers.length; index++) {
            minimum = Math.min(minimum, numbers[index]);
        }
        return minimum;
    }

    public static void reverse(int[] numbers) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int temporary = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temporary;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        int[] numbers = new int[count];
        //为数组赋值（用键盘敲的方式）
        for (int index = 0; index < numbers.length; index++) {
            numbers[index] = scanner.nextInt();
        }

        System.out.println("original = " + Arrays.toString(numbers));
        System.out.println("sum = " + calculateSum(numbers));
        System.out.println("average = " + calculateAverage(numbers));
        System.out.println("max = " + findMax(numbers));
        System.out.println("min = " + findMin(numbers));

        reverse(numbers);
        System.out.println("reversed = " + Arrays.toString(numbers));
        scanner.close();
    }
}
