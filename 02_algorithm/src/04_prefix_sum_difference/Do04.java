import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * 练习：和为 K 的子数组（LeetCode 560 · 热题 100 · 前缀和）
 *
 * 给定整数数组 nums 和整数 k，返回“元素和恰好为 k”的非空连续子数组个数。
 * 子数组必须连续；不同起止下标分别计数，允许重叠。
 * 数组包含负数和 0，不能直接套用上一课依赖正数单调性的滑动窗口。
 *
 * 示例 1：nums = {1, 1, 1}, k = 2 → 2
 *   两段分别是下标 [0, 1] 和 [1, 2]，虽然内容一样，也要分别计数。
 * 示例 2：nums = {1, 2, 3}, k = 3 → 2（[0, 1] 和 [2, 2]）
 * 示例 3：nums = {1, -1, 0}, k = 0 → 3
 *   三段分别是 [0, 1]、[0, 2]、[2, 2]；空子数组不计数。
 *
 * 输入约定（与原题一致）：
 *   1 <= nums.length <= 20000，-1000 <= nums[i] <= 1000，
 *   -10000000 <= k <= 10000000；nums 不为 null。
 *   在此范围内，累计和、累计和减 k、答案均可使用 int。
 *   全 0 且 k = 0 时答案最大：n*(n+1)/2；n=20000 时为 200010000。
 *
 * 要求：
 *   1. 只在 subarraySum 方法里补齐核心实现，不修改 main 的测试；
 *   2. 返回个数，不需要返回每个区间，也不需要修改 nums；
 *   3. 目标：前缀和 + 哈希表，平均时间 O(n)，额外空间 O(n)；
 *   4. 在 IDEA 的 D:\JavaLearning 工程中运行 main，无需输入，12/12 passed 通关。
 *      文件叫 Do04.java，因为默认包里已经有名为 Do 的类。
 *
 * 分层提示（可以先自己想，再往下看）：
 *   第一层：本课定义 prefix[j] 为前 j 个元素的和。
 *           区间 [i, j-1] 的和为 prefix[j] - prefix[i]。
 *           固定右边界 j，需要找到多少个更早的 i，使这个差等于 k？
 *   第二层：把等式整理为 prefix[i] = prefix[j] - k。
 *           哈希表应该记录“某个前缀和出现过几次”，只记录是否出现是不够的。
 *           不一定要建立完整的 prefix 数组，可以遍历时维护当前累计和。
 *   第三层：别忘记还没读任何元素时，已经存在一次“前缀和为 0”。
 *           处理当前元素后，应先查询历史次数，再记录当前前缀和。
 *           若顺序反过来，k=0 时会不会把一个空区间也算进去？
 *
 * Java 工具提示：
 *   本实现用 long 保存前缀和，因此 Map<Long, Integer> 的键是前缀和，值是出现次数。
 *   泛型中使用包装类型 Long、Integer，不能直接写 long、int；可用 HashMap 创建。
 *   map.getOrDefault(key, 0)：取对应的次数；键不存在时得到 0。
 *   map.put(key, value)：写入或覆盖次数；次数加 1 要先读旧值再写回。
 *   类比 C++ 的 unordered_map<long long, int>；Java 的 get 不会自动插入缺失的键。
 *
 * 建议：先用纸笔模拟 {1, -1, 0}、k=0，写出每一步累计和、查询值和历史次数。
 *       想先写 O(n²) 版本验证思路也可以，最后再优化；第 12 例是大规模用例。
 */
public class Do04 {
    public static int subarraySum(int[] nums, int k) {
        int n = nums.length;

        // 第一步：先建立前缀和数组，s[i] 表示前 i 个元素的和。
        // new long[n + 1] 默认全部为 0，因此 s[0] = 0 不用单独赋值。
        long[] s = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            s[i] = s[i - 1] + nums[i - 1];
        }

        // 第二步：从左往右扫描每个右端点 j，表中只记录更早的前缀。
        Map<Long, Integer> mp = new HashMap<>();
        mp.put(s[0], 1);  // 空前缀出现过一次，让起点为 0 的区间也能被统计。

        int res = 0;
        for (int j = 1; j <= n; j++) {
            // 查历史：不存在时取 0；对应 C++ 的 mp[s[j] - k] 查询效果。
            res += mp.getOrDefault(s[j] - k, 0);
            // 再登记当前前缀；Java 不能直接写 mp[s[j]]++。
            mp.put(s[j], mp.getOrDefault(s[j], 0) + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 1, 1},
                {1, 2, 3},
                {1},
                {1},
                {0},
                {0, 0, 0},
                {1, -1, 0},
                {1, -1, 1, -1},
                {-1, -1, 1},
                {1, -1, 1},
                {1, 2},
                new int[20000]
        };
        int[] targets = {2, 3, 1, 0, 0, 0, 0, 0, -1, 1, 10, 0};
        int[] expected = {2, 2, 1, 0, 1, 6, 3, 4, 3, 3, 0, 200010000};

        int passed = 0;
        for (int i = 0; i < inputs.length; i++) {
            int result = subarraySum(inputs[i].clone(), targets[i]);
            boolean ok = result == expected[i];
            if (ok) {
                passed++;
            }
            String inputText = inputs[i].length <= 12
                    ? Arrays.toString(inputs[i]) : "all zeros, length = " + inputs[i].length;
            System.out.println("case " + (i + 1) + ": nums = " + inputText
                    + ", k = " + targets[i]
                    + ", expected = " + expected[i]
                    + ", got = " + result
                    + ", " + (ok ? "PASS" : "FAIL"));
        }
        System.out.println(passed + "/" + inputs.length + " passed");
    }
}
