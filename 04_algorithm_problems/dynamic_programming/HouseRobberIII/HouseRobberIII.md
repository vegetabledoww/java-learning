# 打家劫舍 III（LeetCode 337）

> 对应实现：HouseRobberIII.java（自测入口 HouseRobberIIIMain.java，2/2 passed）

房屋组成一棵二叉树。直接相连的父子节点不能在同一晚被偷，返回能够偷到的
最大金额。

## 接口说明

rob3(root)

root 为二叉树根节点（解法类内嵌套 TreeNode），返回在父子节点不能同晚
被偷的前提下能够偷到的最大金额。

## 示例一

输入：

```
root = {3, 2, 3, null, 3, null, 1}
```

输出：

```
7
```

解释：偷根节点 3、值为 3 的节点（根左孩子的右孩子）和值为 1 的节点（根右孩子的右孩子），3 + 3 + 1 = 7。

## 示例二

输入：

```
root = {3, 4, 5, 1, 3, null, 1}
```

输出：

```
9
```

解释：不偷根节点，偷值为 4 和 5 的两个孩子节点，4 + 5 = 9。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_337_house_robber_iii.cpp（C++ 原题，已忠实移植为 Java）
