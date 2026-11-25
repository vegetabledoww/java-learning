# 最长元音子串

> 对应实现：LongestVowelSubstring.java（自测入口 LongestVowelSubstringMain.java，9/9 passed）

给定一个字符串 str 和一个非负整数 flaw。

如果一个子串的第一个字符和最后一个字符都是元音字母，
则称该子串为“元音子串”。元音字母包括：
A、E、I、O、U、a、e、i、o、u。

元音子串中非元音字母的数量称为该子串的“瑕疵度”。
请找出瑕疵度恰好等于 flaw 的最长元音子串，并返回它的长度；
如果不存在满足条件的子串，则返回 0。

## 接口说明

GetLongestFlawedVowelSubstrLen(flaw, str)

返回瑕疵度恰好等于 flaw 的最长元音子串的长度；不存在时返回 0。

## 示例

输入：

```
flaw = 0，str = "asdbuiodevauufgh"
```

输出：

```
3
```

解释："uio" 和 "auu" 的首尾都是元音，且都不含非元音字母，
     因此瑕疵度为 0，最长长度为 3。

来源：D:\Code\C++code\04_algorithms\sliding_window\longest_flawed_vowel_substring.cpp（C++ 原题，已忠实移植为 Java）
