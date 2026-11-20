# 第七课：异常处理与输入校验

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前六课代码。

| 程序 | 文件 | 重点 |
|---|---|---|
| 异常处理练习 | `src/07_exception_handling/07_ExceptionBasics.java` | `try-catch`、`finally`、输入校验、常见异常 |

前六课已经能编写完整的 Java 程序，但输入错误、除数为零或下标越界时，程序可能直接中断。这一课学习如何捕获已知错误，并给用户一个可理解的结果。

前面资料：[第五课](05_class_and_object_basics.md)、[第六课](06_inheritance_and_polymorphism.md)。

本课先学习使用异常，不急着自定义异常类，也不展开复杂的日志系统。

## 2. 什么是异常？

异常表示程序运行过程中出现了当前代码没有正常完成的情况。例如：

| 异常 | 常见原因 |
|---|---|
| `InputMismatchException` | `nextInt()` 读取到了不是整数的内容 |
| `ArithmeticException` | 整数除法除以 0，或程序主动报告除数为 0 |
| `IndexOutOfBoundsException` | 访问数组或列表不存在的下标 |
| `NullPointerException` | 对 `null` 引用调用方法 |

异常不是普通的返回值。没有处理时，它会沿着调用关系向上交给更外层；如果一直没有处理，程序会打印错误信息并结束。

## 3. try-catch：捕获异常

基本结构如下：

```java
try {
    // 可能发生异常的代码
} catch (ArithmeticException exception) {
    // 发生这种异常时执行
}
```

第七课的计算部分使用这个结构：

```java
try {
    double result = calculate(firstNumber, secondNumber, operation);
    System.out.println("result = " + result);
} catch (ArithmeticException exception) {
    System.out.println("calculation failed: " + exception.getMessage());
}
```

`try` 中的代码正常完成时，`catch` 不执行；如果抛出了匹配的 `ArithmeticException`，程序跳到 `catch`，然后继续执行后面的代码。

## 4. finally：无论结果如何都执行

```java
finally {
    System.out.println("calculation finished");
}
```

`finally` 通常用于释放资源或执行收尾操作。本例无论计算成功还是除数为零，都会输出计算结束。关闭 `Scanner` 也属于收尾工作。

## 5. 输入校验和恢复

`nextInt()` 遇到文字时会抛出 `InputMismatchException`，而且错误的文字仍然留在输入流中。如果只 catch 不读取它，下一次循环还会读到同一个错误内容，形成死循环。

本课的 `readInteger` 做了两件事：

```java
try {
    return scanner.nextInt();
} catch (InputMismatchException exception) {
    System.out.println("Invalid integer, try again.");
    scanner.next();
}
```

捕获异常后，`scanner.next()` 丢弃错误 token，下一轮循环才有机会读取新的输入。这是“捕获错误、清理现场、重新尝试”的基本模式。

运算符校验不需要异常：程序先读取字符串，再判断它是否只有一个字符且属于 `+ - * /`。能用普通判断解决的输入规则，不必强行使用异常。

## 6. 主动抛出异常

`calculate` 在除法分支主动报告除数为零：

```java
if (secondNumber == 0) {
    throw new ArithmeticException("cannot divide by zero");
}
```

`throw` 表示现在无法完成这个操作，把异常交给调用处处理。方法本身负责发现问题，`main` 负责决定如何向用户显示问题。

这体现了方法分工：底层方法报告失败原因，外层方法决定交互方式。这里只使用运行时异常，所以方法声明不必写 `throws`；后面学习文件读写时会再介绍必须声明或捕获的受检异常。

## 7. 数组下标异常

```java
try {
    System.out.println(numbers[index]);
} catch (IndexOutOfBoundsException exception) {
    System.out.println("index is out of range");
}
```

数组 `numbers` 的合法下标是 0、1、2。输入 3、-1 或更大的值时，程序捕获异常并输出提示，程序仍然可以正常结束。

本例把数组访问单独放在 `printArrayValue` 方法中。方法内部处理自己能够解释的下标问题，调用者不需要知道异常的具体细节。

## 8. 在 IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，在 `src/07_exception_handling` 中打开 `07_ExceptionBasics.java`，点击 `main` 左侧的绿色三角，选择运行 `ExceptionBasics_07.main()`。输入写在下方 Run 控制台。

示例输入：

```text
abc
12
0
/
3
```

输入 `abc` 后程序会提示重新输入整数；输入 `0` 作为除数时会捕获算术异常；输入数组下标 `3` 时会提示下标越界。

正常计算示例：

```text
12
5
/
1
```

主要输出：

```text
result = 2.4
calculation finished
array value = 20
```

## 9. 动手练习

1. 给计算器增加 `%` 取余运算，并处理除数为 0。
2. 让程序在运算符输入错误时显示允许的四种运算符。
3. 把数组改成 `ArrayList<Integer>`，比较数组下标异常和列表下标异常的类名。
4. 思考为什么捕获 `InputMismatchException` 后必须调用 `scanner.next()`。
5. 尝试把 `catch (ArithmeticException)` 改成 `catch (Exception)`，观察它能捕获什么，并思考为什么通常应该捕获更具体的异常类型。

学完后应该能解释：异常和普通返回值有什么区别？`try`、`catch`、`finally` 各自负责什么？`throw` 做什么？为什么输入错误后必须清理错误 token？
