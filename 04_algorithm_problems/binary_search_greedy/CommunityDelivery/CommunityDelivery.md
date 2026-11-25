# 社区配送任务分配

> 对应实现：CommunityDelivery.java（自测入口 CommunityDeliveryMain.java，3/3 passed）

某配送中心需要向一条线路上的若干个社区配送物资。
communities[i] 表示第 i 个社区需要配送的物资数量，社区的先后顺序不能改变。

现有 num 名配送员，需要将所有社区划分成若干个连续区间，
每名配送员负责其中一个区间。每名配送员的工作量等于其负责区间内
所有社区的物资数量之和。

请合理划分配送区间，使所有配送员中“最大工作量”尽可能小，
并返回这个最小的最大工作量。

如果配送员数量不少于社区数量，则每个社区都可以由一名配送员单独负责，
此时答案为 communities 中的最大值。

说明：communities 非空，其中的物资数量均为正整数，num 为正整数。

## 接口说明

Check(maxSum, num, communities)

判断在每名配送员的工作量不超过 maxSum 的情况下，num 名配送员是否够用；
返回 true 表示现有配送员可以完成所有社区的配送。

Deliver(num, communities)

将 communities 划分成 num 个下标连续的区间，使每个区间工作量之和的最大值最小，
返回这个最小的最大工作量；num 不少于社区数量时返回 communities 中的最大值。

## 示例一

输入：

```
num = 2, communities = {1, 1, 6, 2}
```

输出：

```
8
```

解释：可以划分为 {1, 1} 和 {6, 2}，两名配送员的工作量分别为 2 和 8，最大工作量为 8。不存在最大工作量小于 8 的划分方案。

来源：D:\Code\C++code\04_algorithms\greedy_binary_search\community_delivery.cpp（C++ 原题，已忠实移植为 Java）
