// NumberOfIslands 的自测入口：运行 main，显示 3/3 passed 即通过。

public class NumberOfIslandsMain {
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

        // 示例一：所有陆地通过上下左右相连，因此只有一座岛屿。
        char[][] grid1 = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        failed += CheckCase(++total, 1, NumberOfIslands.numIslands(grid1));

        // 示例二：左上角、中间和右下角分别形成一座岛屿。
        char[][] grid2 = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        failed += CheckCase(++total, 3, NumberOfIslands.numIslands(grid2));

        // 边界一：网格全是水，岛屿数量为 0。
        char[][] grid3 = {{'0'}};
        failed += CheckCase(++total, 0, NumberOfIslands.numIslands(grid3));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
