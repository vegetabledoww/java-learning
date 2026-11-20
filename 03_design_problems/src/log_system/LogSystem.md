# 日志管理系统

> 对应实现：LogSystem.java（main 自带测试，9/9 passed）

实现一个日志管理系统。每个模块只向自己的“当前日志文件”写入日志，系统同时受到
单个文件最大长度和全部日志最大总长度的限制。

需要实现以下接口：

1. `LogSystem(maxFileLength, maxTotalLength)`
   初始化系统。maxFileLength 表示单个日志文件允许的最大长度，maxTotalLength
   表示系统内所有日志允许的最大总长度。

2. `WriteLog(moduleId, length)`
   为 moduleId 模块写入一条长度为 length 的日志，并返回写入完成、淘汰旧日志后，
   本次写入所在文件的当前长度。写入规则如下：
   - 每个文件内的日志索引 index 从 1 开始，后续写入依次递增；
   - 如果写入后会超过单个文件最大长度，则为该模块新建文件，index 重新从 1 开始；
   - 先完成本次写入，再检查总长度；
   - 如果总长度超过限制，则按照全局写入顺序逐条删除最早的日志，直到总长度合法；
   - 删除日志后，要同时扣减系统总长度和该日志所属文件的长度；
   - 被保留下来的日志索引不重新编号；文件变空后删除，下次写入会创建新文件。

3. `Query()`
   按照全局写入顺序返回当前仍保留的日志。每一项为
   {moduleId, index, fileLength}：
   - moduleId：模块编号；
   - index：该日志在所属文件中的索引；
   - fileLength：在当前仍保留的日志中，该文件累计到本条日志时的长度。

## 题目保证

- 0 < maxFileLength <= maxTotalLength；
- 0 < length <= maxFileLength。

## 示例一

输入：

```
LogSystem logs(10, 100);
logs.WriteLog(101, 2);
logs.WriteLog(102, 5);
logs.WriteLog(101, 5);
logs.WriteLog(101, 5);
logs.WriteLog(103, 5);
logs.Query();
```

输出：

```
WriteLog 依次返回 2、5、7、5、5
Query 返回 {{101, 1, 2}, {102, 1, 5}, {101, 2, 7},
            {101, 1, 5}, {103, 1, 5}}
```

解释：101 模块的前两条日志位于同一文件，文件长度由 2 增加到 7。
第三次向 101 模块写入长度 5 时，7 + 5 > 10，因此新建文件，index 从 1 开始。

## 示例二

输入：

```
LogSystem logs(10, 12);
logs.WriteLog(1, 4);
logs.WriteLog(2, 5);
logs.WriteLog(1, 3);
logs.WriteLog(2, 4);
logs.Query();
```

输出：

```
WriteLog 依次返回 4、5、7、9
Query 返回 {{2, 1, 5}, {1, 2, 3}, {2, 2, 9}}
```

解释：最后一次写入后总长度为 16，超过 12，因此删除全局最早写入的
{模块 1, index 1, 长度 4}。模块 1 的 index 2 不重新编号，其文件当前只剩
长度为 3 的一条日志。

来源：D:\Code\C++code\05_design_problems\log_system（C++ 原题，已忠实移植为 Java）
