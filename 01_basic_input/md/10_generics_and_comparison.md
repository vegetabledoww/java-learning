# 第十课：泛型、Comparable 与 Comparator

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前九课代码。

| 内容 | 文件 | 重点 |
|---|---|---|
| 泛型与排序 | `src/10_generics_and_comparison/GenericsAndComparison.java` | 泛型方法、自然顺序、比较器、对象排序 |

这一课是进入算法学习前的重要准备。数组和集合中的对象经常需要排序，Java 必须知道两个对象如何比较。

前面资料：[第四课](04_collections_basics.md)、[第六课](06_inheritance_and_polymorphism.md)、[第九课](09_static_final_enum_overload.md)。

本课使用具名比较器，不使用 Lambda。先理解接口和比较规则，再学习更短的写法。

## 2. 泛型：把类型作为参数

前面写过：

```java
ArrayList<Integer> numbers = new ArrayList<>();
ArrayList<String> words = new ArrayList<>();
```

尖括号中的 `Integer` 和 `String` 就是类型参数。泛型让同一个集合结构可以保存不同类型，同时让编译器检查类型是否正确。

本课的泛型方法是：

```java
public static <T> void printArray(T[] values)
```

这里的 `<T>` 声明一个类型变量，`T[]` 表示“某一种类型的数组”。调用时传入 `ScoreRecord[]`，Java 会推断 `T` 是 `ScoreRecord`。

方法中的 `T value` 表示当前元素，方法不需要提前写死为 `ScoreRecord`，所以也可以用于 `String[]` 或 `Integer[]`。

泛型解决的是“代码可以复用，同时保留类型检查”。它和 `Object` 不同：使用 `Object` 往往还需要强制类型转换，泛型通常不需要。

## 3. Comparable：对象的默认顺序

`ScoreRecord` 声明：

```java
class ScoreRecord implements Comparable<ScoreRecord>
```

表示它提供了和另一个 `ScoreRecord` 比较的方法：

```java
@Override
public int compareTo(ScoreRecord other) {
    return Integer.compare(score, other.score);
}
```

`compareTo` 的返回值含义是：

| 返回值 | 含义 |
|---|---|
| 小于 0 | 当前对象排在 other 前面 |
| 等于 0 | 两个对象在当前排序规则下相等 |
| 大于 0 | 当前对象排在 other 后面 |

本例的自然顺序是成绩从低到高。因此：

```java
Arrays.sort(records);
```

会直接使用 `ScoreRecord.compareTo`。

比较整数时使用 `Integer.compare`，比直接写 `score - other.score` 更稳妥，避免整数相减溢出。

## 4. Comparator：指定额外的排序规则

一个类只能有一种 `Comparable` 自然顺序，但实际需求可能有很多种：按姓名、按成绩降序、按年龄等。这时使用 `Comparator<T>`：

```java
class ScoreDescendingComparator implements Comparator<ScoreRecord> {
    @Override
    public int compare(ScoreRecord first, ScoreRecord second) {
        return Integer.compare(second.getScore(), first.getScore());
    }
}
```

排序时把比较器传给 `Arrays.sort`：

```java
Arrays.sort(records, new ScoreDescendingComparator());
```

这次不会使用 `compareTo`，而是使用比较器的 `compare` 方法。`NameComparator` 则按姓名的字典顺序比较。

可以这样理解：

| 工具 | 作用 |
|---|---|
| `Comparable` | 类型自己定义的默认顺序 |
| `Comparator` | 外部提供的某一种排序规则 |
| `compareTo` | 默认规则的方法 |
| `compare` | 比较器规则的方法 |

## 5. 三次排序过程

程序中的同一个数组依次排序：

```text
原始：Carol 76，Alice 90，Bob 85
自然顺序：Carol 76，Bob 85，Alice 90
成绩降序：Alice 90，Bob 85，Carol 76
姓名顺序：Alice 90，Bob 85，Carol 76
```

排序会改变数组中元素的排列位置，但不会创建新的 `ScoreRecord` 对象。数组中的元素仍然是原来的三个对象。

## 6. 在 IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，在 `src/10_generics_and_comparison` 中打开 `GenericsAndComparison.java`，点击 `main` 左侧的绿色三角，选择运行 `GenericsAndComparison.main()`。

主要输出：

```text
original:
Carol = 76
Alice = 90
Bob = 85
sorted by natural score:
Carol = 76
Bob = 85
Alice = 90
sorted by score descending:
Alice = 90
Bob = 85
Carol = 76
sorted by name:
Alice = 90
Bob = 85
Carol = 76
```

## 7. 动手练习

1. 增加 `AgeComparator`，给 `ScoreRecord` 增加年龄字段后按年龄排序。
2. 把自然顺序改成成绩降序，观察 `Arrays.sort(records)` 的结果变化。
3. 给 `NameComparator` 增加同名时按成绩降序的第二排序条件。
4. 把 `printArray` 改成接收 `Integer[]`，再改回泛型版本，比较两种写法的复用性。
5. 思考为什么 `compareTo` 返回 0 时，排序只表示“当前规则下相等”，不一定表示两个对象完全相同。

学完后应该能解释：泛型解决什么问题？`Comparable` 和 `Comparator` 有什么区别？为什么同一个数组可以按照不同规则多次排序？
