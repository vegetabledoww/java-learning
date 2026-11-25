// 题面：见同目录 NumberOfIslands.md

public class NumberOfIslands {
    // 解法：主函数按行列扫描网格，每遇到一块未访问的陆地，
    // 岛屿数量加 1，再用 DFS 把这座岛屿的全部陆地沉降为 '0'，
    // 保证每座岛屿只被计数一次。
    public static int numIslands(char[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        int islandCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == '1') {
                    // 发现一座新岛屿，再用 DFS 标记这座岛屿的全部陆地。
                    islandCount++;
                    dfs(grid, row, column);
                }
            }
        }

        return islandCount;
    }

    // 解法：DFS 先写清楚边界条件再递归：越界或遇到水直接返回；
    // 否则把当前陆地沉降为 '0' 避免重复访问，再向上下左右四个方向递归。
    private static void dfs(char[][] grid, int row, int column) {
        int rows = grid.length;
        int columns = grid[0].length;

        // 越界或者遇到水，说明当前方向不能继续搜索。
        if (row < 0 || row >= rows || column < 0 || column >= columns
                || grid[row][column] == '0') {
            return;
        }

        // 先标记为已访问，避免相邻陆地之间反复递归。
        grid[row][column] = '0'; // 单元陆地沉降

        dfs(grid, row - 1, column); // 上
        dfs(grid, row + 1, column); // 下
        dfs(grid, row, column - 1); // 左
        dfs(grid, row, column + 1); // 右
    }
}
