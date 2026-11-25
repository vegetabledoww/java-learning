// MaxNonzeroSubarraySum 的自测入口：运行 main，显示 16/16 passed 即通过。

public class MaxNonzeroSubarraySumMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例与边界用例；每个用例检查解法一（直接滑动窗口）和
    // 解法二（按 0 分组）的返回值是否都与期望一致。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：长度为 4 的非零子数组中 {8, 2, 6, 4} 和最大。
        int[] locs1 = {1, 2, 3, 4, 1, 0, 8, 2, 6, 4};
        failed += CheckCase(++total, 20L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs1, 4));
        failed += CheckCase(++total, 20L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs1, 4));

        // 示例二：子数组不能跨过 0，长度最多为 2，两个连续的 4 最大。
        int[] locs2 = {5, 0, 2, 3, 0, 4, 4, 4};
        failed += CheckCase(++total, 8L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs2, 2));
        failed += CheckCase(++total, 8L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs2, 2));

        // 全 0 数组，不存在非零元素。
        int[] locs3 = {0, 0, 0};
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs3, 2));
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs3, 2));

        // num 大于最长非零段，整段 {4} 就是最优。
        int[] locs4 = {1, 2, 0, 4};
        failed += CheckCase(++total, 4L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs4, 10));
        failed += CheckCase(++total, 4L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs4, 10));

        // num = 1，退化为求单个元素最大值。
        int[] locs5 = {1, 9, 2, 0, 8};
        failed += CheckCase(++total, 9L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs5, 1));
        failed += CheckCase(++total, 9L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs5, 1));

        // 空数组，返回 0。
        int[] locs6 = {};
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs6, 3));
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs6, 3));

        // num 无效（<= 0），返回 0。
        int[] locs7 = {1, 2, 3};
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs7, 0));
        failed += CheckCase(++total, 0L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs7, 0));

        // 元素和超过 int 范围，验证 long 求和。
        int[] locs8 = {1000000000, 1000000000, 1000000000};
        failed += CheckCase(++total, 3000000000L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(locs8, 3));
        failed += CheckCase(++total, 3000000000L,
                MaxNonzeroSubarraySum.GetMaxNonZeroSubarraySumByGroups(locs8, 3));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
