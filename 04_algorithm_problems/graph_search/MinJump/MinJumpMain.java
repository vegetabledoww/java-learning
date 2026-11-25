// MinJump 的自测入口：运行 main，显示 2/2 passed 即通过。

public class MinJumpMain {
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

        // 示例一：0 向右弹到 2，向左弹到 1，再 1+5=6 弹出机器，共按动 3 次。
        int[] jump1 = {2, 5, 1, 1, 1, 1};
        failed += CheckCase(++total, 3, MinJump.minJump(jump1));

        // 示例二：0→3→4→8 向右连弹三次，向左弹到 6，向右弹到 13，
        // 最后 13+8=21 弹出机器，共按动 6 次。
        int[] jump2 = {3, 7, 6, 1, 4, 3, 7, 8, 1, 2,
                8, 5, 9, 8, 3, 2, 7, 5, 1, 1};
        failed += CheckCase(++total, 6, MinJump.minJump(jump2));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
