# 股票的最佳买卖时机(1,2,3,4)系列题目（多维动态规划，LeetCode 121/122/123/188）

> 对应实现：StockProfit.java（自测入口 StockProfitMain.java，1/1 passed）

股票的最佳买卖时机(1,2,3,4)系列题目（多维动态规划）。给定每日价格数组 prices，
maxProfit1/maxProfit2/maxProfit3/maxProfit4 分别求只买卖一次、可多次买卖、
最多两笔交易、最多 k 笔交易时的最大利润。

## 接口说明

maxProfit1(prices)

只允许一笔买卖（LeetCode 121），返回能获得的最大利润；prices 为每日价格。

maxProfit2(prices)

允许多次买卖（LeetCode 122），但再次买入前必须先卖出，返回最大利润。

maxProfit3(prices)

最多完成两笔交易（LeetCode 123），返回最大利润。

maxProfit4(k, prices)

最多完成 k 笔交易（LeetCode 188），返回最大利润。

## 示例一

输入：

```
prices = {3, 3, 5, 0, 0, 3, 1, 4}，调用 maxProfit3（最多两笔交易）
```

输出：

```
6
```

解释：在第 3 天（价格 0）买入、第 5 天（价格 3）卖出，获利 3；
再在第 6 天（价格 1）买入、第 7 天（价格 4）卖出，获利 3，共获利 6。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_121_stock_profit.cpp（C++ 原题，已忠实移植为 Java）
