# 基础二分查找与重复元素边界

> 对应实现：BinarySearchDemo.java（自测入口 BinarySearchDemoMain.java，11/11 passed）

给定一个按非递减顺序排列的整数数组 nums 和一个目标值 target，请完成：
1. 使用迭代二分查找 target；找到时返回它的下标，否则返回 -1。
2. 使用递归二分查找完成相同功能。
3. 当 target 重复出现时，返回它第一次出现的下标。
4. 当 target 重复出现时，返回它最后一次出现的下标。

普通二分查找只要求返回任意一个等于 target 的位置。
查找第一次和最后一次出现位置时，必须继续收缩搜索区间。

要求：
- 输入数组已经按非递减顺序排列；
- 数组可以为空；
- 所有查找函数的时间复杂度应为 O(log n)。

## 接口说明

binarySearch(nums, target)

迭代二分查找 target，找到时返回它的下标，否则返回 -1。
闭区间 [left, right] 写法，循环条件为 left <= right。

binarySearchRecursive(nums, target, left, right)

递归二分查找完成相同功能；初始调用时 left = 0、right = nums.length - 1，
找到时返回下标，区间为空（left > right）时返回 -1。

findFirst(nums, target)

返回 target 第一次出现的下标，不存在时返回 -1。
找到 target 后记录答案并继续向左半部分收缩搜索区间。

findLast(nums, target)

返回 target 最后一次出现的下标，不存在时返回 -1。
找到 target 后记录答案并继续向右半部分收缩搜索区间。

## 示例一

输入：

```
nums = {1, 3, 5, 7, 9}, target = 7
```

输出：

```
普通二分下标 = 3，第一次出现下标 = 3，最后一次出现下标 = 3
```

解释：数组下标从 0 开始，7 位于下标 3，并且只出现一次。

## 示例二

输入：

```
nums = {1, 2, 2, 2, 3}, target = 2
```

输出：

```
第一次出现下标 = 1，最后一次出现下标 = 3
```

解释：普通二分可以返回下标 1、2、3 中的任意一个；边界查找必须返回 1 和 3。

来源：D:\Code\C++code\04_algorithms\binary_search\binary_search_demo.cpp（C++ 原题，已忠实移植为 Java）
