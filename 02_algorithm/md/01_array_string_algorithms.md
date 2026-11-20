# 算法第 01 课：数组与字符串算法

## 1. 这一课学什么？

| 内容 | 文件 | 重点 |
|---|---|---|
| 数组与字符串算法 | `src/01_array_string_algorithms/ArrayStringAlgorithms.java` | 单次遍历统计、两端交换、读写两个下标、字符处理 |

第 00 课用递归的方式思考问题，这一课回到最常用的**迭代**写法。数组与字符串是算法的主战场：后面的双指针、滑动窗口、前缀和，全部建立在数组遍历之上。这一课把最基本的四类操作练熟：遍历统计、两端交换、双下标处理、字符处理。

## 2. 单次遍历与统计

`max` 用一个变量 `result` 记录"目前为止的最大值"，从头扫到尾：

| i | numbers[i] | 当前最大 |
|---|---|---|
| 初始 | 3 | 3 |
| 1 | 7 | 7 |
| 2 | 1 | 7 |
| 3 | 9 | 9 |
| 4 | 4 | 9 |

`countGreaterThan` 同理：遍历一遍，遇到满足条件的就计数。这些方法都只有一层循环，每个元素只看一次，时间复杂度 `O(n)`。

要点：**遍历谁，复杂度就和谁的长度成正比**；只有循环嵌套才会变成 `O(n²)`（第 06 课的三种排序就是典型）。

## 3. 两端交换反转数组

`reverseArray` 反转数组：下标 `i` 从左端出发，和对称位置 `length - 1 - i` 交换，走到中点停止。

对 `{1, 2, 3, 4, 5}`：

| i | 交换 | 结果 |
|---|---|---|
| 0 | 1 和 5 | `{5, 2, 3, 4, 1}` |
| 1 | 2 和 4 | `{5, 4, 3, 2, 1}` |

n = 5 时只交换 `n / 2 = 2` 次，中间的 3 不用动。循环条件是 `i < numbers.length / 2`，写错成 `i < numbers.length` 就会每对元素交换两次，等于没反转。

两个位置从两端向中间移动——这正是第 02 课**双指针**的雏形。

## 4. 有序数组去重：读写两个下标

`removeDuplicates` 在**有序**数组上去重，返回去重后的长度。它用了两个下标：

- `read`：负责向前扫描，寻找新的元素；
- `write`：负责标记"已写入部分的下一个空位"。

对 `{1, 1, 2, 3, 3, 3, 4}`：

| read | 值 | 与已写入末尾比较 | 动作 | 写入部分 |
|---|---|---|---|---|
| 1 | 1 | 与 1 相同 | 跳过 | `{1}` |
| 2 | 2 | 新元素 | 写到下标 1 | `{1, 2}` |
| 3 | 3 | 新元素 | 写到下标 2 | `{1, 2, 3}` |
| 4 | 3 | 相同 | 跳过 | `{1, 2, 3}` |
| 5 | 3 | 相同 | 跳过 | `{1, 2, 3}` |
| 6 | 4 | 新元素 | 写到下标 3 | `{1, 2, 3, 4}` |

```java
if (sortedNumbers[read] != sortedNumbers[write - 1]) {
    sortedNumbers[write] = sortedNumbers[read];
    write++;
}
```

返回新长度 4，再用 `Arrays.copyOf` 截取前 4 个元素。一次遍历完成，`O(n)`。

为什么必须**有序**？因为去重靠的是"相同元素一定相邻"。如果无序，相同的元素会散落各处，一个下标就不够了——无序去重是第 08 课哈希的内容。

## 5. 字符串处理

`String` 是**不可变**的：不能原地修改其中的字符。想修改只有两条路：

1. `toCharArray()` 转成 `char[]`，改完再 `new String(chars)` 转回来——`reverseString` 就是这么做的，同样用两端交换；
2. 用 `StringBuilder` 逐段拼接（语言基础第 03 课讲过）。

`isPalindrome` 判断回文：`left` 和 `right` 两个下标从两端向中间移动，逐对比较；遇到不同的字符立即返回 `false`。`"level"` 走 2 对就确认是回文，最坏也只走 `n / 2` 对。

`countChar` 统计某个字符出现的次数，用 `charAt(i)` 逐个访问。统计**所有**字符的出现次数需要一张"计数表"——`int[26]` 就是它的雏形，第 08 课会升级成哈希表。

## 6. 复杂度小结

| 方法 | 核心操作 | 复杂度 |
|---|---|---|
| `max` / `min` / `countGreaterThan` | 单次遍历 | `O(n)` |
| `reverseArray` | 两端交换 | `O(n)`，交换 `n/2` 次 |
| `removeDuplicates` | 读写双下标 | `O(n)` |
| `reverseString` / `isPalindrome` / `countChar` | 字符遍历 | `O(n)` |

这一课所有算法都是单层循环，`O(n)`。区别只在于"下标怎么移动"：一个下标从头走到尾，两个下标从两端走向中间，或者两个下标一读一写。

## 7. 在 IDEA 中运行

在 IDEA 中打开工程 `D:\JavaLearning`（现在所有课程都在这一个工程里），在 `02_algorithm/src/01_array_string_algorithms` 中打开 `ArrayStringAlgorithms.java`，点击 `main` 左侧的绿色三角运行。

主要输出：

```text
numbers = [3, 7, 1, 9, 4]
max = 9
min = 1
count greater than 4 = 2
reversed = [4, 9, 1, 7, 3]
before dedup = [1, 1, 2, 3, 3, 3, 4]
after dedup  = [1, 2, 3, 4]
word = level
reversed word = level
is palindrome = true
count of 'l' = 2
```

## 8. 动手练习

1. 手动模拟：写出 `reverseArray` 对 `{1, 2, 3, 4}` 的每一轮交换。
2. 写 `sumEven(int[] numbers)`：返回数组中所有偶数的和。
3. 写 `secondMax(int[] numbers)`：不排序，找出第二大的数（注意可能有重复，如 `{5, 5, 3}` 的第二大是 3 还是 5？先想清楚定义）。
4. 写 `countVowels(String text)`：统计元音 a、e、i、o、u 的总个数。
5. 写 `isPalindromeIgnoreCase(String text)`：忽略大小写的回文判断（提示：`Character.toLowerCase`）。
6. 思考：`removeDuplicates` 为什么必须要求有序？无序数组想去重该怎么做？

学完后应该能解释：单次遍历为什么是 `O(n)`？两端交换为什么只需 `n/2` 次？读写两个下标如何原地去重？`String` 为什么不能原地反转？
