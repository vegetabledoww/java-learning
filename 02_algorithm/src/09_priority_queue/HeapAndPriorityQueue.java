import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class HeapAndPriorityQueue {

    /*
     * 题面（LeetCode 215 · 数组中第 K 个最大元素 · Medium · 热题 100）
     *
     * 给定整数数组 numbers 和整数 k，返回数组中第 k 个最大的元素。
     * 注意：是排序后的第 k 个最大元素，不是第 k 个不同的元素。
     *
     * 示例 1：numbers = [3,2,1,5,6,4], k = 2 → 5
     * 示例 2：numbers = [3,2,3,1,2,4,5,5,6], k = 4 → 4
     *
     * 提示：1 <= k <= numbers.length <= 10^5
     * 排序后直接取是 O(n log n)；官方进阶：你能不排序解决吗？
     * ——本题的堆解法是 O(n log k)，还有更极致的快速选择 O(n)（选做）。
     */
    // 解法：小顶堆只保留“当前最大的 k 个数”，堆顶就是第 k 大
    // 反直觉点：求“最大的 k 个”用的却是“最小堆”——堆顶是守门员，
    // 新来的数必须比它大才有资格留下，比它小的直接淘汰
    public static int findKthLargest(int[] numbers, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int number : numbers) {
            if (minHeap.size() < k) {
                // 堆没满：先来先得，直接入堆
                minHeap.offer(number);
            } else if (number > minHeap.peek()) {
                // 堆已满：比堆顶（当前第 k 大）大，才能换掉守门员
                minHeap.poll();
                minHeap.offer(number);
            }
            // 比堆顶小或相等：直接忽略，它进不了前 k 名
        }
        // 堆里正好剩 k 个数，堆顶就是其中最小的一个 = 全体第 k 大
        return minHeap.peek();
    }

    /*
     * 题面（LeetCode 347 · 前 K 个高频元素 · Medium · 热题 100）
     *
     * 给定整数数组 numbers 和整数 k，返回其中出现频率前 k 高的元素
     * （顺序不限）。题目保证答案唯一。
     *
     * 示例 1：numbers = [1,1,1,2,2,3], k = 2 → [1,2]
     * 示例 2：numbers = [1], k = 1 → [1]
     *
     * 提示：1 <= numbers.length <= 10^5
     * 官方进阶：时间复杂度优于 O(n log n)？
     * ——哈希计数（第 08 课）+ 大小为 k 的堆（本课）= O(n log k)。
     */
    // 解法：两步走。第一步 HashMap 统计频率；第二步把“元素+频率”
    // 放进按频率比较的小顶堆，堆保持 size <= k，最后弹出 k 个
    public static int[] topKFrequent(int[] numbers, int k) {
        // 第 08 课的频率统计套路
        HashMap<Integer, Integer> counts = new HashMap<>();
        for (int number : numbers) {
            counts.put(number, counts.getOrDefault(number, 0) + 1);
        }
        // 堆里放 Map.Entry（键=元素，值=频率），按“值”（频率）比较
        // 这个 Comparator 写法就是第 06 课学的 lambda 比较
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                // 堆超过 k 个：把频率最小的挤掉（它进不了前 k 名）
                minHeap.poll();
            }
        }
        // 从堆里弹出的是频率“从小到大”，而答案要“从大到小”——倒着填
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll().getKey();
        }
        return result;
    }

    /*
     * 题面（LeetCode 23 · 合并 K 个升序链表 · Hard · 热题 100）
     *
     * 给你一个链表数组 lists，每个链表都已按升序排列。请你将所有
     * 链表合并成一个升序链表并返回。
     *
     * 示例：lists = [[1,4,5],[1,3,4],[2,6]] → [1,1,2,3,4,4,5,6]
     *
     * 提示：0 <= k <= 10^4 条链表，节点总数 0 <= n <= 10^4
     *
     * 注：本课用 k 个升序 int[] 代替链表——堆的用法和思想完全一样，
     * 只省掉链表节点的定义，等以后接触链表时再回来写链表版。
     *
     * 三种做法对比：
     *   拼一起排序       O(n log n)
     *   逐条两两合并     O(n·k)
     *   堆（k 路归并）   O(n log k)  ← 本题
     */
    // 解法：k 路归并。堆里放着每条数组的“当前代表”（值+位置），
    // 每次弹出全局最小的那个进结果，再把它所在数组的下一个补进堆
    // 堆里的 int[] 含义：[值, 第几条数组, 该数组的第几个]
    public static int[] mergeKSorted(int[][] lists) {
        // 按第一个分量（值）比较，所以堆顶永远是当前全局最小
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int row = 0; row < lists.length; row++) {
            if (lists[row].length > 0) {
                minHeap.offer(new int[]{lists[row][0], row, 0});
            }
        }
        List<Integer> merged = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            merged.add(top[0]);
            int row = top[1];
            int col = top[2] + 1;
            // 弹出的是谁，就补谁的下一个——保证每条队伍始终有一个代表在场
            if (col < lists[row].length) {
                minHeap.offer(new int[]{lists[row][col], row, col});
            }
        }
        int[] result = new int[merged.size()];
        for (int i = 0; i < merged.size(); i++) {
            result[i] = merged.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        // 测试 1：第 K 个最大元素
        int[] numbers = {3, 2, 1, 5, 6, 4};
        System.out.println("kth largest (k=2) = " + findKthLargest(numbers, 2));
        System.out.println("kth largest (k=4) = " + findKthLargest(numbers, 4));

        // 测试 2：前 K 个高频元素
        int[] freq = {1, 1, 1, 2, 2, 3};
        System.out.println("top 2 frequent = " + Arrays.toString(topKFrequent(freq, 2)));

        // 测试 3：合并 K 个升序数组（LC 23 的数组版）
        int[][] lists = {{1, 4, 5}, {1, 3, 4}, {2, 6}};
        System.out.println("merged = " + Arrays.toString(mergeKSorted(lists)));
    }
}
