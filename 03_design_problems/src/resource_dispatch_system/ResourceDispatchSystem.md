# 资源请求分发系统（根据现有代码整理）

> 对应实现：ResourceDispatchSystem.java（main 自带测试，6/6 passed）

系统中有若干台机器，capacities[i] 表示下标为 i 的机器初始可用容量。
requests 中的请求按顺序到达。对每个请求 request，需要按照下面的规则分配：

1. 只能选择剩余容量大于或等于 request 的机器；
2. 在所有可选机器中，优先选择剩余容量最小的机器；
3. 如果多台机器的剩余容量相同，选择下标最小的机器；
4. 分配成功后，该机器的剩余容量减去 request，并记录机器下标；
5. 如果没有机器能够满足请求，记录 -1，机器状态保持不变。

请实现 DispatchRequests，返回每个请求对应的机器下标。

## 输入约定

- capacities 中的容量是非负 int；
- requests 中的请求量是正 int；
- 机器数量不超过 INT_MAX；
- 容量和请求不要求是 32 的倍数。

## 示例一

```
capacities = {32, 256, 192, 64}
requests   = {128, 64, 64, 512}
输出       = {2, 2, 3, -1}
```

解释：128 分给机器 2 后，它和机器 3 都剩余 64；下一个请求按照
下标规则继续选择机器 2。第三个请求选择机器 3，最后的 512 分配失败。

## 示例二

```
capacities = {100, 100, 150}
requests   = {60, 30, 80}
输出       = {0, 0, 1}
```

解释：第一次在相同容量中选择下标 0；它剩余 40，仍是满足 30 的
最小容量；最后 80 分给机器 1。

## 示例三

```
capacities = {50, 80}
requests   = {100, 50, 30}
输出       = {-1, 0, 1}
```

解释：100 分配失败且不改变状态；随后两个请求仍可正常分配。

（Java 移植注：C++ 的 set<pair<int,int>> + lower_bound 在 Java 中用
 TreeSet + 自定义比较器 + ceiling() 等价实现，ceiling 的语义正好是 lower_bound。）

来源：D:\Code\C++code\05_design_problems\resource_dispatch_system（C++ 原题，已忠实移植为 Java）
