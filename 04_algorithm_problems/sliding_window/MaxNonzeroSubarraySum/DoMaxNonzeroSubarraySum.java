// 题面：见同目录 MaxNonzeroSubarraySum.md

public class DoMaxNonzeroSubarraySum {
    // 解法提示：两个限制——子数组不含 0（遇到 0 时窗口清零、左边界跳到 0 的右侧重启）、
    // 长度不超过 num（窗口超长时收缩左边界）；元素和可能超过 int，用 long 求和。
    // 返回 -1 只是未完成标记，补齐后运行 DoMaxNonzeroSubarraySumMain 应 8/8 passed。

    // TODO：补齐滑动窗口解法。
    public static long GetMaxNonZeroSubarraySum(int[] locs, int num) {
        return -1;
    }

    // 练习后复盘（完成代码后自己回答）：
    // 1. 你如何保证子数组不包含 0？
    // 2. 你如何保证长度不超过 num？
    // 3. 时间复杂度和额外空间复杂度分别是多少？
}
