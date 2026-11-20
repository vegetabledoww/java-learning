# 算法第 00 课：递归与复杂度

## 1. 这一课学什么？

从这一课开始，算法课程使用独立目录：`D:\JavaLearning\02_algorithm`。IDEA 中统一在 `D:\JavaLearning` 工程里管理，不再单独打开子目录。

| 内容 | 文件 | 重点 |
|---|---|---|
| 递归与复杂度 | `src/00_recursion_complexity/RecursionAndComplexity.java` | 递归、终止条件、调用栈、复杂度 |

这个项目和 `01_basic_input` 分开。`01_basic_input` 继续保存 Java 语言基础；后续算法第 01 到第 10 课都放在 `02_algorithm` 中。

## 2. 递归是什么？

递归是方法直接或间接调用自己的过程。一个正确的递归方法必须有两部分：

1. **终止条件**：问题已经足够简单，可以直接得到答案。
2. **递归关系**：把当前问题变成规模更小的同类问题。

阶乘的定义是：

```text
0! = 1
n! = n × (n - 1)!    n > 0
```

对应代码：

```java
public static int factorial(int number) {
    if (number == 0) {
        return 1;
    }
    return number * factorial(number - 1);
}
```

`number == 0` 是终止条件；`factorial(number - 1)` 把问题缩小了 1。

如果没有终止条件，方法会不断调用自己，最终产生 `StackOverflowError`。如果递归参数没有变小，也会出现类似问题。

## 3. 调用栈如何变化？

调用 `factorial(3)` 时，可以展开为：

```text
factorial(3)
→ 3 × factorial(2)
→ 3 × 2 × factorial(1)
→ 3 × 2 × 1 × factorial(0)
→ 3 × 2 × 1 × 1
→ 6
```

方法调用时，Java 会把当前方法的局部变量和返回位置放入调用栈。递归深入时栈帧增加，遇到终止条件后逐层返回，栈帧逐层消失。

## 4. 递归求数组和

```java
public static int sumArray(int[] numbers, int index) {
    if (index == numbers.length) {
        return 0;
    }
    return numbers[index] + sumArray(numbers, index + 1);
}
```

这里的状态是“从 `index` 开始的后缀数组之和”。当 `index` 到达数组长度时，后面没有元素，和为 0。

对数组 `{2, 5, 8}` 的计算过程是：

```text
sumArray(numbers, 0) = 2 + sumArray(numbers, 1)
                     = 2 + 5 + sumArray(numbers, 2)
                     = 2 + 5 + 8 + sumArray(numbers, 3)
                     = 15
```

递归版本更适合练习“如何定义子问题”。实际工程中，简单求和通常使用循环，空间开销更小。

## 5. 递归二分查找

`binarySearch` 在有序数组中查找目标值。每次比较中间位置后，只继续搜索左半部分或右半部分：

```java
int middle = left + (right - left) / 2;
```

终止条件有两个：

- 找到目标，返回下标。
- `left > right`，搜索区间为空，返回 `-1`。

例如查找 12：

| 搜索区间 | 中间位置 | 判断 |
|---|---:|---|
| 0 到 5 | 2，值为 8 | 12 更大，搜索右侧 |
| 3 到 5 | 4，值为 17 | 12 更小，搜索左侧 |
| 3 到 3 | 3，值为 12 | 找到，返回 3 |

二分查找要求数组已经有序。它每次把搜索范围缩小到一半，所以比从头到尾遍历更快。

## 6. 时间复杂度和空间复杂度

复杂度用来描述输入规模变大时，程序所需时间或空间如何增长。初学阶段先掌握这些：

| 复杂度 | 常见例子 |
|---|---|
| `O(1)` | 读取数组的一个下标 |
| `O(log n)` | 二分查找 |
| `O(n)` | 遍历数组、递归求和 |
| `O(n²)` | 两层嵌套遍历 |

`sumArray` 每个元素访问一次，时间复杂度是 `O(n)`；递归调用最多有 n 层，额外栈空间也是 `O(n)`。

`binarySearch` 每次丢弃一半区间，时间复杂度是 `O(log n)`；递归调用深度也是 `O(log n)`。

`factorial` 进行 n 次递归调用，时间复杂度是 `O(n)`，调用栈空间也是 `O(n)`。

复杂度描述增长趋势，不关心固定的加法和乘法常数。例如 `3n + 5` 仍然记作 `O(n)`。

## 7. 在 IDEA 中运行

在 IDEA 中打开工程 `D:\JavaLearning`，在 `02_algorithm/src/00_recursion_complexity` 中打开 `RecursionAndComplexity.java`，点击 `main` 左侧的绿色三角，选择运行 `RecursionAndComplexity.main()`。

主要输出：

```text
factorial(5) = 120
numbers = [2, 5, 8, 12, 17, 21]
sum = 65
index of 12 = 3
index of 10 = -1
```

## 8. 动手练习

1. 写一个递归方法计算 `1` 到 `n` 的和。
2. 写一个递归方法返回数组中的最大值。
3. 写一个递归方法判断字符串是否为回文。
4. 画出 `factorial(4)` 的调用和返回过程。
5. 比较线性查找和二分查找的复杂度，说明二分查找为什么要求数组有序。

学完后应该能解释：递归的终止条件是什么？递归参数如何缩小？调用栈保存了什么？`O(n)` 和 `O(log n)` 哪个增长更慢？
