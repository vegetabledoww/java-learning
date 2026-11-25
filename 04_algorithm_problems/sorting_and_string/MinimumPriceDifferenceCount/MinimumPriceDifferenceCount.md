# 最小价格差的商品对数量

> 对应实现：MinimumPriceDifferenceCount.java（自测入口 MinimumPriceDifferenceCountMain.java，4/4 passed）

给定一个整数数组 prices，prices[i] 表示第 i 件商品的价格。
任取两件不同的商品 i 和 j（i < j），它们的价格差定义为：

    abs(prices[i] - prices[j])

请找出所有商品对中的最小价格差，并返回达到该最小价格差的商品对数量。
不同下标视为不同商品，即使它们的价格相同，也需要分别统计。

如果商品数量少于 2，返回 0。

数据范围：
- 0 <= prices.size() <= 2000
- 0 <= prices[i] <= 1000000000

## 接口说明

GetMinPriceDiff(prices)

返回所有商品对中的最小价格差对应的商品对数量。
不同下标视为不同商品，价格相同的商品对（价格差为 0）也分别统计；商品数量少于 2 时返回 0。

## 示例一

输入：

```
prices = {1, 3, 8, 10, 15}
```

输出：

```
2
```

解释：最小价格差是 2，对应商品对 (1, 3) 和 (8, 10)。

## 示例二

输入：

```
prices = {8, 8, 8, 12}
```

输出：

```
3
```

解释：最小价格差是 0，三个价格为 8 的商品可以组成 3 个不同的商品对。

来源：D:\Code\C++code\04_algorithms\sorting\minimum_price_difference_count.cpp（C++ 原题，已忠实移植为 Java）
