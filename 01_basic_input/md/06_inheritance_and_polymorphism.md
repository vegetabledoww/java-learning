# 第六课：继承与多态

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前五课代码。

| 程序 | 文件 | 重点 |
|---|---|---|
| 父类 | `src/06_inheritance_and_polymorphism/06_Animal.java` | 公共数据和公共方法 |
| 狗类 | `src/06_inheritance_and_polymorphism/06_Dog.java` | 继承、`super`、方法重写 |
| 猫类 | `src/06_inheritance_and_polymorphism/06_Cat.java` | 继承、方法重写 |
| 运行练习 | `src/06_inheritance_and_polymorphism/06_InheritanceBasics.java` | 父类引用、子类对象、多态调用 |

第五课学习了如何定义一个类。这一课学习多个类之间如何复用和扩展代码。

前面资料：[第五课](05_class_and_object_basics.md)。

本课先不讲抽象类和接口，先掌握继承、重写和多态的基本关系。

## 2. 父类和子类

`Animal_06` 是父类，保存所有动物都有的姓名，并提供一个默认的 `makeSound()` 方法。

```java
class Animal_06 {
    private String name;

    public Animal_06(String name) {
        this.name = name;
    }
}
```

`Dog_06` 和 `Cat_06` 是子类：

```java
class Dog_06 extends Animal_06 {
    public Dog_06(String name) {
        super(name);
    }
}
```

`extends` 表示 Dog 继承 Animal。子类可以使用父类提供的公开方法，也可以增加自己的方法。

`super(name)` 调用父类构造方法，把姓名交给父类初始化。父类没有无参数构造方法时，子类构造方法必须明确调用一个父类构造方法。

## 3. 方法重写

狗和猫发出的声音不同，所以它们分别重写父类的 `makeSound()`：

```java
@Override
public void makeSound() {
    System.out.println(getName() + " says: woof");
}
```

`@Override` 告诉编译器：这里应该重写父类已有的方法。如果方法名或参数写错，编译器会提醒我们。它也让代码读者清楚这是重写，不是随意新建一个同名方法。

重写需要满足：方法名相同、参数列表相同，返回类型也要兼容。子类可以改变方法内部的行为，但不能降低父类公开方法的访问权限。

## 4. 多态：同一种引用，不同的行为

下面的列表声明为 `ArrayList<Animal_06>`，但实际放入的是狗和猫：

```java
ArrayList<Animal_06> animals = new ArrayList<>();
animals.add(new Dog_06("旺财"));
animals.add(new Cat_06("咪咪"));
```

遍历时，变量类型是 `Animal_06`：

```java
for (Animal_06 animal : animals) {
    animal.makeSound();
}
```

第一次调用会执行 Dog 的重写方法，第二次调用会执行 Cat 的重写方法。程序根据对象的实际类型决定调用哪一个版本，这就是多态。

可以和 C++ 的基类指针或引用对照理解。Java 的普通实例方法默认支持这种动态调用；本课先不展开 `final`、虚函数表等底层细节。

## 5. 运行 InheritanceBasics_06

### 输入约定

- 第一行输入动物数量 `n`，范围是 1 到 1000。
- 接下来输入 `n` 组数据，每组依次是动物类型和名字。
- 类型只能输入 `dog` 或 `cat`，名字不含空白。
- 约定输入合法，本课不加入格式校验。

示例输入：

```text
3
dog WangCai
cat Mimi
dog Doudou
```

主要输出：

```text
sounds:
WangCai says: woof
Mimi says: meow
Doudou says: woof
```

## 6. 代码执行过程

输入 `dog WangCai` 时：

| 步骤 | 代码 | 结果 |
|---|---|---|
| 1 | `createAnimal("dog", "WangCai")` | 进入类型判断 |
| 2 | `new Dog_06(name)` | 创建狗对象 |
| 3 | `super(name)` | 调用 Animal 的构造方法 |
| 4 | `animals.add(...)` | 以 Animal_06 引用保存狗对象 |
| 5 | `animal.makeSound()` | 执行 Dog 的重写方法 |

列表的静态类型是 `Animal_06`，但对象的实际类型仍然是 `Dog_06` 或 `Cat_06`。理解“引用类型”和“实际对象类型”的区别，是理解多态的关键。

## 7. IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，在 `src/06_inheritance_and_polymorphism` 中打开 `06_InheritanceBasics.java`，点击 `main` 左侧的绿色三角，选择运行 `InheritanceBasics_06.main()`。输入写在下方 Run 控制台。

IDEA 会自动把同一文件夹中的 `06_Animal.java`、`06_Dog.java` 和 `06_Cat.java` 作为相关类参与编译。

## 8. 动手练习

1. 增加 `Bird_06` 类，让它继承 `Animal_06`，重写 `makeSound()` 输出 `tweet`。
2. 让输入支持 `bird`，并修改 `createAnimal`。
3. 给父类增加 `move()` 方法，让狗、猫分别输出不同的移动方式。
4. 思考为什么 `ArrayList<Dog_06>` 不能直接当成 `ArrayList<Animal_06>` 使用。
5. 思考如果删除 `@Override`，程序是否仍然可以运行；它对编译器和读代码的人有什么帮助？

学完后应该能解释：`extends` 做什么？`super(...)` 调用谁的构造方法？什么是方法重写？为什么同一个 `animal.makeSound()` 会产生不同输出？
