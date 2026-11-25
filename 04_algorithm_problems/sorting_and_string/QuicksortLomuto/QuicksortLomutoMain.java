// QuicksortLomuto 的自测入口：运行 main，显示 4/4 passed 即通过。

public class QuicksortLomutoMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把 int[] 转成可读字符串，便于直接比较与展示。
    private static String Format(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i != 0) sb.append(", ");
            sb.append(arr[i]);
        }
        return sb.append("]").toString();
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：乱序 10 个元素排序。
        int[] arr1 = {10, 7, 8, 9, 1, 5, 3, 2, 4, 6};
        QuicksortLomuto.quickSort(arr1);
        failed += CheckCase(++total, Format(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}), Format(arr1));

        // 示例二：含负数和重复元素。
        int[] arr2 = {3, -1, 3, 0};
        QuicksortLomuto.quickSort(arr2);
        failed += CheckCase(++total, Format(new int[]{-1, 0, 3, 3}), Format(arr2));

        // 边界一：空数组。
        int[] arr3 = {};
        QuicksortLomuto.quickSort(arr3);
        failed += CheckCase(++total, Format(new int[]{}), Format(arr3));

        // 边界二：单元素数组。
        int[] arr4 = {5};
        QuicksortLomuto.quickSort(arr4);
        failed += CheckCase(++total, Format(new int[]{5}), Format(arr4));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
