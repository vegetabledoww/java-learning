# Java 考试真题

项目位置：`D:\JavaLearning\05_exam`

存放考试真题与手敲解答。目录按考试日期分组：`<日期>/<题名>/`，每题文件夹内：

1. `<ClassName>.md` —— 题面（含示例、接口说明、来源）
2. `<ClassName>.java` —— 解法类（手敲，不带 main）
3. `<ClassName>Main.java` —— 自测入口，输出 `expected / actual / PASS`，最后一行 `x/y passed`

已加入 IDEA 工程 `D:\JavaLearning` 的源码目录。

## 题目清单

### 2026-11-25

| # | 题目 | 类 | 解法要点 | 测试 |
|---|---|---|---|---|
| 1 | 连续子序列中位数之和 | MedianSum | 枚举左端点，Collections.binarySearch 二分插入维护有序表，取下中位累加 | 1/1 |
| 2 | 版本号排序 | VersionOrder | HashSet 正式版本 + HashMap 补丁计数，双关键字排序（补丁数降序、大版本号升序） | 6/6 |
