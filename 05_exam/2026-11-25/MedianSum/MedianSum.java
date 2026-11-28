import java.util.*;

// 题面：见同目录 MedianSum.md

public class MedianSum {
    public static long Median_sum(int [] numbers)
    {
        long ret = 0;
        int n = numbers.length;
        for (int l = 0; l < n; l++) {
            List<Integer>sorted = new ArrayList<>();
            for(int r = l; r < n; r++)
            {
                //二分插入
                //Collections类似C++中的algorithm，里面有很多的函数
                //binarySearch 是其中的静态方法，对已排序的 List 做二分查找
                //在一个已经排好序的 List 里，用二分查找找 key。找到就返回它的下标（≥0）；没找到就返回一个负数，告诉你"它应该插在哪"。
                int idx = Collections.binarySearch(sorted, numbers[r]);
                //返回非负 = 找到了，就是索引；返回负数 = 没找到，-ret-1 才是插入点。
                //还原插入点：if (ret < 0) ret = -ret - 1; 等价于 C++ 的 lower_bound。
                //题目保证元素各不相同，而 sorted 里存的是 numbers[l..r-1] 的元素，numbers[r] 是新元素，所以它在 sorted 里一定不存在。
                //因此这里 idx 几乎总是负数
                if(idx < 0) idx = -idx - 1;
                sorted.add(idx,numbers[r]);//把 idx 及其后的元素整体后移一位，在空出的 idx 位置放入 x(o(n)的时间复杂度)
                int len = r - l + 1;
                int k = (len + 1)/2;
                ret += sorted.get(k-1);
            }
        }
        return ret;
    }
}
