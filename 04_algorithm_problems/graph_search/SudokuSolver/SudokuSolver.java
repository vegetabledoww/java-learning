import java.util.ArrayList;
import java.util.List;

// 题面：见同目录 SudokuSolver.md

public class SudokuSolver {
    private static boolean[][] line = new boolean[9][9];
    private static boolean[][] column = new boolean[9][9];
    private static boolean[][][] block = new boolean[3][3][9];
    private static boolean valid;
    private static List<int[]> spaces = new ArrayList<>(); // 保存需要填入数字的空位

    // 解法：回溯。先把每行/每列/每个 3x3 宫已出现的数字记入 line/column/block
    // 三个标记数组，空白格坐标存入 spaces；DFS 按顺序逐个填空位，枚举数字 1~9，
    // 与三个标记数组都不冲突就填入并递归，回溯时撤销标记；
    // valid 置 true 表示找到解，所有枚举循环随即终止。
    public static void solveSudoku(char[][] board) {
        // 每次求解前清空全局状态，保证可以连续处理多个棋盘。
        line = new boolean[9][9];
        column = new boolean[9][9];
        block = new boolean[3][3][9];
        spaces = new ArrayList<>();
        valid = false;

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    spaces.add(new int[]{i, j}); // 将待填的位置记录到 spaces 中
                } else {
                    int digit = board[i][j] - '0' - 1; // 将残局已有数字记录下来
                    line[i][digit] = column[j][digit] = block[i / 3][j / 3][digit] = true; // 标记这些数字
                }
            }
        }
        dfs(board, 0);
    }

    // 解法：DFS 枚举 spaces[pos] 处可填的数字：能填就标记并递归深入，
    // 返回后撤销标记以便回溯；valid 为 true 后不再继续枚举。
    private static void dfs(char[][] board, int pos) {
        if (spaces.size() == pos) {
            valid = true; // 递归终止条件
            return;
        }
        int[] space = spaces.get(pos);
        int i = space[0];
        int j = space[1];
        for (int digit = 0; digit < 9 && !valid; digit++) {
            if (!line[i][digit] && !column[j][digit] && !block[i / 3][j / 3][digit]) {
                line[i][digit] = column[j][digit] = block[i / 3][j / 3][digit] = true;
                board[i][j] = (char) (digit + '0' + 1); // int 转 char
                dfs(board, pos + 1);
                line[i][digit] = column[j][digit] = block[i / 3][j / 3][digit] = false;
            }
        }
    }
}
