# 算法第 06 课：排序与比较——Java lambda 实战

## 1. 这一课学什么？

| 内容 | 文件 | 重点 |
|---|---|---|
| Java 自定义排序 | `src/06_sorting_and_comparison/SortingBasics.java` | lambda、比较器返回值、升降序、多条件排序、数组与 List |

这一课解决实战问题：**C++ 的 `sort(..., cmp)`，在 Java 中怎么写？** 重点是整数降序、字符串多条件排序、二维数组按指定列排序、List 排序。直接调用标准库，把精力放在如何表达排序规则上，不要求手写冒泡、选择、插入或快速排序。

上一课的二分查找要求数据有序，排序可以准备这个前提。但排序后的位置未必是原下标，题目要求原下标时要另外保存。

本课输入容器及元素均非 null，学生数组每行至少有 `[分数, 年龄]`。示例无需控制台输入。辅助方法返回排序副本；`Arrays.sort`、`list.sort` 本身会直接修改接收排序的容器顺序。

## 2. 从 C++ lambda 到 Java lambda

C++ 整数降序：

```cpp
sort(nums.begin(), nums.end(), [](int a, int b) {
    return a > b;
});
```

Java 对应写法：

```java
Integer[] nums = {3, 1, 5, 2};
Arrays.sort(nums, (a, b) -> Integer.compare(b, a));
// [5, 3, 2, 1]
```

| 部分 | 含义 |
|---|---|
| `nums` | 要排序的数组 |
| `(a, b)` | 排序时拿来比较的两个元素，类型由编译器推断 |
| `->` | 参数与执行代码之间的 lambda 箭头 |
| `Integer.compare(b, a)` | 比较规则的返回值 |

**a、b 是元素，不是下标，也不保证相邻。** 排序算法选择要比较的元素，你只负责回答先后关系，不用手动交换。

单个表达式可以省略大括号和 return：

```java
(a, b) -> Integer.compare(a, b)
```

等价于：

```java
(a, b) -> {
    return Integer.compare(a, b);
}
```

多条语句使用大括号，每条可能执行到的路径都要返回 int。Java 这里没有 C++ 的 `[]` 捕获列表。这个比较规则的类型叫 **Comparator**，可以用 lambda 提供它的实现，不用先写一个类。

## 3. 最关键的区别：C++ 返回 bool，Java 返回 int

C++ 比较器的 true 表示“a 排在 b 前面”。Java 根据返回值的正负号决定：

| Java 返回值 | 对 a、b 的排序要求 |
|---|---|
| 负数 | a 排在 b 前面 |
| 0 | 按当前规则，两者排序优先级相同 |
| 正数 | a 排在 b 后面 |

0 不表示两个对象一定相同。例如只按长度比较时，`"pear"` 与 `"kiwi"` 的比较结果为 0，但内容不同。

`Integer.compare(x, y)` 在 x 小于 y 时返回 -1，相等返回 0，大于时返回 1。比较器只要求正负号正确，不要求所有比较器都只返回 -1、0、1。

```java
Arrays.sort(nums, (a, b) -> Integer.compare(a, b)); // 升序
Arrays.sort(nums, (a, b) -> Integer.compare(b, a)); // 降序
```

用 a=3、b=5 手算：

| 规则 | 计算 | 对 a 的安排 |
|---|---|---|
| 升序 | `compare(3, 5) = -1` | 3 在 5 前面 |
| 降序 | `compare(5, 3) = 1` | 3 在 5 后面 |

不能照搬 C++ 写 `(a, b) -> a > b`：boolean 与要求的 int 类型不同。也不要写 `a > b ? -1 : 1`，因为相等时没有返回 0，比较关系可能自相矛盾。

**比较整数优先用 Integer.compare，不直接用 a-b、b-a。** 例如 a 为 `Integer.MIN_VALUE`、b 为 1，`a-b` 会溢出，正负号出错。long 数据用 `Long.compare(a, b)`，也不要相减后强转为 int。

规则要一致：a 在 b 前，反向比较应让 b 在 a 后；a 在 b 前、b 在 c 前，应能推出 a 在 c 前。比较过程中不要修改元素或随机决定次序，否则结果可能错误，甚至抛出异常。

