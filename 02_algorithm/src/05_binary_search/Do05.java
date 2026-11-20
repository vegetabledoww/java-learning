import java.util.Arrays;

/*
 * 二分查找实战：
 *   LC 704：二分查找
 *   LC 35 ：搜索插入位置
 *
 * 原题中 nums 严格递增，不含重复值，且长度至少为 1。
 * 本练习另外加入空数组和 LC 35 的重复值扩展，用于检查边界。
 * 只修改 search 和 searchInsert 两个方法，不要修改 main 测试。
 * 两个方法都使用闭区间 [left, right]，下标从 0 开始。
 * 不直接调用 BinarySearch.java 或 Arrays.binarySearch，自己写出循环。
 * 目标：时间 O(log n)，额外空间 O(1)，不修改输入数组。
 * 运行 main，显示 12/12 passed 即完成，不需要控制台输入。
 *
 * LC 704：找到 target 返回下标，找不到返回 -1。
 * 例如 nums = {-1, 0, 3, 5, 9, 12}，target = 9，返回 4。
 *
 * LC 35：找到 target 返回它的下标；找不到返回它应该插入的位置。
 * 例如 {1, 3, 5, 6}：target=5 返回 2，target=2 返回 1，target=7 返回 4。
 *
 * 提示：
 *   - LC 704 相等时立即返回；小于时 left = mid + 1；大于时 right = mid - 1。
 *   - LC 35 要找“第一个 >= target 的位置”。相等时不要立即返回，继续向左找。
 *   - 如果整个数组都小于 target，LC 35 的答案是 nums.length，表示插到末尾。
 *   - 空数组时，LC 704 返回 -1，LC 35 返回 0。
 */
public class Do05 {
    // LeetCode 704：二分查找
    public static int search(int[] nums, int target) {
        // TODO：补齐普通二分查找。
        return -1;
    }

    // LeetCode 35：搜索插入位置，也就是第一个 >= target 的位置。
    public static int searchInsert(int[] nums, int target) {
        // TODO：补齐 lowerBound。
        return -1;
    }

    public static void main(String[] args) {
        int[][] inputs704 = {
                {-1, 0, 3, 5, 9, 12},
                {-1, 0, 3, 5, 9, 12},
                {5},
                {-1, 0, 3, 5, 9, 12},
                {},
                {1, 3, 5, 6}
        };
        int[] targets704 = {9, 2, 5, -1, 1, 7};
        int[] expected704 = {4, -1, 0, 0, -1, -1};

        int[][] inputs35 = {
                {1, 3, 5, 6},
                {1, 3, 5, 6},
                {1, 3, 5, 6},
                {1, 3, 5, 6},
                {1, 3, 3, 3, 5},
                {}
        };
        int[] targets35 = {5, 2, 7, 0, 3, 4};
        int[] expected35 = {2, 1, 4, 0, 1, 0};

        int passed = 0;
        for (int i = 0; i < inputs704.length; i++) {
            int result = search(inputs704[i].clone(), targets704[i]);
            boolean ok = result == expected704[i];
            if (ok) passed++;
            System.out.println("LC704 case " + (i + 1)
                    + ": nums = " + Arrays.toString(inputs704[i])
                    + ", target = " + targets704[i]
                    + ", expected = " + expected704[i]
                    + ", got = " + result
                    + ", " + (ok ? "PASS" : "FAIL"));
        }
        for (int i = 0; i < inputs35.length; i++) {
            int result = searchInsert(inputs35[i].clone(), targets35[i]);
            boolean ok = result == expected35[i];
            if (ok) passed++;
            System.out.println("LC35  case " + (i + 1)
                    + ": nums = " + Arrays.toString(inputs35[i])
                    + ", target = " + targets35[i]
                    + ", expected = " + expected35[i]
                    + ", got = " + result
                    + ", " + (ok ? "PASS" : "FAIL"));
        }
        System.out.println(passed + "/" + (inputs704.length + inputs35.length) + " passed");
    }
}
