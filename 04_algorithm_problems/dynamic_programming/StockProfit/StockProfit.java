// 题面：见同目录 StockProfit.md

public class StockProfit {
    // 解法：只买卖一次（LeetCode 121）。dp[i][0/1] 表示第 i 天结束未持有/持有股票的最大利润，
    // 未持有由“昨天未持有”或“今天卖出”转移，持有由“昨天持有”或“今天以历史最低价买入”转移。
    public static int maxProfit1(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        // 两个初始状态
        dp[0][0] = 0;          // 第0天 没持有股票
        dp[0][1] = -prices[0]; // 第0天 持有股票
        // 解释两个状态：
        // dp[i][0]
        // i表示第i天
        // 0 表示没持有股票，1表示持有股票
        for (int i = 1; i < n; ++i) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);
            dp[i][1] = Math.max(dp[i - 1][1], -prices[i]);
        }
        return dp[n - 1][0];
    }

    // 解法：可多次买卖（LeetCode 122）。与只买卖一次的唯一区别是买入转移：
    // 持有可由“昨天未持有的利润 - 今天价格”得到，其余与 maxProfit1 相同。
    public static int maxProfit2(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        dp[0][0] = 0;
        dp[0][1] = -prices[0];
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i]);
        }
        return dp[n - 1][0];
    }

    // 解法：最多两笔交易（LeetCode 123）。三维 dp[i][k][0/1] 表示第 i 天完成至多 k 笔交易时
    // 未持有/持有的最大利润；第 0 天初始化为 0 与 -prices[0]，
    // 卖出为 dp[i-1][k][1]+prices[i]，买入为 dp[i-1][k-1][0]-prices[i]。
    public static int maxProfit3(int[] prices) {
        int kMax = 2, n = prices.length;
        int[][][] dp = new int[n][kMax + 1][2];
        for (int i = 0; i < n; i++) {
            for (int k = kMax; k >= 1; k--) {
                if (i - 1 == -1) {
                    dp[i][k][0] = 0;
                    dp[i][k][1] = -prices[0];
                    continue;
                }
                dp[i][k][0] = Math.max(dp[i - 1][k][0], dp[i - 1][k][1] + prices[i]); // 卖
                dp[i][k][1] = Math.max(dp[i - 1][k][1], dp[i - 1][k - 1][0] - prices[i]); // 买
            }
        }
        return dp[n - 1][kMax][0];
    }

    // 解法：最多 k 笔交易（LeetCode 188）。与 maxProfit3 的三维转移完全相同，
    // 只是交易上限由 2 泛化为参数 k。
    public static int maxProfit4(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][k + 1][2];
        for (int i = 0; i < n; i++) {
            for (int j = k; j >= 1; j--) {
                if (i - 1 == -1) {
                    dp[i][j][0] = 0;
                    dp[i][j][1] = -prices[i];
                    continue;
                }
                dp[i][j][0] = Math.max(dp[i - 1][j][0], dp[i - 1][j][1] + prices[i]);
                dp[i][j][1] = Math.max(dp[i - 1][j][1], dp[i - 1][j - 1][0] - prices[i]);
            }
        }
        return dp[n - 1][k][0];
    }
}
