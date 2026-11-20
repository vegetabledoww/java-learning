# 第四课：ArrayList 与 HashMap

## 1. 这一课学什么？

继续使用 D:\JavaLearning\01_basic_input，不新建项目，不改动前三课代码。

| 程序 | 文件 | 重点 |
|---|---|---|
| 整数列表 | src/04_collections/04_ArrayListBasics.java | 增删改查、下标、遍历 |
| 学生成绩表 | src/04_collections/04_HashMapBasics.java | 姓名到成绩的映射、查询、更新、删除 |
| 单词计数 | src/04_collections/04_WordFrequency.java | 用列表保存单词，用映射统计次数 |

建议按顺序运行，不要一次把三个程序的输入都敲进同一个控制台。每个程序有自己的 main 和输入约定。

前三课说明：[第一课](01_integer_basics.md)、[第二课](02_array_basics.md)、[第三课](03_string_basics.md)。

本课不使用 Lambda、Stream、复杂菜单或文件读写。先掌握常用操作，再谈底层实现。

## 2. 先分清几种类型

| 类型 | 用途 | 访问 | 添加或拼接 |
|---|---|---|---|
| int[] | 固定长度的整数数组 | numbers[index] | 不能直接增加长度 |
| String | 内容不可变的字符串 | text.charAt(index) | 不能原地追加 |
| StringBuilder | 构建文字 | result.charAt(index) | append(...) |
| ArrayList<Integer> | 可以增删的整数列表 | numbers.get(index) | add(...) |
| HashMap<String, Integer> | 按字符串键查找整数值 | scores.get(name) | put(name, score) |

方法名由类型提供，不是所有“添加”都叫 add。ArrayList 更接近 C++ vector，HashMap 更接近 unordered_map，而不是按键排序的 map。

## 3. ArrayList：创建与常用操作

~~~java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(10);
numbers.add(20);
System.out.println(numbers.get(0));
numbers.set(1, 99);
~~~

依次得到列表 [10]、[10, 20]；读取下标 0 得到 10；修改下标 1 后变为 [10, 99]。

### 为什么是 Integer，不是 int？

Java 泛型类型参数不能直接使用 int 这样的基本类型，所以不能写 ArrayList<int>。Integer 是 int 对应的包装类型。

~~~java
numbers.add(10);
int value = numbers.get(0);
~~~

这里编译器会处理 int 和 Integer 之间的自动装箱、拆箱。入门阶段先记住：整数集合写 Integer，普通整数变量仍然可以写 int。

ArrayList<Integer> 声明元素类型；右侧 new ArrayList<>() 中的空尖括号表示由编译器推断元素类型。

### 操作对照

| 目的 | Java | C++ vector 对照 |
|---|---|---|
| 末尾添加 | numbers.add(value) | push_back(value) |
| 按下标读取 | numbers.get(index) | numbers[index] |
| 修改已有位置 | numbers.set(index, value) | numbers[index] = value |
| 按下标删除 | numbers.remove(index) | erase(begin() + index) |
| 数量 | numbers.size() | size() |
| 判空 | numbers.isEmpty() | empty() |

get、set 和按下标 remove 的合法下标是 0 到 size() - 1。set 只能修改已经存在的位置，不能用 set(size(), value) 追加；追加使用 add(value)。删除后，后面的元素会向前移动，下标也会改变。

ArrayList 的构造参数也不是元素数量：new ArrayList<Integer>(10) 只是预留初始容量，size() 仍为 0；这与 C++ vector<int>(10) 已有十个元素不同。本课使用无参构造，再逐个 add。

### remove 的两个含义：重点

对于 ArrayList<Integer>：

~~~java
numbers.remove(1);
~~~

参数是 int，会删除“下标为 1 的元素”，返回被删除的元素，不是删除数值 1。

如果想删除数值 1，要写：

~~~java
boolean removed = numbers.remove(Integer.valueOf(1));
~~~

这里选择按对象值删除的重载，只删除第一次出现的位置；找到并删除返回 true，找不到返回 false。不要把两种用法混淆。

### 两种遍历

需要下标时：

~~~java
for (int index = 0; index < numbers.size(); index++) {
    System.out.println(numbers.get(index));
}
~~~

只需要元素时，使用增强 for，类似 C++ 的范围 for：

~~~java
for (int number : numbers) {
    System.out.println(number);
}
~~~

