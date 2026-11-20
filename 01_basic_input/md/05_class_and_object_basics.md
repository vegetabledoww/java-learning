# 第五课：类、对象与学生列表

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前四课代码。

| 程序 | 文件 | 重点 |
|---|---|---|
| 学生类 | `src/05_class_and_object/05_Student.java` | 成员变量、构造方法、封装、对象方法 |
| 学生列表 | `src/05_class_and_object/05_StudentBasics.java` | 创建对象、`ArrayList<Student_05>`、查找和更新 |

前四课学习了基本类型、数组、方法、字符串和集合。这一课把相关数据和操作放进一个类中，开始学习 Java 面向对象。

前面资料：[第一课](01_integer_basics.md)、[第二课](02_array_basics.md)、[第三课](03_string_basics.md)、[第四课](04_collections_basics.md)。

本课先不讲继承、接口、抽象类、Lambda 和 Stream。先弄清楚“类是什么、对象是什么、对象如何调用方法”。

## 2. 类和对象

类可以理解为一种自定义数据类型。`Student_05` 类描述学生具有哪些数据，以及学生可以做什么。

```java
Student_05 student = new Student_05("Alice", 18, 90);
student.printInfo();
```

这里有三个动作：

1. `Student_05` 是类型名。
2. `new Student_05(...)` 根据构造方法创建一个对象。
3. `student` 保存对象的引用，可以调用对象的方法。

可以把类和 C++ 的 `class` 对照理解。Java 的对象通常通过引用变量使用，创建对象时使用 `new`。

## 3. 成员变量和构造方法

`05_class_and_object/05_Student.java` 中的三个变量属于每一个学生对象：

```java
private String name;
private int age;
private int score;
```

每次 `new Student_05(...)` 都会得到一组独立的 `name`、`age` 和 `score`。

构造方法的名字必须和类名相同，而且没有返回值：

```java
public Student_05(String name, int age, int score) {
    this.name = name;
    this.age = age;
    this.score = score;
}
```

参数名和成员变量名相同时，`this.name` 表示当前对象的成员变量，右边的 `name` 表示构造方法参数。`this` 可以理解为“当前这个对象”。

如果不写构造方法，Java 会提供一个无参数构造方法；一旦自己写了带参数的构造方法，编译器就不会再自动提供无参数版本。

## 4. 封装和对象方法

成员变量使用 `private`，表示类外部不能直接访问：

```java
// 不能在 StudentBasics_05 中直接写 student.score = 100;
```

类提供公开方法，让外部按照规定使用对象：

```java
public void updateScore(int newScore) {
    score = newScore;
}

public boolean isPassed() {
    return score >= 60;
}
```

`updateScore` 修改当前对象的成绩；`isPassed` 根据当前对象的成绩返回结果。方法内部可以访问本类的 `private` 变量，调用者只需要知道方法的用途。

这和 C++ 中把数据放在 `private` 区域、通过 `public` 成员函数访问的思路相同。

## 5. 把对象放入 ArrayList

集合的元素类型可以是自定义类：

```java
ArrayList<Student_05> students = new ArrayList<>();
students.add(new Student_05("Alice", 18, 90));
students.add(new Student_05("Bob", 19, 58));
```

遍历时，每个元素都是一个 `Student_05` 对象：

```java
for (Student_05 student : students) {
    student.printInfo();
}
```

这和前一课的 `ArrayList<Integer>` 类似，只是元素类型从 `Integer` 换成了自己定义的 `Student_05`。C++ 中可以对照理解为 `vector<Student_05>`。

## 6. 运行 StudentBasics_05

### 输入约定

- 第一行输入学生数量 `n`，范围是 1 到 1000。
- 接下来输入 `n` 组数据，每组依次是：姓名、年龄、成绩。
- 姓名不含空白；年龄和成绩是整数；成绩范围是 0 到 100。
- 最后输入要更新的姓名和新成绩。
- 约定输入合法，本课不加入越界和格式校验。

示例输入：

```text
3
Alice 18 90
Bob 19 58
Carol 18 76
Bob 85
```

主要输出如下：

```text
students:
Alice: age = 18, score = 90, passed = true
Bob: age = 19, score = 58, passed = false
Carol: age = 18, score = 76, passed = true
average score = 74.66666666666667
best student = Alice
updated = true
students after update:
Alice: age = 18, score = 90, passed = true
Bob: age = 19, score = 85, passed = true
Carol: age = 18, score = 76, passed = true
```

`HashMap` 和 `ArrayList` 的遍历顺序问题不适用于这里：学生列表按照添加顺序遍历。查找更新时，本例找到第一个同名学生后就停止；输入约定中姓名应保持唯一更容易理解。

## 7. 代码执行过程

输入 `Alice 18 90` 时，程序执行：

| 步骤 | 代码 | 结果 |
|---|---|---|
| 1 | `new Student_05("Alice", 18, 90)` | 创建一个学生对象 |
| 2 | `this.name = name` | 对象保存姓名 Alice |
| 3 | `this.age = age` | 对象保存年龄 18 |
| 4 | `this.score = score` | 对象保存成绩 90 |
| 5 | `students.add(...)` | 把对象放入列表 |

计算最高分时，`findBestStudent` 先把第一个对象作为暂时最高分，再依次比较后面的对象。这个循环保持的事实是：处理过的对象中，`bestStudent` 始终是成绩最高的学生。

计算平均分时使用 `long total` 累加，再把总和转换成 `double` 后除以学生数量，避免整数除法截掉小数。

## 8. IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，在 `src/05_class_and_object` 中打开 `05_StudentBasics.java`，点击 `main` 左侧的绿色三角运行。输入要写在下方 Run 控制台，不是代码编辑区。

IDEA 会根据当前文件自动生成运行配置；如果顶部还没有配置，点击 `05_StudentBasics.java` 中 `main` 左侧的绿色三角，选择运行 `StudentBasics_05.main()` 即可。`05_Student.java` 会作为同一文件夹中的相关类自动参与编译。

## 9. 动手练习

1. 给 `Student_05` 增加 `isAdult()` 方法，年龄达到 18 时返回 `true`。
2. 增加一个 `findStudent` 方法，按姓名返回学生；找不到时返回 `null`，并在调用处判断。
3. 统计及格人数。先调用 `isPassed()`，再用一个整数计数。
4. 给学生增加第二个成绩，比较“只保存一个成绩”和“用 `ArrayList<Integer>` 保存多个成绩”的区别。
5. 思考为什么 `StudentBasics_05` 可以调用 `student.getScore()`，却不能直接访问 `student.score`。

学完后应该能解释：`new Student_05(...)` 做了什么？构造方法和普通方法有什么区别？`this` 指向谁？为什么要把成员变量设为 `private`？为什么可以写 `ArrayList<Student_05>`？
