// 题面：见同目录 HouseRobber.md

public class HouseRobber {
    // 解法：线性 DP。dp[i] 表示考虑前 i+1 间房屋能偷到的最大金额，
    // 转移为 dp[i] = max(dp[i-1], dp[i-2] + nums[i])，即不偷或偷第 i 间房屋。
    public static int rob(int[] nums) {
        int n = nums.length;
        if (nums.length == 0) return 0;
        if (n == 1) return nums[0];
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[n - 1];
    }
}