## 4. int[]、Integer[]、List 分别怎么排？

| 类型 | 常用调用 | lambda 中 a、b 的类型 |
|---|---|---|
| `int[]` | `Arrays.sort(nums)`，默认升序 | 不能传自定义比较器 |
| `Integer[]` | `Arrays.sort(nums, 比较器)` | Integer，可自动拆箱为 int |
| `String[]` | `Arrays.sort(words, 比较器)` | String |
| `int[][]` | `Arrays.sort(rows, 比较器)` | int[]，各是一整行 |
| `List<Integer>` | `list.sort(比较器)` | Integer |

Integer 是 int 的包装类型，属于引用类型。Java 泛型比较器针对引用类型元素工作，没有 `Arrays.sort(int[], comparator)` 这样的重载。

```java
int[] basic = {3, 1, 5, 2};
Arrays.sort(basic); // [1, 2, 3, 5]

Integer[] boxed = {3, 1, 5, 2};
Arrays.sort(boxed, (a, b) -> Integer.compare(b, a)); // [5, 3, 2, 1]
```

如果已经有 int[]，确实需要自定义规则，可以循环装箱：

```java
Integer[] boxed = new Integer[basic.length];
for (int i = 0; i < basic.length; i++) {
    boxed[i] = basic[i];
}
```

若 int[] 只是要降序，也可以先升序排序再用双指针反转。装箱有额外开销，不必所有整数排序都换成 Integer[]。

List 的写法：

```java
List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 5, 2));
list.sort((a, b) -> Integer.compare(b, a));
// [5, 3, 2, 1]
```

需要导入 `java.util.Arrays`、`java.util.List`、`java.util.ArrayList`。使用可修改的 ArrayList，避免对 `List.of(...)` 创建的不可修改列表调用 sort。

## 5. 二维数组：分数降序，同分年龄升序

每行 `[分数, 年龄]`：

```java
int[][] students = {{90, 20}, {85, 18}, {90, 19}, {85, 17}};
Arrays.sort(students, (a, b) -> {
    int scoreOrder = Integer.compare(b[0], a[0]);
    if (scoreOrder != 0) {
        return scoreOrder;
    }
    return Integer.compare(a[1], b[1]);
});
// [[90, 19], [90, 20], [85, 17], [85, 18]]
```

**a、b 各是一整行**：a[0] 是其中一行的分数，b[0] 是另一行的分数；a[1]、b[1] 才是年龄。排序移动整行，不会把一行内部的分数和年龄互换。

| 比较的 a、b | 第一条件 | 第二条件 | 结果 |
|---|---|---|---|
| `[90,20]`、`[85,18]` | 分数不同，降序 | 不比较年龄 | 90 分在前 |
| `[90,20]`、`[90,19]` | 分数相同 | 年龄升序 | 19 岁在前 |
| `[90,19]`、`[90,19]` | 分数相同 | 年龄相同 | 返回 0 |

表格只演示规则，不代表排序内部调用比较器的实际先后顺序。

多条件排序的套路：**主条件能分出先后就返回；只有主条件相同，才看下一个条件。**

C++ 对照：

```cpp
sort(students.begin(), students.end(), [](const auto& a, const auto& b) {
    if (a[0] != b[0]) return a[0] > b[0];
    return a[1] < b[1];
});
```

常见变体：区间题每行 `[起点, 终点]`，先按起点升序，再按终点升序。把两列都写成 `Integer.compare(a[列], b[列])` 即可。

为什么 int[][] 能传比较器？因为外层的每个元素是一行 int[]，属于引用类型；int[] 的元素才是基本类型 int。

## 6. 字符串、稳定性与复用比较器

字符串先按长度升序，长度相同时按自然顺序：

```java
Arrays.sort(words, (a, b) -> {
    int lengthOrder = Integer.compare(a.length(), b.length());
    if (lengthOrder != 0) {
        return lengthOrder;
    }
    return a.compareTo(b);
});
```

