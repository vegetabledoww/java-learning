// 题面：见同目录 QuicksortOptimized.md

public class QuicksortOptimized {
    // 解法：三路快速排序（尾递归消除版）。区间长度不超过阈值 16 时改用插入排序；
    // 否则取区间中点元素为基准，一趟扫描把区间分成“小于基准”“等于基准”“大于基准”
    // 三段，等于段无需再处理；每轮先递归较短一侧，较长一侧留在 while 循环里继续，
    // 等价于尾递归消除，控制递归栈深度。
    public static void quickSort3way(int[] a, int left, int right) {
        final int INSERTION_SORT_THRESHOLD = 16;
        while (left < right) {
            if (right - left + 1 <= INSERTION_SORT_THRESHOLD) {
                insertionSort(a, left, right);
                break;
            }

            int pivot = a[left + (right - left) / 2];
            int lt = left, i = left, gt = right;
            while (i <= gt) {
                if (a[i] < pivot) swap(a, lt++, i++);
                else if (a[i] > pivot) swap(a, i, gt--);
                else i++;
            }

            // 此刻：[left, lt-1] < pivot，[lt, gt] == pivot，[gt+1, right] > pivot
            // 先递归较小的一侧，最小化递归栈深度
            if (lt - left < right - gt) {
                quickSort3way(a, left, lt - 1);
                left = gt + 1; // 尾递归优化：右半部分留到下一轮循环继续排序
            } else {
                quickSort3way(a, gt + 1, right);
                right = lt - 1;
            }
        }
    }

    // 解法：插入排序，处理长度不超过阈值的小区间：
    // 从左到右逐个把 key 向前挪到已排序部分的正确位置。
    private static void insertionSort(int[] a, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= left && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // 解法：交换数组中下标 i、j 的两个元素，对应 C++ 的 std::swap。
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
