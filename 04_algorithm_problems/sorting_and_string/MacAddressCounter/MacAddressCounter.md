# MAC 地址统计

> 对应实现：MacAddressCounter.java（自测入口 MacAddressCounterMain.java，5/5 passed）

给定一个字符串 s，统计其中出现的不同 MAC 地址的数量。
MAC 地址由 6 组字节组成，每组用 2 位十六进制数表示，组与组之间以 '-' 或 ':' 分隔，
形如 XX-XX-XX-XX-XX-XX 或 XX:XX:XX:XX:XX:XX。
其中字母大小写不敏感；分隔符不同的等价 MAC 视为同一个地址
（解析时统一转为大写并以 '-' 连接后去重）。

实现思路：
在原串上以长度 17 为窗口枚举起点，分别尝试用 '-' 与 ':' 作为分隔符解析；
逐字节校验两位十六进制字符，合法则拼成规范形式插入 unordered_set 去重，
最后返回集合大小即为不同 MAC 的数量。

## 接口说明

ParseMacNum(s)

统计字符串 s 中出现的不同 MAC 地址的数量并返回。
仅大小写或分隔符不同的等价 MAC，规范化后只计一次。

## 示例一

输入：

```
s = "AA-BB-CC-DD-EE-FF"
```

输出：

```
1
```

解释：字符串中包含一个使用 '-' 分隔的合法 MAC 地址。

## 示例二

输入：

```
s = "AA:BB:CC:DD:EE:FF aa-bb-cc-dd-ee-ff 01-23-45-67-89-AB"
```

输出：

```
2
```

解释：前两个 MAC 只在大小写和分隔符上不同，规范化后都是
"AA-BB-CC-DD-EE-FF"，因此只计算一次；第三个 MAC 与它不同。

## 示例三

输入：

```
s = "01-23-45-67-89-AA 01:23:45:67:89:AA invalid-MAC"
```

输出：

```
1
```

解释：前两个 MAC 规范化后相同，只计一次；"invalid-MAC" 不是合法 MAC，不计入。

来源：D:\Code\C++code\04_algorithms\string_parsing\mac_address_counter.cpp（C++ 原题，已忠实移植为 Java）
