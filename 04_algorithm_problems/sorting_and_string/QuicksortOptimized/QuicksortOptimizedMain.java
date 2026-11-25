// QuicksortOptimized 的自测入口：运行 main，显示 4/4 passed 即通过。

public class QuicksortOptimizedMain {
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
        QuicksortOptimized.quickSort3way(arr1, 0, arr1.length - 1);
        failed += CheckCase(++total, Format(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}), Format(arr1));

        // 示例二：重复元素较多。
        int[] arr2 = {4, 2, 4, 1, 4, 2};
        QuicksortOptimized.quickSort3way(arr2, 0, arr2.length - 1);
        failed += CheckCase(++total, Format(new int[]{1, 2, 2, 4, 4, 4}), Format(arr2));

        // 边界一：空数组。
        int[] arr3 = {};
        QuicksortOptimized.quickSort3way(arr3, 0, arr3.length - 1);
        failed += CheckCase(++total, Format(new int[]{}), Format(arr3));

        // 边界二：长度 20 超过阈值 16，覆盖三路分区路径。
        int[] arr4 = {20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        QuicksortOptimized.quickSort3way(arr4, 0, arr4.length - 1);
        failed += CheckCase(++total, Format(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20}), Format(arr4));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
