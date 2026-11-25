// BinarySearchDemo 的自测入口：运行 main，显示 11/11 passed 即通过。

public class BinarySearchDemoMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        int[] nums1 = {1, 3, 5, 7, 9};

        // 示例一：迭代二分，7 位于下标 3。
        failed += CheckCase(++total, 3, BinarySearchDemo.binarySearch(nums1, 7));

        // 示例一：递归二分，7 位于下标 3。
        failed += CheckCase(++total, 3,
                BinarySearchDemo.binarySearchRecursive(nums1, 7, 0, nums1.length - 1));

        int[] nums2 = {1, 2, 2, 2, 3};

        // 示例二：第一次出现，2 位于下标 1。
        failed += CheckCase(++total, 1, BinarySearchDemo.findFirst(nums2, 2));

        // 示例二：最后一次出现，2 位于下标 3。
        failed += CheckCase(++total, 3, BinarySearchDemo.findLast(nums2, 2));

        // 目标值不存在，返回 -1。
        failed += CheckCase(++total, -1, BinarySearchDemo.binarySearch(nums1, 8));

        // 查找第一个元素，位于下标 0。
        failed += CheckCase(++total, 0, BinarySearchDemo.binarySearch(nums1, 1));

        // 查找最后一个元素，位于下标 4。
        failed += CheckCase(++total, 4, BinarySearchDemo.binarySearch(nums1, 9));

        int[] emptyNums = {};

        // 空数组：迭代二分返回 -1。
        failed += CheckCase(++total, -1, BinarySearchDemo.binarySearch(emptyNums, 1));

        // 空数组：递归二分返回 -1。
        failed += CheckCase(++total, -1,
                BinarySearchDemo.binarySearchRecursive(emptyNums, 1, 0, emptyNums.length - 1));

        // 空数组：第一次出现返回 -1。
        failed += CheckCase(++total, -1, BinarySearchDemo.findFirst(emptyNums, 1));

        // 空数组：最后一次出现返回 -1。
        failed += CheckCase(++total, -1, BinarySearchDemo.findLast(emptyNums, 1));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
