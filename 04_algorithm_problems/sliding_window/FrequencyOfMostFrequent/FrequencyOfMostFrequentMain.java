// FrequencyOfMostFrequent 的自测入口：运行 main，显示 3/3 passed 即通过。

public class FrequencyOfMostFrequentMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：把 1 加 3 次、2 加 2 次，数组变成 {4, 4, 4}。
        failed += CheckCase(++total, 3,
                FrequencyOfMostFrequent.maxFrequency(new int[]{1, 2, 4}, 5));

        // 示例二：无法在 5 次操作内让三个元素相同。
        failed += CheckCase(++total, 2,
                FrequencyOfMostFrequent.maxFrequency(new int[]{1, 4, 8, 13}, 5));

        // 补充测试：k = 2 不足以让任何两个元素相等。
        failed += CheckCase(++total, 1,
                FrequencyOfMostFrequent.maxFrequency(new int[]{3, 9, 6}, 2));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
