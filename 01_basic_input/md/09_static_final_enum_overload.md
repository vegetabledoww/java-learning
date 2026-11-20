# 第九课：static、final、枚举和方法重载

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前八课代码。

| 内容 | 文件 | 重点 |
|---|---|---|
| 综合示例 | `src/09_static_final_enum_overload/StaticFinalEnumBasics.java` | `static`、`final`、枚举、方法重载 |

第八课文件 IO 作为选修内容保留。第九课回到 Java 语言本身，补齐几个在后续算法和设计题中经常出现的基础概念。

前面资料：[第五课](05_class_and_object_basics.md)、[第六课](06_inheritance_and_polymorphism.md)、[第八课](08_file_io.md)。

## 2. static：属于类的成员

普通成员属于每一个对象：

```java
Course firstCourse = new Course("Java basics", Level.BEGINNER);
Course secondCourse = new Course("Algorithms", Level.INTERMEDIATE);
```

每个课程对象都有自己的 `id`、`name` 和 `level`。

`static` 成员属于类本身，所有对象共享一份：

```java
private static int createdCount = 0;
```

创建一个 `Course` 时，构造方法让共享的 `createdCount` 加一。访问静态方法时，推荐写类名：

```java
Course.getCreatedCount()
```

它不需要先创建一个特定的课程对象，因为统计的是所有课程的总数。

静态方法不能直接访问普通成员，例如不能在 `static getCreatedCount()` 中直接使用某个对象的 `name`。因为静态方法没有一个确定的当前对象。

## 3. final：不能再次改变

`final` 变量赋值后不能再次赋值：

```java
private final int id;
private final String name;
```

本例在构造方法中给它们赋值一次，之后课程编号和名称不能改变。`final` 字段适合表示对象创建后就固定的数据。

类级别的常量通常同时使用 `static final`：

```java
public static final int MAX_COURSE_COUNT = 100;
```

它只有一份，所有代码都可以通过 `StaticFinalEnumBasics.MAX_COURSE_COUNT` 读取，而且不能修改。Java 常量通常使用全大写加下划线命名。

`final` 变量不能重新赋值，但如果它保存的是对象引用，不代表对象内部一定不可变。本课先记住“引用不能换成另一个对象”，深入的不可变对象留到以后学习。

## 4. 枚举 enum：有限的固定选项

```java
enum Level {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}
```

`Level` 只能取这三个值：

```java
Course course = new Course("Algorithms", Level.INTERMEDIATE);
```

相比直接使用字符串，枚举可以让编译器检查拼写，也能明确表达“选项只有这些”。`Level.BEGINNER` 是枚举常量，比较枚举值时可以使用 `==`。

枚举常用于状态、方向、难度、星期和菜单选项。后面的算法题可以用枚举表示方向或状态，但数组下标和整数之间仍需要明确转换。

## 5. 方法重载 overload

同一个类中，可以有多个同名方法，只要参数列表不同：

```java
public static void printCourse(Course course) {
    System.out.println(course.getInfo());
}

public static void printCourse(Course course, boolean showId) {
    System.out.println(course.getInfo(showId));
}
```

调用时，Java 根据参数数量和类型选择对应的方法：

```java
printCourse(firstCourse);
printCourse(secondCourse, true);
```

只有返回类型不同不能构成重载，例如不能只把 `int f()` 改成 `double f()`。参数列表必须不同。

方法重载和第五课的构造方法有关：一个类也可以有多个不同参数的构造方法，让对象支持多种创建方式。

## 6. 综合代码执行过程

程序创建第一个课程时：

| 步骤 | 代码 | 结果 |
|---|---|---|
| 1 | `new Course(...)` | 创建对象 |
| 2 | `createdCount++` | 共享计数从 0 变成 1 |
| 3 | `FIRST_ID + createdCount - 1` | 得到编号 1001 |
| 4 | `this.name = name` | 保存不可重新赋值的名称 |
| 5 | `this.level = level` | 保存枚举难度 |

第二个课程创建后，`Course.getCreatedCount()` 返回 2。两个对象共享 `createdCount`，但各自拥有不同的 `id`、`name` 和 `level`。

## 7. 在 IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，在 `src/09_static_final_enum_overload` 中打开 `StaticFinalEnumBasics.java`，点击 `main` 左侧的绿色三角，选择运行 `StaticFinalEnumBasics.main()`。输出会显示课程信息、创建数量、常量和修改难度后的结果。

主要输出：

```text
1001: Java basics (BEGINNER)
course 1002: Algorithms (INTERMEDIATE)
created courses = 2
max courses = 100
after level change:
1001: Java basics (INTERMEDIATE)
```

## 8. 动手练习

1. 给 `Course` 增加一个重载构造方法，只接收课程名称，默认难度为 `BEGINNER`。
2. 给 `Level` 增加 `EXPERT`，再创建一个对应课程。
3. 增加静态方法 `resetCreatedCount()`，思考为什么它能修改共享数据。
4. 尝试给 `final id` 重新赋值，观察编译器提示。
5. 增加第三个 `printCourse` 重载版本，接收 `Course` 和 `String prefix`。

学完后应该能解释：普通成员和静态成员有什么区别？为什么常量常写成 `static final`？枚举解决什么问题？方法重载需要满足什么条件？
