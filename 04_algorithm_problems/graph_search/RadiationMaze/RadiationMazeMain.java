// RadiationMaze 的自测入口：运行 main，显示 3/3 passed 即通过。

public class RadiationMazeMain {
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

        // 示例一：路线 (0,0)→(0,1)→(1,1)，经过的最大辐射值为 4。
        int[][] maze1 = {{1, 3}, {2, 4}};
        failed += CheckCase(++total, 4, RadiationMaze.minProtectionLevel(maze1, 2, 2));

        // 示例二：避开 9 和 8 的最短路线需要经过辐射值 5 的右下角。
        int[][] maze2 = {{1, 9, 1}, {2, 8, 2}, {3, 4, 5}};
        failed += CheckCase(++total, 5, RadiationMaze.minProtectionLevel(maze2, 3, 4));

        // 边界一：1x1 迷宫，起点即终点，防护能力至少要等于起点的辐射值。
        int[][] maze3 = {{7}};
        failed += CheckCase(++total, 7, RadiationMaze.minProtectionLevel(maze3, 1, 0));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
