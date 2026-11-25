// HouseRobberIV 的自测入口：运行 main，显示 4/4 passed 即通过。

public class HouseRobberIVMain {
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

        // 示例一：偷下标 0、2 两间（金额 2、5），最小能力值为 5。
        failed += CheckCase(++total, 5, HouseRobberIV.minCapability(new int[]{2, 3, 5, 9}, 2));

        // 示例二：偷下标 0、4 两间（金额 2、1），最小能力值为 2。
        failed += CheckCase(++total, 2, HouseRobberIV.minCapability(new int[]{2, 7, 9, 3, 1}, 2));

        // 边界一：只有一间房屋且必须偷 1 间，能力值就是该屋金额 5。
        failed += CheckCase(++total, 5, HouseRobberIV.minCapability(new int[]{5}, 1));

        // 边界二：k=1 时只偷金额最小的一间即可，能力值为 2。
        failed += CheckCase(++total, 2, HouseRobberIV.minCapability(new int[]{2, 3, 5, 9}, 1));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
