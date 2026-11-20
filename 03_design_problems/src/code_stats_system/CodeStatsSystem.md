# 代码量统计系统（根据用户代码整理的学习题）

> 对应实现：CodeStatsSystem.java（main 自带测试，33/33 passed）

未提供原题来源和完整约束，以下为本练习的明确约定，不代表原题原文。

一个产品包含若干代码仓，每个仓库可以使用多种语言。实现三个接口：

1. `CodeStatsSystem(products)`：初始化系统，清空旧数据，所有代码量从 0 开始。
   products 的每项为 {产品编号, 仓库编号列表}。
2. `ChangeCodelines(repoId, languageId, codeline)`：将指定仓库、指定语言的
   代码量加上 codeline，返回修改后的代码量。codeline 可以为正、负或 0。
3. `StatLanguage(productId)`：汇总该产品所有仓库中各语言的代码量，
   只返回总量大于 0 的语言编号，按总量降序、总量相同时按语言编号升序排列。
   productId=0 表示统计全部产品的全部仓库。

## 本练习约束

- 产品编号为正且不重复，0 保留给全局查询；仓库编号为正且全局不重复，
  一个仓库只属于一个产品。允许产品列表为空，也允许产品没有仓库。
- 语言编号为 1～6；更新只针对初始化时登记的仓库。
- 每次更新后，该仓库该语言的代码量在 [0, INT_MAX] 内，不需要处理非法更新。
- 跨仓库总量可能超过 int，汇总使用 long long，并约定总量在其范围内。
- 不存在的产品查询返回空数组；本例采用用户原来的单系统、普通函数接口。

## 示例一

```
CodeStatsSystem({{10,{102,101}}})
StatLanguage(0)                 -> {}
ChangeCodelines(102,2,100)       -> 100
StatLanguage(0)                 -> {2}
ChangeCodelines(102,2,-100)      -> 0
StatLanguage(0)                 -> {}
```

解释：增加代码后语言 2 出现，减少到 0 后不再出现在统计结果中。

## 示例二

```
CodeStatsSystem({{10,{101,102}},{20,{201}}})
ChangeCodelines(101,2,100)       -> 100
ChangeCodelines(102,2,50)        -> 50
ChangeCodelines(101,1,150)       -> 150
ChangeCodelines(201,3,200)       -> 200
StatLanguage(10)                -> {1,2}
StatLanguage(20)                -> {3}
StatLanguage(0)                 -> {3,1,2}
```

解释：全局语言 3 为 200 行，语言 1 和 2 都为 150 行，同量时编号 1 排在 2 前。

来源：D:\Code\C++code\05_design_problems\code_stats_system（C++ 原题，已忠实移植为 Java）
