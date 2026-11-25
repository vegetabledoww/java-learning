# 最高频元素的频数（LeetCode 1838）

> 对应实现：FrequencyOfMostFrequent.java（自测入口 FrequencyOfMostFrequentMain.java，3/3 passed）

元素的频数是该元素在数组中出现的次数。
给定一个整数数组 nums 和一个整数 k。一次操作可以选择 nums 中的一个元素，
并将该元素增加 1。最多执行 k 次操作，返回数组中最高频元素的最大可能频数。

## 接口说明

maxFrequency(nums, k)

返回最多执行 k 次加一操作后，数组中最高频元素的最大可能频数。
注意：与 C++ 原实现一致，本方法会对 nums 就地排序。

## 示例一

输入：

```
nums = {1, 2, 4}，k = 5
```

输出：

```
3
```

解释：把 1 增加 3 次，把 2 增加 2 次，数组变成 {4, 4, 4}。

## 示例二

输入：

```
nums = {1, 4, 8, 13}，k = 5
```

输出：

```
2
```

解释：可以把 1 增加 3 次，数组变成 {4, 4, 8, 13}。
无法在 5 次操作内让三个元素相同。

来源：D:\Code\C++code\04_algorithms\sliding_window\lc_1838_frequency_of_most_frequent_element.cpp（C++ 原题，已忠实移植为 Java）
