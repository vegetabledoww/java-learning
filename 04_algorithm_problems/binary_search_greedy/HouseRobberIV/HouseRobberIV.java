import java.util.Arrays;

// 题面：见同目录 HouseRobberIV.md

public class HouseRobberIV {
    // 解法：能力值上限 mx 下做打家劫舍计数 DP（滚动变量）：
    // f1 表示扫描到当前房屋时最多能偷的不相邻房屋数。金额大于 mx 的房屋不能偷，滚动传递 f0 = f1；
    // 能偷则转移 f1 = max(f1, f0 + 1)。最后 f1 >= k 说明上限 mx 下至少能偷 k 间。
    public static boolean check(int[] nums, int k, int mx) {
        int f0 = 0, f1 = 0;
        for (int x : nums) {
            if (x > mx) {
                f0 = f1;
            } else {
                int tmp = f1;
                f1 = Math.max(f1, f0 + 1);
                f0 = tmp;
            }
        }
        return f1 >= k;
    }

    // 解法：二分查找。能力值的答案落在 [0, max(nums)]，right = max(nums)、left = 0；
    // left + 1 < right 时取 mid，check(mid) 成立则收缩 right = mid，否则 left = mid，
    // 循环结束时 right 即最小能力值。
    public static int minCapability(int[] nums, int k) {
        int right = Arrays.stream(nums).max().getAsInt();
        int left = 0;
        while (left + 1 < right) {
            int mid = (left + right) / 2;
            if (check(nums, k, mid)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }
}
