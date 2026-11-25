// DoCommunityDelivery 的自测入口：补齐 DoCommunityDelivery 的解法后运行 main，显示 3/3 passed 即通过（未补齐时 FAIL 属预期）。

public class DoCommunityDeliveryMain {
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

        // 示例一：划分为 {1, 1} 和 {6, 2}，最小的最大工作量为 8。
        failed += CheckCase(++total, 8, DoCommunityDelivery.Deliver(2, new int[]{1, 1, 6, 2}));

        // 边界一：配送员数不少于社区数，每个社区一人负责，答案为最大值 6。
        failed += CheckCase(++total, 6, DoCommunityDelivery.Deliver(4, new int[]{1, 1, 6, 2}));

        // 边界二：只有 1 名配送员，负责整条线路，工作量为总和 10。
        failed += CheckCase(++total, 10, DoCommunityDelivery.Deliver(1, new int[]{1, 1, 6, 2}));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
