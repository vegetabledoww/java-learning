# 打家劫舍（LeetCode 198）

> 对应实现：HouseRobber.java（自测入口 HouseRobberMain.java，2/2 passed）

给定数组 nums，nums[i] 表示第 i 间房屋的现金。相邻房屋装有相连的报警器，
因此不能偷相邻的两间房屋。返回一晚能够偷到的最大金额。

## 接口说明

rob(nums)

返回不能偷相邻两间房屋时，一晚能够偷到的最大金额；nums[i] 为第 i 间房屋的现金。

## 示例一

输入：

```
nums = {1, 2, 3, 1}
```

输出：

```
4
```

解释：偷第 0 间和第 2 间房屋（1 + 3 = 4），可以获得最大金额。

## 示例二

输入：

```
nums = {2, 7, 9, 3, 1}
```

输出：

```
12
```

解释：偷第 0 间、第 2 间和第 4 间房屋（2 + 9 + 1 = 12），可以获得最大金额。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_198_house_robber.cpp（C++ 原题，已忠实移植为 Java）
