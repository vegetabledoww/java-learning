// 题面：见同目录 EditDistance.md

public class EditDistance {
    // 解法：二维动态规划。dp[i][j] 表示将 s 的前 i 个字符更改为 t 的前 j 个字符所需的最少
    // 编辑步数；首行首列分别表示把 s 变成空串、把空串变成 t 的步数。
    // 字符相同时直接继承左上角，否则在增（左）、删（上）、改（左上）三种转移中取最小值加一。
    public static int minDistance(String s, String t) {
        int n = s.length(), m = t.length();
        int[][] dp = new int[n + 1][m + 1];
        // 状态转移：首行首列
        for (int i = 1; i <= n; i++) {
            dp[i][0] = i;
        }
        for (int j = 1; j <= m; j++) {
            dp[0][j] = j;
        }
        // 状态转移，其余行和列
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) // 此时不用修改
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    // 三个状态分别对应增、删、改
                    dp[i][j] = Math.min(Math.min(dp[i][j - 1], dp[i - 1][j]), dp[i - 1][j - 1]) + 1;
            }
        }
        return dp[n][m];
    }
}
