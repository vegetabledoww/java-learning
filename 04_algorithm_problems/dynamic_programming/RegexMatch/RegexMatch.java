// 题面：见同目录 RegexMatch.md

public class RegexMatch {
    // 解法：动态规划。f[i][j] 表示 s 的前 i 个字符与 p 的前 j 个字符是否匹配，f[0][0]=true。
    // 遇到 '*'：前一元素出现零次对应 f[i][j-2]；前一元素可匹配 s 的第 i 个字符时，
    // 出现多次对应 f[i-1][j]。遇到普通字符或 '.'：可匹配时对应 f[i-1][j-1]。
    public static boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        boolean[][] f = new boolean[m + 1][n + 1];
        f[0][0] = true;
        for (int i = 0; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (p.charAt(j - 1) == '*') {
                    f[i][j] |= f[i][j - 2];
                    if (matches(s, p, i, j - 1)) {
                        f[i][j] |= f[i - 1][j];
                    }
                } else {
                    if (matches(s, p, i, j)) {
                        f[i][j] |= f[i - 1][j - 1];
                    }
                }
            }
        }
        return f[m][n];
    }

    // 判断 s 的第 i 个字符与 p 的第 j 个字符是否匹配，'.' 可匹配任意单个字符。
    private static boolean matches(String s, String p, int i, int j) {
        if (i == 0) {
            return false;
        }
        if (p.charAt(j - 1) == '.') {
            return true;
        }
        return s.charAt(i - 1) == p.charAt(j - 1);
    }
}
