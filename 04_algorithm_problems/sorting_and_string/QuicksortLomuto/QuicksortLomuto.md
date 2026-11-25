# Lomuto 分区快速排序

> 对应实现：QuicksortLomuto.java（自测入口 QuicksortLomutoMain.java，4/4 passed）

给定一个整数数组，请使用 Lomuto 分区方案实现快速排序，将数组按升序排列。
分区时选择当前区间最右侧元素作为基准值。

## 接口说明

quickSort(arr)

对整个数组 arr 原地升序快速排序，无返回值。

quickSort(arr, low, high)

对区间 [low, high] 原地升序快速排序，无返回值；递归实现的主体。

## 示例一

输入：

```
[10,7,8,9,1,5,3,2,4,6]
```

输出：

```
[1,2,3,4,5,6,7,8,9,10]
```

解释：以最右侧元素 6 为首次基准做 Lomuto 分区，再递归排序基准两侧区间，最终得到升序结果。

## 示例二

输入：

```
[3,-1,3,0]
```

输出：

```
[-1,0,3,3]
```

解释：含负数和重复元素（两个 3）的数组同样按升序排列。

来源：D:\Code\C++code\04_algorithms\sorting\quicksort_lomuto.cpp（C++ 原题，已忠实移植为 Java）
