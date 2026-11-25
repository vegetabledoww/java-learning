import java.util.Arrays;

// 题面：见同目录 CoinChange.md

public class CoinChange {
    // 解法：完全背包求最少硬币数。dp[i] 表示凑出金额 i 的最少硬币数，
    // 初始化为 amount+1（大于任何可能答案，相当于“无穷大”），dp[0]=0。
    // 每种硬币可以重复使用，因此金额正序遍历。
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // 求最小值，初始化为“无穷大”
        dp[0] = 0;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) { // 完全背包正序遍历
                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}
