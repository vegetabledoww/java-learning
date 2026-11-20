import java.util.Arrays;

/*
 * 算法第 04 课：前缀和与差分。
 * 所有区间均为从 0 开始的闭区间 [left, right]，即包含左右两端。
 * 约定：数组非 null；查询和修改的下标合法；累计结果在 long 范围内。
 * 本文件使用固定样例，不需要从控制台输入。
 */
public class PrefixSumDifference {
    // prefix[i] 表示原数组前 i 个元素的和；prefix[0] = 0。
    // 长度多开一格，让从下标 0 开始的区间也能使用同一个公式。
    public static long[] buildPrefix(int[] numbers) {
        long[] prefix = new long[numbers.length + 1];
        for (int i = 0; i < numbers.length; i++) {
            prefix[i + 1] = prefix[i] + numbers[i];
        }
        return prefix;
    }

    // 前提：prefix 来自 buildPrefix，且 0 <= left <= right < 原数组长度。
    public static long rangeSum(long[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    // 前 n 格记录相邻元素的差；最后一格专门存放区间修改的结束标记。
    public static long[] buildDifference(int[] numbers) {
        int n = numbers.length;
        long[] difference = new long[n + 1];
        if (n == 0) {
            return difference;
        }
        difference[0] = numbers[0];
        for (int i = 1; i < n; i++) {
            // 先转为 long 再相减，避免减法在 int 范围内先溢出。
            difference[i] = (long) numbers[i] - numbers[i - 1];
        }
        return difference;
    }

    // 前提：difference 来自 buildDifference，且区间在原数组范围内。
    // 只更新差分表；多次修改全部完成后，再统一还原。
    public static void addRange(long[] difference, int left, int right, long delta) {
        difference[left] += delta;       // 从 left 开始，后面的累加结果增加 delta。
        difference[right + 1] -= delta;  // 从 right+1 开始，抵消这次增加。
    }

    // 对差分表求前缀和，恢复修改后的数组；末尾标记格不属于原数组。
    public static long[] restore(long[] difference) {
        long[] result = new long[difference.length - 1];
        long current = 0;
        for (int i = 0; i < result.length; i++) {
            current += difference[i];
            result[i] = current;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 3, 1, 2, 4, 3};
        long[] prefix = buildPrefix(numbers);
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("prefix = " + Arrays.toString(prefix));
        System.out.println("sum [1, 4] = " + rangeSum(prefix, 1, 4));
        System.out.println("sum [0, 5] = " + rangeSum(prefix, 0, 5));
        System.out.println("sum [3, 3] = " + rangeSum(prefix, 3, 3));

        long[] difference = buildDifference(numbers);
        System.out.println("difference (with extra slot) = " + Arrays.toString(difference));
        System.out.println("restored before updates = " + Arrays.toString(restore(difference)));
        addRange(difference, 1, 3, 2);
        addRange(difference, 2, 5, -1);
        System.out.println("difference after updates = " + Arrays.toString(difference));
        System.out.println("updated numbers = " + Arrays.toString(restore(difference)));

        int[] largeNumbers = {2_000_000_000, 2_000_000_000};
        System.out.println("large sum [0, 1] = " + rangeSum(buildPrefix(largeNumbers), 0, 1));
    }
}
