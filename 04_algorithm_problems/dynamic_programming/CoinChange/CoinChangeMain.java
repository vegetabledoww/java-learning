// CoinChange 的自测入口：运行 main，显示 4/4 passed 即通过。

public class CoinChangeMain {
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

        // 示例一：11 = 5 + 5 + 1，最少 3 枚。
        failed += CheckCase(++total, 3, CoinChange.coinChange(new int[]{1, 2, 5}, 11));

        // 示例二：只有面额 2，凑不出 3。
        failed += CheckCase(++total, -1, CoinChange.coinChange(new int[]{2}, 3));

        // 边界一：金额为 0，需要 0 枚硬币。
        failed += CheckCase(++total, 0, CoinChange.coinChange(new int[]{1, 2}, 0));

        // 边界二：硬币面额都不整除金额，凑不出。
        failed += CheckCase(++total, -1, CoinChange.coinChange(new int[]{2, 4}, 7));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
