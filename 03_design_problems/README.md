# Java 设计题项目

项目位置：`D:\JavaLearning\03_design_problems`

来源：`D:\Code\C++code\05_design_problems` 的 10 个 C++ 设计题，已忠实移植为 Java（逻辑与 C++ 完全一致）。已加入 IDEA 工程 `D:\JavaLearning` 的源码目录，每个题目一个独立包目录、一个类。

## 文件结构

每个题目目录包含两个文件：

1. `<ClassName>.md` —— 题面（从 Java 头部注释提取的 Markdown 版，含示例、接口说明、来源）
2. `<ClassName>.java` —— 从上到下：
   - 首行注释 `// 题面：见同目录 <ClassName>.md`（题面正文只保留在 md 中，不重复）
   - 类定义 —— 系统类为实例类 + 构造器，算法类为 static 方法；方法名与 C++ 一致
   - `main()` —— 自带测试，输出 `expected / actual / PASS`，最后一行 `x/y passed`
   - `/* 收获点 */` 块注释（如有）—— C++ 专属表述已改为 Java 表述

## 题目清单

| # | 题目 | 类 | 核心数据结构 | 测试 |
|---|---|---|---|---|
| 1 | 应用使用统计 | `ApplicationUsage` | HashSet 筛选用户 + 聚合 + 多规则排序 | 10/10 |
| 2 | ARP 表与报文缓存系统 | `ArpSystem` | TreeMap（对应 std::map）+ 报文缓存 + 容量淘汰 | 27/27 |
| 3 | 代码量统计系统 | `CodeStatsSystem` | 仓库映射 + 语言代码量统计与排序 | 33/33 |
| 4 | DHCP 地址分配系统 | `DhcpServer` | 地址池分配 / 释放复用（HashMap） | 32/32 |
| 5 | 日志管理系统 | `LogSystem` | 单文件与总量双上限的滚动删除 | 9/9 |
| 6 | 多窗口事件分发系统 | `MultiWindowSystem` | 窗口表 + 层级与区域点击命中 | 74/74 |
| 7 | 资源请求分发系统 | `ResourceDispatchSystem` | TreeSet(容量, 下标) + ceiling（对应 lower_bound） | 6/6 |
| 8 | 简易文件系统 | `SimpleFileSystem` | 目录树 + 路径拼接与递归删除 | 16/16 |
| 9 | 周期定时器系统 | `TimerSystem` | nextTimeout 数组推进 + 事件排序 | 8/8 |
| 10 | 视频频道资源管理系统 | `VideoService` | 频道/用户双表 + 计费 | 10/10 |
| 11 | 简易文件系统（当前目录版） | `MiniFileSystem` | 树节点 + 统一命名空间查重 + 先探后提交的状态切换 + 摘链即递归删 | 78/78 |
| 12 | 简易消息队列 | `MessageQueue` | 订阅表 + 三道关卡发布 + 双关键字选优消费 + 计数排序统计 | 54/54 |

合计 225 + 132 = 357 个测试用例，全部通过。（11、12 为自拟补充题，采用 04 式"题面 / 解法类 / Main 分离"三文件风格，另配 Do 手敲骨架；前 10 题为 C++ 忠实移植、main 自带。）

## 难度排行（2~7）

按难度从低到高排序，建议按此顺序闯关：

| 难度 | 题目 | 难在哪 |
|---|---|---|
| 2 | 周期定时器系统 | 状态最少：nextTimeout 数组推进 + 事件排序，一个 while 循环 |
| 3 | 资源请求分发系统 | TreeSet(容量, 下标) + ceiling 的单一套路，细节在同容量取小下标、删旧再插回 |
| 3 | 应用使用统计 | 筛选 → 聚合 → 多规则排序 → top3 的流水线组合，无状态无淘汰，每步都基础 |
| 4 | DHCP 地址分配系统 | Request 的五级优先级链（在用 → 取回回收 → 最小未用 → 复用回收 → 失败），占用表与回收表互动易错 |
| 4 | 代码量统计系统 | 产品 → 仓库 → 语言两级聚合，负更新、long long 汇总、降序且同量按编号升序 |
| 4 | 日志管理系统 | 单文件/总量双上限，按全局写入顺序逐条淘汰，文件长度联动扣减、索引不重编号，不变量最多 |
| 5 | 视频频道资源管理系统 | 类型回退分配（满则向更高类型找）+ 释放后的链式迁移（递归处理），计费按"请求类型"是经典陷阱 |
| 5 | 简易文件系统 | 目录树操作：路径继承与独立分支并存、递归删除整棵子树、当前目录回退规则 |
| 6 | 多窗口事件分发系统 | z-order 置顶语义（点中后要压过所有窗口）+ 覆盖命中判定 + long long 防溢出，74 个测试用例为十题之最 |
| 7 | ARP 表与报文缓存系统 | 三套逻辑联动：ARP 表 LRU 淘汰（"命中"含查询/添加/覆盖）+ 缓存双容量限制（总容量 + 单 IP）+ update 后按 pktId 升序补发 |

难度参考系：2 = 状态单一、一个循环写完；4 = 多表状态 + 优先级规则；5 = 树/链式联动 + 策略性选择；6~7 = 多子系统交互、边界密集。

## 运行方式

在 IDEA 中打开工程 `D:\JavaLearning`，打开任一题的 Java 文件，点击 `main` 左侧绿色三角（IDEA 自动带 UTF-8 参数）。

若在终端手动运行，需加编码参数：

```powershell
javac -encoding UTF-8 -d <输出目录> <文件>
java -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -cp <输出目录> <类名>
```

## 备注

- C++ 侧的 `do.cpp`（手敲练习骨架，带 TODO）未迁移；如需练习版可按 `02_algorithm` 的 Do 文件模式补齐。
- C++ 的 tuple/pair 均映射为 JDK 21 record；`std::map` → `TreeMap`、`unordered_map` → `HashMap`、`set<pair>` + `lower_bound` → `TreeSet` + `ceiling`。
- 个别与 C++ 的细节偏差已在对应 Java 文件的题面指针注释下方注明（如 ArpSystem 方法名大小写、VideoService 的注释笔误保留）。
