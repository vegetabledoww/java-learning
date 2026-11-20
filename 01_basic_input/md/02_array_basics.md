# 第二课：数组、循环和方法

第一课说明见 [输入两个整数，输出和与最大值](01_integer_basics.md)。本文件与第一课说明统一放在项目的 md 文件夹中。

## 1. 项目与学习方式

继续使用 D:\JavaLearning\01_basic_input，不新建项目。第一课 01_IntegerBasics.java 保留在 src/01_integer_basics，第二课放在 src/02_array_basics/02_ArrayBasics.java。

和第一课一样，提供能直接运行的完整示例。建议先只看题目自己尝试，再对照代码；最后完成文末练习，不要只复制运行。

本课重点：创建数组、遍历数组、length、方法接收数组，以及修改数组元素会影响调用方这一行为。

## 2. 题目与输入约定

输入 n 个整数，输出原数组、总和、平均值、最大值、最小值，最后原地反转数组并输出。

- 第一个整数 n 满足 1 <= n <= 1000。
- 后续输入恰好 n 个 Java int 范围内的整数，使用空格或换行分隔。
- 约定输入合法，本课不处理空数组、非整数或缺少数据。
- 总和用 long，平均值用 double；不要求固定两位小数。
- 反转必须修改原数组，不额外创建结果数组。
- 数组打印形式为 [元素1, 元素2, ...]。

### 示例一

输入：

~~~text
5
3 8 -2 6 5
~~~

输出：

~~~text
original = [3, 8, -2, 6, 5]
sum = 20
average = 4.0
max = 8
min = -2
reversed = [5, 6, -2, 8, 3]
~~~

### 示例二：平均值不是整数

输入：

~~~text
2
1 2
~~~

输出：

~~~text
original = [1, 2]
sum = 3
average = 1.5
max = 2
min = 1
reversed = [2, 1]
~~~

### 示例三：只有一个数

输入：

~~~text
1
-7
~~~

输出：

~~~text
original = [-7]
sum = -7
average = -7.0
max = -7
min = -7
reversed = [-7]
~~~

## 3. 在 IDEA 中运行

1. 打开项目 D:\JavaLearning\01_basic_input。
2. 在左侧打开 src → 02_array_basics → 02_ArrayBasics.java，不要打开 out 中的 .class 文件。
3. 点击本文件 main 左侧的绿色三角，选择运行 ArrayBasics_02.main()。也可以在顶部选择 ArrayBasics_02 运行配置。
4. 点击下方“运行 / Run”控制台，输入示例一：先输入 5 并回车，再输入 3 8 -2 6 5 并回车。
5. 如果读完 n 但还没有输入足够的整数，程序会继续等待，这不是卡死。

第一课和第二课都有 main；运行哪一课，取决于你选择的运行入口，而不是当前项目里只能存在一个 main。

如果 SDK 提示无效，在项目结构中选择已有 Corretto 21，或添加 D:\Apps\Java\jdk21.0.13_0。语言级别和编译目标均使用 21。

## 4. 对照 C++ 学习

### 创建数组

~~~java
int[] numbers = new int[count];
~~~

Java 的数组是对象，长度在创建后固定。这里 count 可以运行时输入，不需要使用 C++ 的非标准变长栈数组写法。Java 的 int 数组创建后元素默认为 0。

| 操作 | Java | C++ 常见写法 |
|---|---|---|
| 按输入长度创建 | int[] numbers = new int[count]; | std::vector<int> numbers(count); |
| 访问元素 | numbers[index] | numbers[index] |
| 获取元素个数 | numbers.length | numbers.size()（vector） |
| 遍历下标 | index < numbers.length | index < numbers.size() |

注意：这只是用法对照，Java 数组不是可自动扩容的 vector。length 是数组的属性，后面没有括号，不要写成 length()。下标范围是 0 到 length - 1。

### 数组求和与整数溢出

~~~java
long sum = 0;
for (int index = 0; index < numbers.length; index++) {
    sum += numbers[index];
}
~~~

sum 从一开始就是 long，所以每次累加都按 long 进行。n 不超过 1000 且每个元素为 int，long 足够保存本题总和。

### 平均值与整数除法

~~~java
return (double) calculateSum(numbers) / numbers.length;
~~~

先转成 double，再做除法。例如 3 / 2 是整数除法，结果为 1；3.0 / 2 才会得到 1.5。

不要写成 (double) (calculateSum(numbers) / numbers.length)：那是先丢掉小数，再转浮点数。本课打印 double 的默认形式，不做小数位格式化；浮点数也不保证所有小数都能精确表示。

### 最大值为什么从第一个元素开始？

~~~java
int maximum = numbers[0];
~~~

