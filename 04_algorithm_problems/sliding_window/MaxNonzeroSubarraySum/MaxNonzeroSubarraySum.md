# 长度不超过 num 的非零连续子数组最大和

> 对应实现：MaxNonzeroSubarraySum.java（自测入口 MaxNonzeroSubarraySumMain.java，16/16 passed）

给定一个非负整数数组 locs 和一个正整数 num，locs 中可能包含 0。
请选出一个非空连续子数组，要求子数组中不包含 0，并且长度不超过 num，
返回所有符合条件的子数组中的最大元素和。

如果 locs 为空，或者数组中不存在非零元素，则返回 0。
元素和可能超过 int 的范围，因此返回 long。

## 接口说明

1. GetMaxNonZeroSubarraySum(locs, num)

   解法一：不创建分组，直接在原数组上维护滑动窗口，返回最大和。

2. GetMaxNonZeroSubarraySumByGroups(locs, num)

   解法二：先按 0 把数组拆成若干非零分组，再逐组求长度不超过 num 的最大和。
   对应 C++ 原文件里的 SolutionByGroups 类；因为 Java 一个类里不能有两个
   同名方法，解法二的方法名加了 ByGroups 后缀。

## 示例一

输入：

```
locs = {1, 2, 3, 4, 1, 0, 8, 2, 6, 4}，num = 4
```

输出：

```
20
```

解释：长度为 4 的非零连续子数组有 {1, 2, 3, 4}、{2, 3, 4, 1}、
     {8, 2, 6, 4}，其中最大的元素和为 8 + 2 + 6 + 4 = 20。

## 示例二

输入：

```
locs = {5, 0, 2, 3, 0, 4, 4, 4}，num = 2
```

输出：

```
8
```

解释：子数组不能跨过 0，并且长度最多为 2。
     选择任意两个连续的 4，元素和为 8，是所有合法子数组中的最大值。

来源：D:\Code\C++code\04_algorithms\sliding_window\max_nonzero_subarray_sum.cpp（C++ 原题，已忠实移植为 Java）
