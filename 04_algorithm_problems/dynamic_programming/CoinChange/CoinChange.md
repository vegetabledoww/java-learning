# 零钱兑换（LeetCode 322）

> 对应实现：CoinChange.java（自测入口 CoinChangeMain.java，4/4 passed）

给定不同面额的硬币数组 coins 和总金额 amount，每种硬币可以使用任意次。
返回凑成总金额所需的最少硬币数量；如果无法凑成，则返回 -1。

## 接口说明

coinChange(coins, amount)

返回凑成总金额 amount 所需的最少硬币数量；无法凑成时返回 -1。
每种硬币可以使用任意次。

## 示例一

输入：

```
coins = {1, 2, 5}, amount = 11
```

输出：

```
3
```

解释：11 = 5 + 5 + 1，最少需要 3 枚硬币。

## 示例二

输入：

```
coins = {2}, amount = 3
```

输出：

```
-1
```

解释：只有面额 2 的硬币，凑不出奇数金额 3。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_322_coin_change.cpp（C++ 原题，已忠实移植为 Java）
