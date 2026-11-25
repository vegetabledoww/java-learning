// 题面：见同目录 HouseRobberII.md

public class HouseRobberII {
    // 解法：环形拆成两条线性链。dp1 只考虑第 0..n-2 间（不含最后一间），
    // dp2 只考虑第 1..n-1 间（不含第一间），两者分别做线性打家劫舍后取较大值。
    public static int rob2(int[] nums) {
        int n = nums.length;
        if (nums.length == 0) return 0;
        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);

        int[] dp1 = new int[n - 1]; // 偷首家
        dp1[0] = nums[0];
        dp1[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i <= n - 2; i++) {
            dp1[i] = Math.max(dp1[i - 1], dp1[i - 2] + nums[i]);
        }

        int[] dp2 = new int[n]; // 偷末家
        dp2[1] = nums[1];
        dp2[2] = Math.max(nums[1], nums[2]);
        for (int i = 3; i <= n - 1; i++) {
            dp2[i] = Math.max(dp2[i - 1], dp2[i - 2] + nums[i]);
        }
        return Math.max(dp1[n - 2], dp2[n - 1]);
    }
}
