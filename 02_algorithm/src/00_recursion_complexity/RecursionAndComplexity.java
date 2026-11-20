import java.util.Arrays;

public class RecursionAndComplexity {
    public static int factorial(int number) {
        if (number == 0) {
            return 1;
        }
        return number * factorial(number - 1);
    }
    //数组求和
    public static int sumArray(int[] numbers, int index) {
        if (index == numbers.length) {
            return 0;
        }
        return numbers[index] + sumArray(numbers, index + 1);
    }

    public static int binarySearch(int[] numbers, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int middle = left + (right - left) / 2;
        if (numbers[middle] == target) {
            return middle;
        }
        if (numbers[middle] > target) {
            return binarySearch(numbers, target, left, middle - 1);
        }
        return binarySearch(numbers, target, middle + 1, right);
    }

    public static void main(String[] args) {
        int[] numbers = {2, 5, 8, 12, 17, 21};

        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("sum = " + sumArray(numbers, 0));
        System.out.println("index of 12 = "
                + binarySearch(numbers, 12, 0, numbers.length - 1));
        System.out.println("index of 10 = "
                + binarySearch(numbers, 10, 0, numbers.length - 1));
    }
}
