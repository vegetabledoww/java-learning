# 第一课：输入两个整数，输出和与最大值

本项目继续收录基础练习：第二课见 [数组、循环和方法](02_array_basics.md)，代码为 src/02_ArrayBasics.java；运行时选择对应的 main。

## 1. 学习目标与题目

你已经有 C++ 基础，这一课不重复讲循环、变量的概念，先熟悉 Java 程序结构、键盘输入、方法调用和输出。

**题目：** 从键盘输入两个整数，输出它们的和与最大值。

- 输入：两个 Java int 范围内的整数，使用空格或换行分隔。
- int 范围：-2147483648 到 2147483647。
- 输出：第一行是和，第二行是最大值。
- 两个数相等时，最大值就是这个数。
- 本课约定输入合法，不处理字母、缺少输入或超过 int 范围等情况。
- 和使用 long 保存，避免两个合法 int 相加超出 int 范围。

### 示例一

输入：

~~~text
12 7
~~~

输出：

~~~text
sum = 19
max = 12
~~~

### 示例二

输入：

~~~text
-8 -3
~~~

输出：

~~~text
sum = -11
max = -3
~~~

## 2. 项目文件

~~~text
01_basic_input/
├── src/
│   ├── 01_integer_basics/
│   │   └── 01_IntegerBasics.java   第一课
│   └── 02_array_basics/
│       └── 02_ArrayBasics.java     第二课
├── .idea/                  IDEA 项目与运行配置
├── 01_basic_input.iml      IDEA Java 模块配置
├── md/
│   ├── 01_integer_basics.md 本说明：第一课
│   └── 02_array_basics.md   第二课说明
└── out/                    编译时生成，不需要手写
~~~

这是独立项目，打开时请选 D:\JavaLearning\01_basic_input，**不要只打开外层 JavaLearning 文件夹，也不要只打开某一个 Java 文件**。

## 3. 在 IDEA 中运行

1. 选择 File → Open，打开 D:\JavaLearning\01_basic_input。可以选择在新窗口中打开。
2. 如果出现是否信任项目的提示，确认这是自己的本地项目后再信任。
3. 按 Ctrl+Alt+Shift+S，确认 Project SDK 是本机的 Corretto 21。若显示 SDK 无效，选择 Add SDK → JDK，指定 D:\Apps\Java\jdk21.0.13_0。
4. 确认 Project language level 为 21。本项目的字节码目标也已经设为 21，不要选 27。
5. 打开 src/01_integer_basics/01_IntegerBasics.java，点击 main 左侧的绿色三角，运行 IntegerBasics_01.main()，也可以选已配置的 IntegerBasics_01 运行项。
6. 点击下方 Run 控制台，输入 12 7，再按回车。

**刚开始没有输出不代表卡住了：程序在等待你输入两个整数。** 如果分两行输入，先输入 12 并回车，再输入 7 并回车。

## 4. 对照 C++ 理解代码

### 程序入口与类

~~~java
public class IntegerBasics_01 {
    public static void main(String[] args) {
    }
}
~~~

- 传统 Java 程序把方法放在类里；本课的类名是 IntegerBasics_01。
- public 类的名称要和文件名一致，所以文件叫 01_IntegerBasics.java。
- public static void main(String[] args) 是这里使用的程序入口，对照 C++ 的 int main() 理解即可。
- main 的返回类型是 void，不需要写 return 0。
- String[] args 用于接收命令行参数，本课暂时不用。
- static 可以先理解为：调用这些方法不需要先创建 IntegerBasics_01 对象；暂时不展开类与对象的细节。

### 键盘输入

~~~java
Scanner scanner = new Scanner(System.in);
int firstNumber = scanner.nextInt();
int secondNumber = scanner.nextInt();
~~~

对照 C++ 的 cin >> firstNumber >> secondNumber 理解。

- import java.util.Scanner; 引入 Scanner 类的名称，方便在代码中直接使用；它不是 C++ 那样的头文件文本包含。
- System.in 是标准输入。
- nextInt() 读取一个整数，空格和换行都可以作为分隔。
- 本例读取结束后调用 scanner.close()。它也会关闭关联的 System.in；这个小程序之后不再读取键盘，因此可以这样做。

### 方法：对照 C++ 的函数

~~~java
public static int findMax(int firstNumber, int secondNumber) {
    if (firstNumber >= secondNumber) {
        return firstNumber;
    }
    return secondNumber;
}
~~~

参数、返回值、if 和 return 的作用与你学过的 C++ 很接近。Java 通常把类里的这种函数称为“方法”。本例把求和与取最大值拆开，是为了练习方法的定义和调用。

### 为什么求和前要转成 long？

~~~java
return (long) firstNumber + secondNumber;
~~~

Java 的 int 是 32 位有符号整数，long 是 64 位有符号整数。这里先把第一个数转换成 long，使加法按 long 计算。

**不能只把结果变量改成 long，而仍然先做 int 加法：**

~~~java
long sum = firstNumber + secondNumber;
~~~

如果两个 int 相加已经溢出，再存入 long 也无法恢复正确答案。用 2147483647 和 1 就能验证区别。

### 输出与字符串拼接

~~~java
System.out.println("sum = " + sum);
~~~

对照 C++ 的 cout << "sum = " << sum << endl 理解。

- println 输出后换行。
- 这里左边是字符串，所以 + 表示把数值拼接到文字后面。
- 注意："sum = " + 2 + 3 会得到 sum = 23，而 "sum = " + (2 + 3) 才会得到 sum = 5。本例先算好 sum 再输出，避免混淆。

## 5. 不使用 IDEA，也可以运行

在 PowerShell 中逐条执行：

~~~powershell
Set-Location 'D:\JavaLearning\01_basic_input'
New-Item -ItemType Directory -Path '.\out' -Force | Out-Null
& 'D:\Apps\Java\jdk21.0.13_0\bin\javac.exe' --release 21 -encoding UTF-8 -d '.\out' '.\src\01_integer_basics\01_IntegerBasics.java'
& 'D:\Apps\Java\jdk21.0.13_0\bin\java.exe' -cp '.\out' IntegerBasics_01
~~~

最后输入 12 7 并回车。javac 负责编译，java 负责启动程序，-cp 指定编译结果的位置。先确认编译没有报错，再执行运行命令。

## 6. 建议自己验证的输入

| 输入 | 和 | 最大值 | 检查点 |
|---|---:|---:|---|
| 12 7 | 19 | 12 | 第一个数较大 |
| 3 9 | 12 | 9 | 第二个数较大 |
| 5 5 | 10 | 5 | 相等 |
| -8 -3 | -11 | -3 | 两个负数 |
| 0 -2 | -2 | 0 | 包含零 |
| 2147483647 1 | 2147483648 | 2147483647 | 和超出 int 上限 |
| -2147483648 -1 | -2147483649 | -1 | 和低于 int 下限 |

## 7. 学完后自己改一改

先运行原程序、读懂每个方法，再独立完成这些练习：

1. 增加 findMin 方法，输出最小值。
2. 增加输出：两个数是否相等。
3. 增加输出：两个数的差，思考结果是否也需要 long。
4. 不看原程序，自己重新写一遍输入、求和与取最大值。

先不急着学继承、集合或框架。能解释“从哪里输入、在哪里计算、由谁输出”，这一课就达标了。
