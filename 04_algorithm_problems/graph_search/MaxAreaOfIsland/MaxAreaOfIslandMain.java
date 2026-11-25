// MaxAreaOfIsland 的自测入口：运行 main，显示 5/5 passed 即通过。

public class MaxAreaOfIslandMain {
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

        // 示例一：中间相连的 5 个陆地格子组成最大岛屿，左下角岛屿面积为 2。
        int[][] grid1 = {
            {0,0,1,0,0},
            {0,1,1,1,0},
            {0,0,1,0,0},
            {1,1,0,0,0}
        };
        failed += CheckCase(++total, 5, MaxAreaOfIsland.maxAreaOfIsland(grid1));

        // 示例二：网格中没有陆地，最大岛屿面积为 0。
        int[][] grid2 = {
            {0,0,0},
            {0,0,0}
        };
        failed += CheckCase(++total, 0, MaxAreaOfIsland.maxAreaOfIsland(grid2));

        // 单个陆地：自成一座面积为 1 的岛屿。
        int[][] grid3 = {{1}};
        failed += CheckCase(++total, 1, MaxAreaOfIsland.maxAreaOfIsland(grid3));

        // 互不相邻的陆地：对角线不算相邻，最大面积仍为 1。
        int[][] grid4 = {
            {1,0,1},
            {0,1,0},
            {1,0,1}
        };
        failed += CheckCase(++total, 1, MaxAreaOfIsland.maxAreaOfIsland(grid4));

        // 一整行连续陆地：组成一座面积为 6 的岛屿。
        int[][] grid5 = {{1,1,1,1,1,1}};
        failed += CheckCase(++total, 6, MaxAreaOfIsland.maxAreaOfIsland(grid5));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
