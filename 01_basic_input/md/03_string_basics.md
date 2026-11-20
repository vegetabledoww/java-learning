# 第三课：字符串、字符统计与回文判断

## 1. 题目和输入规则

继续使用项目 D:\JavaLearning\01_basic_input，代码是 src/03_string_basics/03_StringBasics.java。前两课代码不变。

读取一行字符串，再读取一个目标字符，输出字符串长度、目标字符出现次数、是否为回文，以及逆序后的字符串。

**这一课不需要先输入长度！** 字符串通过 nextLine() 读取一整行，与第二课的数组输入规则不同。

- 第一行：待处理字符串，可以为空，也可以包含空格。
- 第二行：恰好一个字符；如果统计空格，就输入一个空格后按回车，不能直接输入空行。
- 本课输入限制为可打印 ASCII 字符，例如英文字母、数字、空格和标点，暂不处理 emoji 等复杂 Unicode 情况。
- 大小写、空格、标点都参与比较，a 与 A 不同。
- 回文：从左往右读与从右往左读完全相同，例如 abba、level。
- 本课把空字符串和单字符字符串也视为回文。
- 输入约定合法；第二行为空会导致 charAt(0) 越界，本课暂不添加输入校验。

## 2. 在 IDEA 中运行和输入

1. 打开 src/03_string_basics/03_StringBasics.java，点击它的 main 左侧绿色三角运行；也可在顶部选择 StringBasics_03。
2. 在下方“运行 / Run”窗口看到 Enter text (one line): 后，点击控制台，输入 abba 并回车。
3. 看到 Enter one target character: 后，输入 a 并回车。

这两个英文提示就是在提醒你输入什么。不要输入第二课的数组长度，也不要把 abba 和 a 写在同一行。

完整输入：

~~~text
abba
a
~~~

程序输出（不含你自己敲入的输入回显）：

~~~text
Enter text (one line):
Enter one target character:
text = [abba]
length = 4
count = 2
palindrome = true
reversed = [abba]
~~~

输出加上方括号，是为了让你看清空字符串和首尾空格，方括号本身不属于字符串。

## 3. 从输入代码开始理解

~~~java
String text = scanner.nextLine();
char target = scanner.nextLine().charAt(0);
~~~

| 执行过程 | 读到什么 | 存到哪里 |
|---|---|---|
| 第一次 nextLine() | 第一整行 abba | text |
| 第二次 nextLine() | 第二整行 a | 临时 String |
| 第二行的 charAt(0) | 字符 a | target |

第二行也可以先拆开写，含义完全一样：

~~~java
String targetLine = scanner.nextLine();
char target = targetLine.charAt(0);
~~~

注意区分字符串和字符："a" 是 String，'a' 是 char。

## 4. 对照 C++

| 操作 | Java | C++ |
|---|---|---|
| 字符串变量 | String text | std::string text |
| 读取整行 | scanner.nextLine() | std::getline(std::cin, text) |
| 读取不含空白的一段 | scanner.next() | std::cin >> text |
| 字符串长度 | text.length() | text.length() 或 text.size() |
| 第 index 个字符 | text.charAt(index) | text[index] |
| 比较内容相等 | first.equals(second) | first == second（std::string） |

上一课数组长度是 numbers.length，没有括号；这一课字符串长度是 text.length()，有括号。

### nextInt 与 nextLine 不一样

nextInt() 读取下一个整数，nextLine() 读取到当前行结束的剩余内容，并消费行结束符。

本课全程使用 nextLine()。以后若先 nextInt() 再 nextLine()，要注意数字后的换行可能还没被消费，紧接的 nextLine() 可能读到空字符串。这类似 C++ 中 cin >> 后再 getline 的常见问题。

### String 内容比较用 equals

~~~java
String first = new String("java");
String second = new String("java");
System.out.println(first == second);
System.out.println(first.equals(second));
~~~

依次输出 false、true：两个对象不同，但文本内容相同。String 的 == 比较引用是否指向同一个对象，不是逐字符比较内容；不要用某些字符串常量恰巧 == 为 true 的例子推导一般规则。

而 text.charAt(index) 返回 char，所以代码里的字符比较可以直接使用 == 或 !=。

## 5. 三个方法怎么工作？

### countCharacter：遍历统计

从下标 0 遍历到 text.length() - 1，每遇到一次目标字符，就让 count 加 1。这部分与你熟悉的 C++ 循环一致。

### isPalindrome：左右比较

以 abba 为例：

| 步骤 | 左字符 | 右字符 | 结果 |
|---|---|---|---|
| 1 | 下标 0 的 a | 下标 3 的 a | 相同，继续 |
| 2 | 下标 1 的 b | 下标 2 的 b | 相同，继续 |
| 结束 | left = 2 | right = 1 | 已检查完成，返回 true |

遇到任何一对不同字符，立即返回 false。空字符串时 right = -1，循环不会执行，也不会访问非法下标，直接返回 true。

### reverse：构造一个新字符串

String 内容不能原地修改，不能像上一课的 int 数组一样直接交换元素。这里倒着读取字符，用 StringBuilder 的 append 依次追加，最后通过 toString() 得到新字符串。

调用 reverse(text) **不会修改原来的 text**。需要保存结果时写：

~~~java
String reversed = reverse(text);
~~~

StringBuilder 也有 reverse() 方法，可以把方法体简写为：

~~~java
return new StringBuilder(text).reverse().toString();
~~~

示例保留循环，是为了让你看清反向遍历的下标变化。对于本课的 ASCII 输入，两种写法结果一致。

三个方法的时间复杂度均为 O(n)。统计和回文判断只需要 O(1) 额外空间；逆序构造新字符串需要 O(n) 空间。

## 6. 自测

| 第一行 | 第二行 | 长度 | 次数 | 回文 | 逆序 |
|---|---|---:|---:|---|---|
| abba | a | 4 | 2 | true | abba |
| hello java | a | 10 | 2 | false | avaj olleh |
| Aa | a | 2 | 1 | false | aA |
| x | x | 1 | 1 | true | x |
| 空行 | a | 0 | 0 | true | 空字符串 |

空行测试时，在第一个提示后直接按回车；第二个提示后仍需输入 a。

## 7. 自己动手

1. 增加 countDigits 方法，统计 '0' 到 '9' 的字符数量。
2. 增加 countSpaces 方法，统计空格数量。
3. 在 main 中额外输出 text.equals(reverse(text))，观察结果是否和 isPalindrome 一致，并解释为什么。
4. 自己重写 countCharacter 和 isPalindrome，不看示例。

先能回答三个问题：为什么本课不先输入长度？为什么 char 可以用 ==，String 内容比较却用 equals？为什么 reverse 不会改变原来的 text？
