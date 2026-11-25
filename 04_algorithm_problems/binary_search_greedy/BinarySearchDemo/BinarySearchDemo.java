// 题面：见同目录 BinarySearchDemo.md

public class BinarySearchDemo {
    // 解法：闭区间 [left, right] 迭代二分。mid 命中 target 直接返回下标；
    // nums[mid] < target 时收缩左边界（left = mid + 1），否则收缩右边界（right = mid - 1）；
    // 区间搜空（left > right）说明目标不存在，返回 -1。
    public static int binarySearch(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // 这种写法避免直接计算 left + right 可能产生的整数溢出。
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // 解法：递归二分，逻辑与迭代版一致：区间为空（left > right）返回 -1；
    // 命中返回 mid；否则按 nums[mid] 与 target 的大小关系递归搜索右半或左半。
    public static int binarySearchRecursive(int[] nums, int target, int left, int right) {
        // 区间为空，说明目标值不存在。
        if (left > right) {
            return -1;
        }
        int mid = left + (right - left) / 2;
        if (nums[mid] == target) {
            return mid;
        }
        if (nums[mid] < target) {
            return binarySearchRecursive(nums, target, mid + 1, right);
        }
        return binarySearchRecursive(nums, target, left, mid - 1);
    }

    // 解法：找第一次出现位置。命中 target 时先记录答案 answer = mid，
    // 再令 right = mid - 1 继续向左半部分收缩；未命中则按大小移动左右边界。
    public static int findFirst(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                answer = mid;
                // 已经找到一个 target，但左侧可能还有，所以继续搜索左半部分。
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }

    // 解法：找最后一次出现位置，与 findFirst 对称：命中 target 时先记录答案 answer = mid，
    // 再令 left = mid + 1 继续向右半部分收缩。
    public static int findLast(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                answer = mid;
                // 已经找到一个 target，但右侧可能还有，所以继续搜索右半部分。
                left = mid + 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }
}
