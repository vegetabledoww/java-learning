# 打家劫舍 II（LeetCode 213）

> 对应实现：HouseRobberII.java（自测入口 HouseRobberIIMain.java，2/2 passed）

给定数组 nums，房屋围成一圈，所以第一间和最后一间也相邻。不能偷任何
两间相邻房屋，返回一晚能够偷到的最大金额。

## 接口说明

rob2(nums)

房屋围成一圈（第一间和最后一间相邻），返回不能偷任何两间相邻房屋时，
一晚能够偷到的最大金额；nums[i] 为第 i 间房屋的现金。

## 示例一

输入：

```
nums = {2, 3, 2}
```

输出：

```
3
```

解释：第一间和最后一间相邻，不能同时偷；只能偷第 1 间，金额为 3。

## 示例二

输入：

```
nums = {1, 2, 3, 1}
```

输出：

```
4
```

解释：偷第 0 间和第 2 间房屋（1 + 3 = 4），第一间与最后一间不同时偷。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_213_house_robber_ii.cpp（C++ 原题，已忠实移植为 Java）