不能随便初始化成 0。若输入全是负数，0 根本不在数组里，却可能被误当成最大值。

之后依次使用 Math.max(maximum, numbers[index]) 更新。Math.min 的用法同理。Math.max 比较两个值，不是直接求一个 int 数组的最大值，所以本例仍然需要循环。

### 方法接收数组：Java 始终是值传递

~~~java
public static void reverse(int[] numbers)
~~~

传入数组时，复制的是“引用的值”，不是整个数组。调用方与方法中的引用指向同一个数组，因此修改 numbers[0] 等元素，调用方也能看到变化。

对照 C++ 时，不要直接把它理解成 int[]& 这样的引用参数：Java 没有这种写法，也不是按引用传递。

区分两件事：

- numbers[0] = 99：修改共享数组里的元素，调用方可见。
- numbers = new int[3]：只让方法里的局部参数指向新数组，不会让调用方变量也改指向。

本课的 reverse 返回 void，main 中仍能输出修改后的数组，就是为了观察这个行为。

### 原地反转：左右两端交换

对 [3, 8, -2, 6, 5]：

| 步骤 | 左下标 | 右下标 | 交换后的数组 |
|---|---:|---:|---|
| 1 | 0 | 4 | [5, 8, -2, 6, 3] |
| 2 | 1 | 3 | [5, 6, -2, 8, 3] |
| 停止 | 2 | 2 | 中间元素无需交换 |

每次交换后 left++、right--。循环外侧的元素已经到达最终位置；只需继续处理两指针之间的部分。当 left >= right，全部完成。

交换使用临时变量，写法与你熟悉的 C++ 基础写法相同。此方法时间复杂度 O(n)，额外空间 O(1)。

### 为什么使用 Arrays.toString？

~~~java
System.out.println(Arrays.toString(numbers));
~~~

直接打印 numbers 通常显示类似 [I@... 的类型与标识信息，不会逐个显示元素。Arrays.toString(numbers) 才是这里需要的可读数组内容。

它需要 import java.util.Arrays;。Math 属于 java.lang，无需额外 import。

## 5. 方法分工

| 方法 | 返回类型 | 作用 | 是否修改数组 |
|---|---|---|---|
| calculateSum | long | 累加 | 否 |
| calculateAverage | double | 总和除以长度 | 否 |
| findMax | int | 找最大值 | 否 |
| findMin | int | 找最小值 | 否 |
| reverse | void | 原地反转 | 是 |
| main | void | 输入、调用方法、输出 | 调用 reverse 后改变 |

为方便理解，每个统计方法独立遍历；平均值再次求和也很直观。总共是常数次遍历，整体时间复杂度仍是 O(n)。暂时不把所有逻辑挤进一个循环。

## 6. 命令行运行

在 PowerShell 逐条执行，确认编译没有报错后再运行：

~~~powershell
Set-Location 'D:\JavaLearning\01_basic_input'
New-Item -ItemType Directory -Path '.\out' -Force | Out-Null
& 'D:\Apps\Java\jdk21.0.13_0\bin\javac.exe' --release 21 -encoding UTF-8 -d '.\out' '.\src\02_array_basics\02_ArrayBasics.java'
& 'D:\Apps\Java\jdk21.0.13_0\bin\java.exe' -cp '.\out' ArrayBasics_02
~~~

## 7. 自测与动手练习

除了三个完整示例，还要试这些输入：

| 输入（空格可换成换行） | 总和 | 平均值 | 最大值 | 最小值 | 反转结果 |
|---|---:|---:|---:|---:|---|
| 3 -8 -3 -5 | -16 | -5.333333333333333 | -3 | -8 | [-5, -3, -8] |
| 4 0 0 0 0 | 0 | 0.0 | 0 | 0 | [0, 0, 0, 0] |
| 2 2147483647 2147483647 | 4294967294 | 2147483647.0 | 2147483647 | 2147483647 | [2147483647, 2147483647] |

读懂后自己完成，不必一次全做：

1. 增加 countPositive 方法，统计大于 0 的元素数量。
2. 增加 findFirstIndex 方法，返回目标数第一次出现的下标，找不到返回 -1。
3. 在 main 中连续调用两次 reverse，观察数组是否恢复原样，并解释原因。
4. 自己写一个方法，尝试把参数重新赋值为 new int[3]，对比修改元素与重新赋值参数的区别。
5. 合上示例，自己重新写出求和与反转。后续可以把自己的版本单独存为 ArrayBasics_02Practice.java；public 类名也要同步改成 ArrayBasics_02Practice。

学完应能回答：为什么最大值不能从 0 开始？为什么平均值要先转 double？为什么 void 的 reverse 能改变 main 里的数组？
