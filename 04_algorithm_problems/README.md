# Java 算法题项目

项目位置：`D:\JavaLearning\04_algorithm_problems`

来源：`D:\Code\C++code\04_algorithms` 的 31 个 C++ 源文件（27 个独立题目 + 4 个手敲练习），已忠实移植为 Java（逻辑与 C++ 完全一致）。已加入 IDEA 工程 `D:\JavaLearning` 的源码目录；C++ 侧原 11 个专题目录合并为 6 大类，每个题目一个解法类，main 自测入口单独一个类。

## 文件结构

按 6 大类分组，每个题目一个文件夹：`<大类>/<题名>/`。题目文件夹内：

1. `<ClassName>.md` —— 题面（Markdown 版，含示例、接口说明、来源）
2. `<ClassName>.java` —— 解法类：首行注释 `// 题面：见同目录 <ClassName>.md`，
   只含解法方法，方法名与 C++ 一致，不带 main
3. `<ClassName>Main.java` —— 自测入口：main 输出 `expected / actual / PASS`，
   最后一行 `x/y passed`

手敲练习（对应 C++ 的 do.cpp / *_practice.cpp）与正式题同文件夹，只有两个文件：
`Do<ClassName>.java`（TODO 空实现 + 解法提示，首行指向正式题的 md）和
`Do<ClassName>Main.java`（用例与正式题完全相同）。补齐后应显示 x/x passed。

## 题目清单

### dynamic_programming 动态规划（7 题）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | LC 322 零钱兑换 | CoinChange | 4/4 |
| 2 | LC 10 正则表达式匹配 | RegexMatch | 2/2 |
| 3 | LC 72 编辑距离 | EditDistance | 2/2 |
| 4 | LC 121 买卖股票的最佳时机 | StockProfit | 1/1 |
| 5 | LC 198 打家劫舍 | HouseRobber | 2/2 |
| 6 | LC 213 打家劫舍 II | HouseRobberII | 2/2 |
| 7 | LC 337 打家劫舍 III | HouseRobberIII | 2/2 |

### graph_search 图论搜索 BFS/DFS/回溯（5 题）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | 限时穿越辐射迷宫（华为） | RadiationMaze | 3/3 |
| 2 | LCP 09 最小跳跃次数 | MinJump | 2/2 |
| 3 | LC 200 岛屿数量 | NumberOfIslands | 3/3 |
| 4 | LC 695 岛屿的最大面积 | MaxAreaOfIsland | 5/5 |
| 5 | LC 37 解数独 | SudokuSolver | 2/2 |

### binary_search_greedy 二分与贪心（3 题 + 1 练习）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | 基础二分查找与重复元素边界 | BinarySearchDemo | 11/11 |
| 2 | LC 2560 打家劫舍 IV | HouseRobberIV | 4/4 |
| 3 | 社区配送任务分配 | CommunityDelivery | 3/3 |
| 练 | 社区配送（手敲练习） | DoCommunityDelivery | 0/3 待手敲 |

### sliding_window 滑动窗口（3 题 + 2 练习）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | LC 1838 最高频元素的频数 | FrequencyOfMostFrequent | 3/3 |
| 2 | 最长元音子串 | LongestVowelSubstring | 9/9 |
| 3 | 长度不超过 num 的非零连续子数组最大和 | MaxNonzeroSubarraySum | 16/16 |
| 练 | 最长元音子串（手敲练习） | DoLongestVowelSubstring | 0/9 待手敲 |
| 练 | 非零子数组最大和（手敲练习） | DoMaxNonzeroSubarraySum | 0/8 待手敲 |

### bit_manipulation 位运算（4 题 + 1 练习）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | 解析 IPv4 首部字段 | Ipv4HeaderParser | 4/4 |
| 2 | IPv4 路由最长前缀匹配 | Ipv4LongestPrefixMatch | 4/4 |
| 3 | IPv4 路由最长前缀匹配（优化版） | Ipv4LongestPrefixMatchOptimized | 4/4 |
| 4 | 十六进制分组异或校验和 | HexXorChecksum | 4/4 |
| 练 | 最长前缀匹配（手敲练习） | DoIpv4LongestPrefixMatch | 0/4 待手敲 |

### sorting_and_string 排序与字符串（5 题）

| # | 题目 | 类 | 测试 |
|---|---|---|---|
| 1 | Lomuto 分区快速排序 | QuicksortLomuto | 4/4 |
| 2 | 优化版三路快速排序 | QuicksortOptimized | 4/4 |
| 3 | 最小价格差的商品对数量 | MinimumPriceDifferenceCount | 4/4 |
| 4 | MAC 地址统计 | MacAddressCounter | 5/5 |
| 5 | 文本编辑器模拟 | TextEditor | 26/26 |

合计 27 个移植题目自测全部通过（2026-11-25 全量验证：62 个 java 一次性编译通过，31 个 Main 逐个运行）。

## 与 C++ 侧的目录合并

| Java 大类 | 合并自 C++ 的目录 |
|---|---|
| dynamic_programming | dynamic_programming（原样） |
| graph_search | graph_and_bfs + graph_and_dfs + backtracking |
| binary_search_greedy | binary_search + greedy_binary_search |
| sliding_window | sliding_window（原样） |
| bit_manipulation | bit_manipulation（原样） |
| sorting_and_string | sorting + string_parsing + simulation（text_editor） |

## 移植说明

- 方法名与 C++ 一致；C++ 全局变量/文件级静态成员转为类的 private static 字段（每次调用前重置，等价于 C++ 单次运行的语义）
- Java 无法 1:1 的写法做了等价展开：HouseRobberIV 的三目左值赋值改为 if/else；MaxNonzeroSubarraySum 的两个 C++ 类（Solution / SolutionByGroups）合并为一个类的两个方法（解法二加 ByGroups 后缀）
- HexXorChecksum：C++ main 实际输出小写且不补零，与其题面规则「固定 8 位大写、不足补 0」矛盾（疑似漏写 iomanip 操纵符）；Java 按题面规则输出，算法逻辑不变
- 手敲练习的 C++ 原文件里已有完成的手敲代码，Java 侧统一转为 TODO 空实现 + 解法提示，用例与正式题一致，留给学习者重新手敲
