import java.util.Arrays;

/*
 * 练习：盛最多水的容器（LeetCode 11 · 热题 100 · 对撞指针）
 *
 * 给定长度为 n 的整数数组 height，n 条垂直线，第 i 条线的两个端点是
 * (i, 0) 和 (i, height[i])。找出其中的两条线，使它们与 x 轴共同构成的
 * 容器能容纳最多的水，返回最大容量。
 *
 * 容量 = min(height[i], height[j]) × (j - i)，下标从 0 开始，2 <= n。
 *
 * 示例 1：height = {1, 8, 6, 2, 5, 4, 8, 3, 7} → 49（下标 1 和 8：min(8, 7) × 7）
 * 示例 2：height = {1, 1} → 1
 *
 * 要求：
 *   1. 只在 maxArea 方法里写代码，不要修改 main 里的测试；
 *   2. 时间复杂度 O(n)，空间 O(1)；
 *   3. 在 IDEA 中运行 main，显示 5/5 passed 即完成。
 *
 * 提示：
 *   - 水量由较短的那条线决定（木桶原理）；
 *   - 用第 02 课的“安全丢弃”思路：移动指针前先问自己
 *     “扔掉这一侧，会不会错过最优解？”
 */
public class Do {
    public static int maxArea(int[] height)
    {
        int left = 0, right = height.length - 1;
        int max_sum = 0;
        while (left < right)//没有相撞
        {
            max_sum = Math.max(max_sum,(right - left) * Math.min(height[left], height[right]));
            if (height[left] > height[right])
            {
                right--;
            }else{
                left++;
            }
        }
        return max_sum;
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 8, 6, 2, 5, 4, 8, 3, 7},
                {1, 1},
                {4, 3, 2, 1, 4},
                {1, 2, 1},
                {2, 3, 4, 5, 18, 17, 6}
        };
        int[] expected = {49, 1, 16, 2, 17};

        int passed = 0;
        for (int i = 0; i < inputs.length; i++) {
            int[] height = inputs[i].clone();
            int result = maxArea(height);
            boolean ok = result == expected[i];
            if (ok) {
                passed++;
            }
            System.out.println("case " + (i + 1) + ": height = " + Arrays.toString(inputs[i])
                    + ", expected = " + expected[i]
                    + ", got = " + result
                    + ", " + (ok ? "PASS" : "FAIL"));
        }
        System.out.println(passed + "/" + inputs.length + " passed");
    }
}
