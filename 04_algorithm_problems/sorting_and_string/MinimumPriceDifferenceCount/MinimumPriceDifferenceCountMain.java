// MinimumPriceDifferenceCount 的自测入口：运行 main，显示 4/4 passed 即通过。

public class MinimumPriceDifferenceCountMain {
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

        // 示例一：最小价格差 2，对应商品对 (1, 3) 和 (8, 10)。
        failed += CheckCase(++total, 2, MinimumPriceDifferenceCount.GetMinPriceDiff(new int[]{1, 3, 8, 10, 15}));

        // 示例二：最小价格差 0，三个价格为 8 的商品组成 3 个商品对。
        failed += CheckCase(++total, 3, MinimumPriceDifferenceCount.GetMinPriceDiff(new int[]{8, 8, 8, 12}));

        // 边界一：空数组，商品数少于 2，返回 0。
        failed += CheckCase(++total, 0, MinimumPriceDifferenceCount.GetMinPriceDiff(new int[]{}));

        // 边界二：单件商品，无法组成商品对，返回 0。
        failed += CheckCase(++total, 0, MinimumPriceDifferenceCount.GetMinPriceDiff(new int[]{7}));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
