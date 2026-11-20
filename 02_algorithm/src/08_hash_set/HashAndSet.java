import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class HashAndSet {

    /*
     * 题面（LeetCode 1 · 两数之和 · Easy · 热题 100 第 1 题）
     *
     * 给定一个整数数组 numbers 和目标值 target，找出数组中和为目标值
     * 的那两个整数，返回它们的数组下标。每个输入恰好有一个解，
     * 同一个元素不能使用两次。
     *
     * 示例：numbers = [2,7,11,15], target = 9 → [0,1]（2 + 7 = 9）
     *
     * 提示：2 <= numbers.length <= 10^4
     * 暴力是 O(n^2)：每个数和它后面的每个数配对检查。
     * 官方进阶：你能想出 O(n) 的算法吗？——就是本题的哈希解法。
     */
    // 解法：HashMap 存“值 → 下标”。每来一个数，先查“凑成 target 还缺的数”见没见过
    public static int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            // 需要的补数：target - 当前值
            int need = target - numbers[i];
            if (seen.containsKey(need)) {
                // 见过：之前那个数的下标 + 当前下标就是答案
                return new int[]{seen.get(need), i};
            }
            // 没见过：把当前“值 → 下标”记入户口簿，供后面的数来查
            // 注意先查再存：避免把当前元素自己当成补数
            seen.put(numbers[i], i);
        }
        return new int[]{-1, -1};
    }

    /*
     * 题面（LeetCode 49 · 字母异位词分组 · Medium · 热题 100）
     *
     * 给你一个字符串数组 words，请将字母异位词组合在一起，
     * 返回分组结果（分组之间的顺序不限）。
     * 异位词：字母相同、每个字母出现次数也相同，但顺序可以不同，
     * 例如 "eat"、"tea"、"ate" 互为异位词。
     *
     * 示例：words = ["eat","tea","tan","ate","nat","bat"]
     * → [["eat","tea","ate"], ["tan","nat"], ["bat"]]
     *
     * 提示：1 <= words.length <= 10^4，每个单词只含小写字母、
     * 长度不超过 100
     *
     * 联系：你在 Do03（LC 438）里已经用 int[26] 统计过字母次数——
     * 那就是手写哈希。本题要做的，是把“26 格计数表相同的词”归成一组。
     */
    // 解法：HashMap<String, List<String>> 分组。关键在 key 的设计：
    // 同一组异位词的 26 格计数表完全相同 → 把计数表转成字符串当钥匙
    public static List<List<String>> groupAnagrams(String[] words) {
        HashMap<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            // 生成这把钥匙：统计字母次数（和 Do03 一样）
            int[] counts = new int[26];
            for (int i = 0; i < word.length(); i++) {
                counts[word.charAt(i) - 'a']++;
            }
            // 计数表 → 字符串，作为分组的 key
            // （数组内容相同则字符串相同，异位词拿到同一把钥匙）
            String key = Arrays.toString(counts);
            if (!groups.containsKey(key)) {
                // 第一次见到这把钥匙：开一个新组
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(word);
        }
        // HashMap.values() 是所有组；包装成 ArrayList 返回
        return new ArrayList<>(groups.values());
    }

    /*
     * 题面（LeetCode 128 · 最长连续序列 · Medium · 热题 100）
     *
     * 给定一个未排序的整数数组 numbers，找出数字连续的最长序列的长度
     * （序列元素在数组中出现过即可，不要求在原数组里连续）。
     * 要求：O(n) 时间完成——先排序再扫是 O(n log n)，不满足要求。
     *
     * 示例 1：numbers = [100,4,200,1,3,2]     → 4（序列 [1,2,3,4]）
     * 示例 2：numbers = [0,3,7,2,5,8,4,6,0,1] → 9（序列 [0,1,...,8]）
     *
     * 提示：0 <= numbers.length <= 10^5（注意：数组可能为空）
     */
    // 解法：HashSet。先全部去重入集合；只从“序列起点”开始向右数——
    // 起点 = 自己的 number-1 不在集合里，否则跳过（它会被自己的序列头数到）
    public static int longestConsecutive(int[] numbers) {
        HashSet<Integer> set = new HashSet<>();
        for (int number : numbers) {
            set.add(number);
        }
        int best = 0;
        for (int number : set) {
            // 不是序列起点：跳过，等它的序列头来数它
            if (set.contains(number - 1)) {
                continue;
            }
            // 是起点：从 1 开始向右数连续的下一个数
            int length = 1;
            while (set.contains(number + length)) {
                length++;
            }
            if (length > best) {
                best = length;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        // 测试 1：两数之和
        int[] numbers = {2, 7, 11, 15};
        System.out.println("twoSum(9) = " + Arrays.toString(twoSum(numbers, 9)));

        // 测试 2：字母异位词分组
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> groups = groupAnagrams(words);
        for (List<String> group : groups) {
            System.out.println("group = " + group);
        }

        // 测试 3：最长连续序列
        int[] sequence = {100, 4, 200, 1, 3, 2};
        System.out.println("longest consecutive = " + longestConsecutive(sequence));

        // 额外演示：getOrDefault 频率统计——哈希最常用的日常套路
        String[] fruits = {"apple", "pear", "apple", "fig", "apple", "pear"};
        HashMap<String, Integer> counts = new HashMap<>();
        for (String fruit : fruits) {
            counts.put(fruit, counts.getOrDefault(fruit, 0) + 1);
        }
        System.out.println("fruit counts = " + counts);
    }
}