`[banana, fig, pear, kiwi, apple]` 会变成 `[fig, kiwi, pear, apple, banana]`。kiwi、pear 都长 4，再比较文本，kiwi 在前。

`String.compareTo` 返回 int，按 UTF-16 字符值进行字典序比较；本课的小写英文可理解为字母序。它不是按长度排序，也不自动按汉语拼音排序。

如果只想比较长度：

```java
Arrays.sort(words, (a, b) -> Integer.compare(a.length(), b.length()));
```

此时 pear、kiwi 比较结果为 0。Java 的对象数组 `Arrays.sort` 与本课的 List 排序都是**稳定排序**：比较器认为优先级相同的元素，保留原有相对顺序。所以只按长度时 pear 仍在 kiwi 前；添加文本条件后，两者已经分出先后，会变成 kiwi 在前。

想把规则单独保存、重复使用：

```java
Comparator<Integer> descending = (a, b) -> Integer.compare(b, a);
Arrays.sort(numbers, descending);
list.sort(descending);
```

需要额外 `import java.util.Comparator;`。Comparator 是规则的类型，lambda 是具体规则。先练熟 if + return，以后再学 `comparingInt`、`thenComparing` 等简写。

这些对象排序在本课常数时间的整数比较规则下，时间为 O(n log n)，排序实现可能使用 O(n) 辅助空间。比较长字符串还需要考虑比较本身的时间。重点是规则正确，不必先背内部排序算法。

## 7. 在 IDEA 中运行

打开整个工程 `D:\JavaLearning`，进入 `02_algorithm/src/06_sorting_and_comparison`，打开 `SortingBasics.java`，点击 main 左侧的绿色三角。使用现有 JDK 21，无需输入。

主要输出：

```text
int[] ascending = [1, 2, 3, 5]
Integer[] descending = [5, 3, 2, 1]
original numbers = [3, 1, 5, 2]
words by length, then text = [fig, kiwi, pear, apple, banana]
students by score desc, age asc = [[90, 19], [90, 20], [85, 17], [85, 18]]
original students = [[90, 20], [85, 18], [90, 19], [85, 17]]
List descending = [5, 3, 2, 1]
extreme values descending = [2147483647, 0, -2147483648]
```

`Arrays.toString` 打印一维数组，`Arrays.deepToString` 打印二维数组的行内容。

辅助方法先复制再排序：一维数组用 clone，List 用 `new ArrayList<>(原列表)`。二维数组 clone 只复制外层，各行仍然共享；本课只调整行顺序，所以不会改变原数组。**之后若修改副本某行内的元素，原数组对应行也会变化**；需要互不影响时应逐行复制。

## 8. 动手练习

1. 整数：把 `sortDescending` 改成升序，测试 `{3,-1,3,0}`，再测试 `{Integer.MIN_VALUE,1,Integer.MAX_VALUE}`，确认没有减法溢出。
2. 字符串：改成“长度降序，同长按字母序升序”。`{"pear","fig","kiwi","banana"}` 应得到 `[banana, kiwi, pear, fig]`，不要把第二条件也反转。
3. 二维数组：每行 `[起点,终点]`，按起点升序，同起点按终点降序。`{{2,3},{1,4},{1,2},{2,5}}` 应得到 `[[1,4],[1,2],[2,5],[2,3]]`。
4. List：创建 `ArrayList<String>`，用 list.sort 实现与 sortByLength 相同的规则，说出 lambda 中 a、b 的类型。
5. 手动比较：按学生规则比较 `[90,20]` 与 `[85,18]`、`[90,20]` 与 `[90,19]`、两行完全相同的情况。分别返回什么？什么时候执行第二条件？
6. 实战预告：LC 56「合并区间」（热题 100），先按区间起点升序排序，再从左往右扫描合并。先自己写比较器，合并部分可留到独立实战练习。

建议先读第 2、3 节，记住负数、0、正数的含义 → 运行整数示例 → 读第 5 节写二维数组规则 → 再练字符串与 List。

学完后应该能解释：Java 与 C++ 比较器的返回值有什么区别？a、b 是什么类型？为什么 int[] 不能传比较器而 int[][] 可以？何时看第二条件？为什么不随手写 a-b？
