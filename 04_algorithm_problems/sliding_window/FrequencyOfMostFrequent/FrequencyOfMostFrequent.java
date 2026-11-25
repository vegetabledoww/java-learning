import java.util.Arrays;

// 题面：见同目录 FrequencyOfMostFrequent.md

public class FrequencyOfMostFrequent {
    // 解法：排序 + 前缀和 + 滑动窗口。排序后把窗口内所有元素都增加到最右边的
    // nums[right]，所需操作次数 cost = 目标总和 - 窗口原来的总和；cost 超过 k 时
    // 收缩左边界，每个合法窗口长度的最大值即为答案。
    // 注意：与 C++ 一致，本方法会对 nums 就地排序。
    public static int maxFrequency(int[] nums, int k) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int n = nums.length;
        long[] prefix = new long[n + 1]; // prefix[i] 表示 nums[0] 到 nums[i-1] 的元素之和
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int left = 0;
        int answer = 1;
        for (int right = 0; right < n; right++) {
            // 把窗口内所有元素增加到 nums[right] 所需要的操作次数。
            long windowSum = prefix[right + 1] - prefix[left];
            long cost = (long) nums[right] * (right - left + 1) - windowSum;

            // 操作次数超过 k 时，缩小窗口，直到当前窗口重新合法。
            while (cost > k) {
                left++;
                windowSum = prefix[right + 1] - prefix[left];
                cost = (long) nums[right] * (right - left + 1) - windowSum;
            }
            // 此时窗口内所有元素都可以增加到 nums[right]，窗口长度即候选答案。
            answer = Math.max(answer, right - left + 1);
        }
        return answer;
    }
}
