// SudokuSolver 的自测入口：运行 main，显示 2/2 passed 即通过。

public class SudokuSolverMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把 9x9 棋盘格式化成字符串：每行 9 个字符，行与行之间用换行符分隔。
    private static String Format(char[][] board) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            if (i > 0) {
                builder.append('\n');
            }
            builder.append(board[i]);
        }
        return builder.toString();
    }

    // 复制棋盘：solveSudoku 会就地修改，先留一份原棋盘，求解在副本上进行。
    private static char[][] CopyBoard(char[][] board) {
        char[][] copy = new char[9][9];
        for (int i = 0; i < 9; i++) {
            copy[i] = board[i].clone();
        }
        return copy;
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 两个示例的唯一解棋盘：即示例二输入补上左上角 '5'，第一行为 534678912。
        String solvedBoard = String.join("\n",
                "534678912", "672195348", "198342567", "859761423", "426853791",
                "713924856", "961537284", "287419635", "345286179");

        // 示例一：经典残局，唯一解第一行为 534678912。
        char[][] puzzle1 = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        char[][] solved1 = CopyBoard(puzzle1);
        SudokuSolver.solveSudoku(solved1);
        failed += CheckCase(++total, solvedBoard, Format(solved1));

        // 示例二：只缺少左上角数字的合法棋盘，解出左上角为 '5'。
        char[][] puzzle2 = {
            {'.','3','4','6','7','8','9','1','2'},
            {'6','7','2','1','9','5','3','4','8'},
            {'1','9','8','3','4','2','5','6','7'},
            {'8','5','9','7','6','1','4','2','3'},
            {'4','2','6','8','5','3','7','9','1'},
            {'7','1','3','9','2','4','8','5','6'},
            {'9','6','1','5','3','7','2','8','4'},
            {'2','8','7','4','1','9','6','3','5'},
            {'3','4','5','2','8','6','1','7','9'}
        };
        char[][] solved2 = CopyBoard(puzzle2);
        SudokuSolver.solveSudoku(solved2);
        failed += CheckCase(++total, solvedBoard, Format(solved2));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
