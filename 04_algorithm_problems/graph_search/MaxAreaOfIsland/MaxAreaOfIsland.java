// 题面：见同目录 MaxAreaOfIsland.md

public class MaxAreaOfIsland {
    // 解法：主函数按行列扫描网格，每遇到一块陆地就以它为起点做 DFS，
    // DFS 返回这座岛屿的面积，用它不断更新最大面积。
    public static int maxAreaOfIsland(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        int maxArea = 0;

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 1) {
                    int currentArea = dfs(grid, row, column);
                    if (currentArea > maxArea) {
                        maxArea = currentArea;
                    }
                }
            }
        }

        return maxArea;
    }

    // 解法：DFS 返回 (row, column) 所在岛屿的面积：越界或遇到水贡献 0，
    // 当前陆地先计入面积并沉降为 0 防止重复统计，
    // 递归公式为 岛屿面积 = 1 + 上 + 下 + 左 + 右。
    private static int dfs(int[][] grid, int row, int column) {
        int rows = grid.length;
        int columns = grid[0].length;

        // 越界或遇到水时，这个方向不能贡献面积
        if (row < 0 || row >= rows || column < 0 || column >= columns
                || grid[row][column] == 0) {
            return 0;
        }

        // 当前陆地先计入面积，再沉降为水，避免被相邻格子重复统计。
        grid[row][column] = 0;
        // 需要 +1 的原因是只要有一块陆地，其面积至少为 1
        return 1 + dfs(grid, row - 1, column)
                + dfs(grid, row + 1, column)
                + dfs(grid, row, column - 1)
                + dfs(grid, row, column + 1);
    }
}