本课增强 for 只做读取与求和。不要在这种循环中直接 add/remove 当前列表；遍历期间结构修改的正确方式留到后面学习。

## 4. 练习一：运行 ArrayListBasics_04

### 输入约定

- 初始数量 n：1 到 1000，然后输入 n 个 int 范围内的整数。
- 输入一个要追加的整数。
- 输入“要修改的下标 新值”。
- 输入要按下标删除的位置，以当时列表的状态为准。
- 输入一个要按值删除的整数，可以不存在。
- 约定所有输入合法、下标有效。本课不加入越界输入校验。
- 总和用 long；删除后可以为空，空列表总和为 0。

完整示例输入（在对应提示出现后逐行输入）：

~~~text
4
10 20 20 40
50
1 99
0
20
~~~

### 输入读取顺序

| 输入 | 对应含义 | 操作后的列表 |
|---|---|---|
| 4 | 初始数量，随后读取四个整数 | 尚未读完元素 |
| 10 20 20 40 | 四个元素 | [10, 20, 20, 40] |
| 50 | 末尾添加 | [10, 20, 20, 40, 50] |
| 1 99 | 下标 1 改为 99，原值为 20 | [10, 99, 20, 40, 50] |
| 0 | 删除下标 0，返回 10 | [99, 20, 40, 50] |
| 20 | 删除第一个数值 20 | [99, 40, 50] |

部分输出核对（省略输入提示及逐下标遍历）：

~~~text
original = [10, 20, 20, 40]
after add = [10, 20, 20, 40, 50]
old value = 20
after set = [10, 99, 20, 40, 50]
removed value = 10
after remove index = [99, 20, 40, 50]
removed by value = true
after remove value = [99, 40, 50]
sum = 189
size = 3
empty = false
~~~

自己再试：最后删除一个不存在的值；存在重复值时观察是否只删除一个；初始只有一个元素时，经过两次删除得到空列表。

## 5. HashMap：用键找值

~~~java
HashMap<String, Integer> scores = new HashMap<>();
scores.put("Alice", 80);
scores.put("Bob", 90);
scores.put("Alice", 85);
~~~

键是姓名 String，值是成绩 Integer。第三次 put 不会增加一个新的 Alice，而是把原来的成绩从 80 更新为 85，size() 仍为 2。

- 键不能重复，值可以重复：不同学生可以同分。
- 姓名区分大小写，Alice 与 alice 是两个键。
- HashMap 不保证遍历顺序，更不保证按姓名或插入先后输出。
- get(name) 按键查找，不能写成 scores[name]。

### 查询不存在的键

~~~java
Integer score = scores.get("Nobody");
~~~

不存在时返回 null，表示这里没有取得对应的值。不要直接把这种结果赋给 int，否则 null 自动拆箱会产生 NullPointerException。

本课演示两种办法：

~~~java
if (scores.containsKey(queryName)) {
    System.out.println(scores.get(queryName));
}
int scoreOrDefault = scores.getOrDefault(queryName, -1);
~~~

containsKey 判断键是否存在；getOrDefault 在键不存在时返回默认值。它不会因为查询而往映射里添加键；这与 C++ unordered_map 的 operator[] 在键不存在时会插入默认值不同。

本课成绩限定 0 到 100，所以用 -1 表示查询不到。本课只 put 非 null 的成绩，不讨论显式存入 null 的情况。

### 删除

~~~java
boolean removed = scores.remove(removeName) != null;
~~~

remove(key) 返回旧值，不存在时返回 null。由于本课不存 null，返回值不是 null 就表示确实删除了一个学生；不会因为成绩是 0 而判断错。

### 遍历键值对

~~~java
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}
~~~

先把 Map.Entry 理解成“一组键值对”：getKey() 取姓名，getValue() 取成绩。这里需要 import java.util.Map;。HashMap 的输出顺序不作为答案要求。

## 6. 练习二：运行 HashMapBasics_04

初始五组数据已固定写在代码里，不需要输入人数或初始成绩：Alice=80、Bob=90、Carol=90、David=75、Emma=88。你可以直接修改这五行 scores.put(...) 来观察初始数据的变化。

后续输入约定：姓名为不含空白的英文单词，成绩为 0 到 100 的整数，约定输入合法。

