// HouseRobberII 的自测入口：运行 main，显示 2/2 passed 即通过。

public class HouseRobberIIMain {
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

        // 示例一：首尾相邻，只能偷第 1 间，金额 3。
        failed += CheckCase(++total, 3, HouseRobberII.rob2(new int[]{2, 3, 2}));

        // 示例二：偷第 0 间和第 2 间，1 + 3 = 4。
        failed += CheckCase(++total, 4, HouseRobberII.rob2(new int[]{1, 2, 3, 1}));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
