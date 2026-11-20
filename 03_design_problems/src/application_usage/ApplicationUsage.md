# 应用使用统计

> 对应实现：ApplicationUsage.java（main 自带测试，10/10 passed）

## 问题描述

根据进程运行记录，统计指定用户下各应用的总CPU和内存使用量，
并按规则排序返回Top3应用名。

## 输入

- processes：进程信息 [appName, userName, cpuUsed, memUsed]
- sortRules：排序规则，如 ["cpuUsed"] 或 ["memUsed"]
- selectedUsers：指定用户名列表

## 输出

按排序规则降序排列的应用名数组（最多3个）

## 示例1：单用户，按CPU排序

输入：

```
processes = [("微信", "张三", 30, 20), ("QQ", "张三", 20, 10), ("微信", "张三", 10, 30)]
sortRules = ["cpuUsed"]
selectedUsers = ["张三"]
```

处理：

1. 按用户筛选 → 张三的进程
2. 按应用合并 → 微信(40CPU, 50Mem), QQ(20CPU, 10Mem)
3. 按CPU降序 → 微信, QQ

输出：

```
["微信", "QQ"]
```

## 示例2：单用户，按内存排序

输入：

```
processes = [("IDE", "小王", 80, 100), ("浏览器", "小王", 20, 400),
             ("IDE", "小王", 10, 150), ("音乐", "小王", 30, 300)]
sortRules = ["memUsed"]
selectedUsers = ["小王"]
```

处理：

1. 按应用合并 → IDE(90CPU, 250Mem), 浏览器(20CPU, 400Mem), 音乐(30CPU, 300Mem)
2. 按内存降序 → 浏览器, 音乐, IDE

输出：

```
["浏览器", "音乐", "IDE"]
```

## 示例3：多用户，按CPU排序，CPU相同时再按内存排序

输入：

```
processes = [("浏览器", "张三", 20, 60), ("浏览器", "李四", 30, 20),
             ("编译器", "张三", 50, 40), ("终端", "李四", 40, 30),
             ("音乐", "王五", 100, 100)]
sortRules = ["cpuUsed", "memUsed"]
selectedUsers = ["张三", "李四"]
```

处理：

1. 筛选张三和李四，排除王五的音乐进程
2. 按应用合并 → 浏览器(50CPU, 80Mem), 编译器(50CPU, 40Mem), 终端(40CPU, 30Mem)
3. 浏览器和编译器的CPU相同，再比较内存 → 浏览器, 编译器, 终端

输出：

```
["浏览器", "编译器", "终端"]
```

## 核心算法

1. 用 unordered_set 快速筛选用户
2. 用 map 按应用名聚合（同用户同应用累加CPU/内存）
3. 用 sort + Lambda 按规则降序排序
4. 取前3个应用名

来源：D:\Code\C++code\05_design_problems\application_usage（C++ 原题，已忠实移植为 Java）