读取顺序：要添加或更新的一组姓名成绩、查询姓名、删除姓名。程序启动后先显示固定成绩表，再提示输入。

完整示例输入：

~~~text
Bob 95
Alice
Carol
~~~

| 阶段 | 结果 |
|---|---|
| 初始 | Alice=80、Bob=90、Carol=90、David=75、Emma=88，size 为 5 |
| put Bob 95 | 更新 Bob，不增加人数，size 仍为 5 |
| 查询 Alice | score = 80，score or default = 80 |
| 删除 Carol | removed = true |
| 最后 | Alice=80、Bob=95、David=75、Emma=88，size 为 4，empty 为 false |

程序每次打印映射时还会输出 size 和 empty。学生行的顺序可能与你预期不同，这是正常的。

自己再试：查询 Nobody，应显示 student not found 和 score or default = -1；删除不存在的姓名，removed 为 false；更新时用新姓名，人数应增加；把初始化代码中的两个姓名改成相同值，观察后一次 put 如何覆盖前一次，人数也会少于 put 的次数。

## 7. 综合练习：运行 WordFrequency_04

### 输入约定与示例

先输入单词数量 n（0 到 1000），然后输入恰好 n 个不含空白的英文单词。next() 每次读取一个单词，空格、换行都可以分隔。

大小写敏感，Java 与 java 是不同的键；不自动去除标点。n=0 时不再输入单词。

~~~text
6
java cpp java python cpp java
~~~

除输入提示外，输出可为：

~~~text
words = [java, cpp, java, python, cpp, java]
distinct = 3
frequencies:
java = 3
cpp = 2
python = 1
~~~

最后三行允许不同顺序。列表保留输入先后和重复项；映射每个单词只保存一个计数。distinct 是不同单词数量，不是单词总数。

### 核心代码

~~~java
for (String word : words) {
    int oldCount = frequencies.getOrDefault(word, 0);
    frequencies.put(word, oldCount + 1);
}
~~~

第一次遇到 java 时：原来没有这个键，取默认值 0，再 put 成 1；第二次读到 java 时取出 1，再更新成 2。

| 读到的单词 | 更新前次数 | 更新后次数 |
|---|---:|---:|
| java | 0 | 1 |
| cpp | 0 | 1 |
| java | 1 | 2 |
| python | 0 | 1 |
| cpp | 1 | 2 |
| java | 2 | 3 |

countWords 方法返回 HashMap<String, Integer>。输入的 ArrayList<String> 没有被修改；方法创建一个新的 HashMap，遍历列表后把统计结果返回。

本例为了同时练习两种集合，先保存列表再统计；如果只需要最终次数，也可以边输入边统计，不必保留整个列表。

## 8. IDEA 与命令行运行

在 IDEA 中仍打开 D:\JavaLearning\01_basic_input，在 src 中打开要学的 .java 文件，点击它的 main 左侧绿色三角。顶部也可以选择 ArrayListBasics_04、HashMapBasics_04、WordFrequency_04 三个运行项。

运行后点击下方 Run 控制台，按提示输入。读不够指定数量时会继续等待；不是程序卡死。程序中输入提示均使用英文，本文已说明对应含义。

命令行示例，以词频程序为例：

~~~powershell
Set-Location 'D:\JavaLearning\01_basic_input'
New-Item -ItemType Directory -Path '.\out' -Force | Out-Null
& 'D:\Apps\Java\jdk21.0.13_0\bin\javac.exe' --release 21 -encoding UTF-8 -d '.\out' '.\src\04_collections\04_WordFrequency.java'
& 'D:\Apps\Java\jdk21.0.13_0\bin\java.exe' -cp '.\out' WordFrequency_04
~~~

先确认编译没有报错，再执行运行命令。运行其他程序时，同时替换编译文件名和最后一行的类名。

## 9. 动手练习

1. 列表增加 contains(value) 查询，观察返回的 boolean。
2. 给成绩表增加输出：所有学生的平均分。先判断是否为空，避免除以零，总和用 long。
3. 给词频程序增加一个查询单词，输出它的次数；没有出现过则输出 0。
4. 独立重写 countWords，解释为什么只 get 不 put 不会更新计数。

本课先不做排序和去重扩展。学完应能解释：数组为何没有 add？remove(1) 为何不是删除数值 1？get 与 getOrDefault 有何区别？HashMap 的键重复时为何人数不增加？
