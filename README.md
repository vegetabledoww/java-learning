# JavaLearning

Java 学习仓库。作者有 C++ 背景（见 [cpp-learning](https://github.com/vegetabledoww/cpp-learning)），本仓库记录从零开始的 Java 学习轨迹：语言基础 → 数据结构与算法 → 系统设计题。

## 目录结构

| 目录 | 内容 | 详情 |
|---|---|---|
| `HelloJava/` | 起步示例 | — |
| `01_basic_input/` | Java 语言基础（10 课） | 笔记在 `md/`，代码在 `src/` |
| `02_algorithm/` | 算法课程（13 课）+ LeetCode 实战练习 | [02_algorithm/README.md](02_algorithm/README.md) |
| `03_design_problems/` | 10 个 C++ 设计题的忠实 Java 移植 | [03_design_problems/README.md](03_design_problems/README.md) |
| `04_algorithm_problems/` | 27 个 C++ 算法题的忠实 Java 移植 + 4 个手敲练习 | [04_algorithm_problems/README.md](04_algorithm_problems/README.md) |
| `05_exam/` | 考试真题与手敲解答 | [05_exam/README.md](05_exam/README.md) |

## 环境

- JDK 21（Corretto 21），IntelliJ IDEA 统一工程（根目录 `JavaLearning.iml`，含全部源码目录）
- 所有类都在默认包；01~03 每个类自带 `main`，04 的解法类与自测入口 `<ClassName>Main` 分离，在 IDEA 里点绿色三角即可运行
- 终端运行注意编码：`javac -encoding UTF-8` 编译、`java -Dfile.encoding=UTF-8` 运行，否则中文输出乱码
- 代码风格：题面/解法用中文注释，正文尽量无注释；每题配 `expected / actual / PASS` 自测

## 学习进度

**01 语言基础（10 课）**：整数 → 数组 → 字符串 → 集合 → 类与对象 → 继承多态 → 异常 → 文件 IO → static/final/enum/重载 → 泛型与比较 ✅

**02 算法（13 课）**：

| # | 主题 | # | 主题 |
|---|---|---|---|
| 00 | 递归与复杂度 | 07 | 栈、队列与单调结构 |
| 01 | 数组与字符串算法 | 08 | 哈希与集合应用 |
| 02 | 双指针 | 09 | 堆与优先队列 |
| 03 | 滑动窗口 | 10 | 链表与哨兵节点 |
| 04 | 前缀和与差分 | 11 | LRU 缓存（综合设计） |
| 05 | 二分查找 | 12 | record 与 Iterator（语言特性补充） |
| 06 | 排序与比较 | | |

实战练习（每题从手写骨架到 N/N 全过）：LC 11 盛最多水的容器（对撞指针）、LC 438 找到所有字母异位词（固定窗口）、LC 560 和为 K 的子数组（前缀和 + 哈希）、LC 704 二分查找 + LC 35 搜索插入位置（见各课 `Do*.java`）✅

**03 设计题（10 题）**：应用使用统计、ARP 表、代码量统计、DHCP、日志管理、多窗口分发、资源分发、简易文件系统、周期定时器、视频频道 —— 225 个测试用例全部通过，难度排行 2~7 见模块 README ✅

**04 算法题（27 题 + 4 练习）**：动态规划 7、图搜索 5（BFS/DFS/回溯）、二分与贪心 3、滑动窗口 3、位运算 4、排序与字符串 5 —— 正式题自测全过（2026-11-25 全量编译验证），4 个 `Do*` 手敲练习待补齐 ✅

## 提交约定

与 cpp-learning 仓库一致：英文祈使句提交（`Add ...` / `Fix ...` / `Update ...`）。
