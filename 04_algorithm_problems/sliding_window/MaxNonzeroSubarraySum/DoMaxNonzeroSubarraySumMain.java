// DoMaxNonzeroSubarraySum 的自测入口：补齐 DoMaxNonzeroSubarraySum 后，运行 main 显示 8/8 passed。

public class DoMaxNonzeroSubarraySumMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行与 MaxNonzeroSubarraySumMain 相同的用例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：长度为 4 的非零子数组中 {8, 2, 6, 4} 和最大。
        failed += CheckCase(++total, 20L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{1, 2, 3, 4, 1, 0, 8, 2, 6, 4}, 4));

        // 示例二：子数组不能跨过 0，长度最多为 2，两个连续的 4 最大。
        failed += CheckCase(++total, 8L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{5, 0, 2, 3, 0, 4, 4, 4}, 2));

        // 全 0 数组，不存在非零元素。
        failed += CheckCase(++total, 0L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{0, 0, 0}, 2));

        // num 大于最长非零段，整段 {4} 就是最优。
        failed += CheckCase(++total, 4L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{1, 2, 0, 4}, 10));

        // num = 1，退化为求单个元素最大值。
        failed += CheckCase(++total, 9L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{1, 9, 2, 0, 8}, 1));

        // 空数组，返回 0。
        failed += CheckCase(++total, 0L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{}, 3));

        // num 无效（<= 0），返回 0。
        failed += CheckCase(++total, 0L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{1, 2, 3}, 0));

        // 元素和超过 int 范围，验证 long 求和。
        failed += CheckCase(++total, 3000000000L,
                DoMaxNonzeroSubarraySum.GetMaxNonZeroSubarraySum(
                        new int[]{1000000000, 1000000000, 1000000000}, 3));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
