# IPv4 路由最长前缀匹配

> 对应实现：Ipv4LongestPrefixMatchOptimized.java（自测入口 Ipv4LongestPrefixMatchOptimizedMain.java，4/4 passed）
> 本题与 Ipv4LongestPrefixMatch 同一题面，此处为一次遍历的优化实现。

给定一个目标 IPv4 地址 dstIp 和一张路由表 ipTable。
路由表中的每个元素格式为 "a.b.c.d/m"，其中 m 表示网络前缀长度。

如果目标 IP 和某条路由的前 m 个二进制位相同，则称该路由匹配目标 IP。
请返回所有匹配路由中前缀长度最大的那一条。

如果有多条相同长度的路由同时匹配，返回它们在 ipTable 中最先出现的一条；
如果没有任何路由匹配，返回字符串 "empty"。前缀长度为 0 的路由可以匹配任意 IP。

题目保证：
1. dstIp 和路由中的 IP 都是合法的 IPv4 地址；
2. 每条路由都包含合法的前缀长度，范围为 [0, 32]。

## 接口说明

string2ip(ip)

参数 ip 为点分十进制 IPv4 地址字符串；
返回转换后的 32 位无符号整数（Java 中以 int 承载，位级一致）。

RouterSearch(dstIp, ipTable)

参数 dstIp 为目标 IPv4 地址，ipTable 为路由表，每个元素格式为 "a.b.c.d/m"；
返回所有匹配路由中前缀长度最大的一条，多条相同长度的路由同时匹配时返回最先出现的一条，
没有任何路由匹配时返回 "empty"。

## 示例一

输入：

```
dstIp = "192.168.0.3"
ipTable = {"10.166.50.0/23", "192.0.0.0/8", "10.255.255.255/32",
           "192.168.0.1/24", "127.0.0.0/8", "192.168.0.0/24"}
```

输出：

```
"192.168.0.1/24"
```

解释：两条 /24 路由都能匹配，返回路由表中先出现的 "192.168.0.1/24"。

## 示例二

输入：

```
dstIp = "8.8.8.8"
ipTable = {"10.0.0.0/8", "172.16.0.0/12", "0.0.0.0/0"}
```

输出：

```
"0.0.0.0/0"
```

解释：前两条路由都不匹配，因此返回能够匹配任意 IP 的默认路由。

来源：D:\Code\C++code\04_algorithms\bit_manipulation\ipv4_longest_prefix_match_optimized.cpp（C++ 原题，已忠实移植为 Java）
