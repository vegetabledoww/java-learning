# 十六进制分组异或校验和

> 对应实现：HexXorChecksum.java（自测入口 HexXorChecksumMain.java，4/4 passed）

给定一个只包含十六进制字符的字符串 inputStr，请按照以下规则计算校验和：

1. 如果字符串长度不是 8 的倍数，则在字符串末尾补字符 'F'，
   直到字符串长度成为 8 的倍数；如果已经是 8 的倍数，则不补字符。
2. 字符串中的小写字母 a~f 按照对应的大写字母 A~F 处理。
3. 从左到右每 8 个字符分为一组，将每组看作一个 32 位十六进制无符号整数。
4. 将所有分组进行按位异或，得到最终校验和。
5. 返回一个长度固定为 8 的大写十六进制字符串，不足 8 位时在前面补 '0'。

题目保证 inputStr 只包含字符 0~9、a~f 和 A~F。

## 接口说明

SimpleCheckSum(inputStr)

参数 inputStr 为只包含十六进制字符 0~9、a~f、A~F 的字符串；
返回长度固定为 8 的大写十六进制校验和字符串，不足 8 位时在前面补 '0'。

## 示例一

输入：

```
inputStr = "687561776569"
```

输出：

```
"0D1C9E88"
```

解释：长度 12 不是 8 的倍数，补 4 个 'F' 得 "687561776569FFFF"；
分组为 "68756177"、"6569FFFF"，0x68756177 XOR 0x6569FFFF = 0x0D1C9E88。

## 示例二

输入：

```
inputStr = "ABCDEF01abcdef01"
```

输出：

```
"00000000"
```

解释：统一大写后分组为 "ABCDEF01"、"ABCDEF01"，
0xABCDEF01 XOR 0xABCDEF01 = 0x00000000。

来源：D:\Code\C++code\04_algorithms\bit_manipulation\hex_xor_checksum\solution.cpp（C++ 原题，已忠实移植为 Java）
