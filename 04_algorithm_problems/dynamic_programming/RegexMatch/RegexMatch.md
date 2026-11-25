# 正则表达式匹配（LeetCode 10）

> 对应实现：RegexMatch.java（自测入口 RegexMatchMain.java，2/2 passed）

给定字符串 s 和模式 p，实现支持 '.' 和 '*' 的完整字符串匹配：
'.' 可以匹配任意单个字符；'*' 可以让它前面的元素出现零次或多次。
必须匹配整个字符串，而不是其中一部分。

## 接口说明

isMatch(s, p)

返回 s 与 p 是否完整匹配。'.' 可以匹配任意单个字符；
'*' 可以让它前面的元素出现零次或多次。

## 示例一

输入：

```
s = "aa", p = "a"
```

输出：

```
false
```

解释：模式 "a" 只能匹配一个字符，无法覆盖整个字符串 "aa"。

## 示例二

输入：

```
s = "aab", p = "c*a*b"
```

输出：

```
true
```

解释：'*' 让 "c" 出现零次、"a" 出现两次，模式实际匹配 "aab"。

来源：D:\Code\C++code\04_algorithms\dynamic_programming\lc_010_regex_match.cpp（C++ 原题，已忠实移植为 Java）
