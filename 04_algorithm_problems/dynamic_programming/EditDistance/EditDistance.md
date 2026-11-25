# 编辑距离（LeetCode 72）

> 对应实现：EditDistance.java（自测入口 EditDistanceMain.java，2/2 passed）

给定两个字符串 word1 和 word2，每次可以插入、删除或替换一个字符。
返回将 word1 转换成 word2 所需的最少操作次数。

## 接口说明

minDistance(s, t)

返回将字符串 s 转换成字符串 t 所需的最少操作次数；
每次操作可以插入、删除或替换一个字符。

## 示例一

输入：

```
word1 = "horse", word2 = "ros"
```

输出：

```
3
```

解释：horse → rorse（把 'h' 替换为 'r'）→ rose（删除 'r'）→ ros（删除 'e'），共 3 步。

## 示例二

输入：

```
word1 = "intention", word2 = "execution"
```

输出：

```
5
```

解释：intention → inention（删除 't'）→ enention（'i' 替换为 'e'）→ exention（'n' 替换为 'x'）→ exection（'n' 替换为 'c'）→ execution（插入 'u'），共 5 步。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_072_edit_distance.cpp（C++ 原题，已忠实移植为 Java）
