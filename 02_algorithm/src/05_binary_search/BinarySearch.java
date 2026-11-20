import java.util.Arrays;

/*
 * 算法第 05 课：二分查找。
 * 约定：数组非 null，按非递减顺序排列，允许空数组和重复值。
 * 所有方法均不修改数组；下标从 0 开始。
 * 统一使用闭区间 [left, right] 保存尚未检查的候选位置。
 * 本文件使用固定示例，运行 main 即可，不需要输入。
 */
public class BinarySearch {
    // 查找任意一个等于 target 的位置；不存在时返回 -1。
    public static int binarySearch(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) {
                return mid;
            }
            if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // 第一个 >= target 的位置；若全部 < target，返回 numbers.length。
    public static int lowerBound(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        int answer = numbers.length;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] >= target) {
                answer = mid;       // 当前位置符合条件，但左边可能还有更早的位置。
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return answer;
    }

    // 第一个 > target 的位置；若全部 <= target，返回 numbers.length。
    public static int upperBound(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        int answer = numbers.length;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] > target) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return answer;
    }

    // 查找 target 的首尾下标；不存在时返回 {-1, -1}。
    public static int[] searchRange(int[] numbers, int target) {
        int first = lowerBound(numbers, target);
        // 先检查 first 是否越界，再访问数组；|| 的短路求值保证访问安全。
        if (first == numbers.length || numbers[first] != target) {
            return new int[]{-1, -1};
        }
        int last = upperBound(numbers, target) - 1;
        return new int[]{first, last};
    }

    public static void main(String[] args) {
        int[] numbers = {2, 5, 8, 12, 17, 21};
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("find 12 = " + binarySearch(numbers, 12));
        System.out.println("find 7 = " + binarySearch(numbers, 7));

        int[] repeated = {1, 2, 2, 2, 4, 6};
        System.out.println("repeated = " + Arrays.toString(repeated));
        System.out.println("lower bound of 2 = " + lowerBound(repeated, 2));
        System.out.println("upper bound of 2 = " + upperBound(repeated, 2));
        System.out.println("range of 2 = " + Arrays.toString(searchRange(repeated, 2)));
        System.out.println("count of 2 = " + (upperBound(repeated, 2) - lowerBound(repeated, 2)));
        System.out.println("insert position of 3 = " + lowerBound(repeated, 3));
        System.out.println("lower bound of 7 = " + lowerBound(repeated, 7));
        System.out.println("range of 3 = " + Arrays.toString(searchRange(repeated, 3)));
        System.out.println("find in empty array = " + binarySearch(new int[0], 2));
    }
}
