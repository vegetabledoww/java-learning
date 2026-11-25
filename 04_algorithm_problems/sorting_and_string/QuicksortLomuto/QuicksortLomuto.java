// 题面：见同目录 QuicksortLomuto.md

public class QuicksortLomuto {
    // 解法：Lomuto 分区快速排序的简洁接口，对整个数组排序，
    // 内部转调递归主体 quickSort(arr, 0, arr.length - 1)。
    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    // 解法：递归主体。low >= high 时区间至多一个元素，天然有序，直接返回；
    // 否则先做 Lomuto 分区，把基准放到最终位置 pi，再递归排序 pi 两侧区间。
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high); // pi 是分区操作返回的基准索引
            quickSort(arr, low, pi - 1); // 递归排序基准左边的子数组
            quickSort(arr, pi + 1, high); // 递归排序基准右边的子数组
        }
    }

    // 解法：分区函数（Lomuto 方案）。取区间最右元素为基准，i 维护“小于等于基准”
    // 区域的右边界，j 从左扫到 high，遇到小于等于基准的元素就把它交换进该区域，
    // 最后把基准交换到 i+1，使其左侧都不大于它、右侧都大于它，返回 i+1。
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // 选择最右边的元素作为基准
        int i = low - 1; // 指向小于基准区域的最后一个元素
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) { // 如果当前元素小于等于基准
                i++;
                swap(arr, i, j); // 将当前元素交换到小于基准的区域
            }
        }
        swap(arr, i + 1, high); // 将基准元素交换到正确位置 (i+1)
        return i + 1;
    }

    // 解法：交换数组中下标 i、j 的两个元素，对应 C++ 的 std::swap。
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
