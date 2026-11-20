# 算法第 12 课：record 与 Iterator（语言特性补充课）

## 1. 这一课学什么？

| 内容 | 文件 | 重点 |
|---|---|---|
| record 与 Iterator | `src/12_record_iterator/RecordAndIterator.java` | 纯数据类型、可变 key 的坑、边遍历边删 |

这一课不是算法题，是语言特性补充课——补的是核对 C++ 设计题集合时发现的两个空白：移植代码里大量使用的 `record`（对应 C++ 的 pair/tuple/小 struct），以及 DhcpServer 里 `Iterator.remove` 对应的"边遍历边删"。学完后读 03_design_problems 的 Java 代码就没有语法障碍了。

## 2. record：一行顶十几行的纯数据类型

```java
record Machine(int remainingCapacity, int machineIndex) { }
```

这一行，编译器白送**五件套**：全参构造器、按字段名命名的访问器、按所有字段比较的 `equals`、配套的 `hashCode`、可读的 `toString`（输出 `Machine[remainingCapacity=64, machineIndex=2]`）。

和 C++ `struct` 的对照（record 的近亲，但白送的东西多得多）：

| | C++ `struct` | Java `record` |
|---|---|---|
| 构造器 | 手写或聚合初始化 | 白送 |
| 字段访问 | `m.x`（公共字段） | `m.x()`（访问器方法） |
| equals/hashCode | 不白送（C++20 可 `operator==() = default`） | 白送 |
| toString | 没有这回事 | 白送 |
| 可变性 | 字段默认可变 | **天生不可变**（全部 final） |

**三个实用细节**：

1. 访问器是**方法**不是字段——`a.remainingCapacity()`，和 C++ 直接 `m.x` 的手感不同；
2. **compact constructor**：只写校验，赋值自动补全：

```java
record Percent(int value) {
    Percent {
        if (value < 0 || value > 100) throw new IllegalArgumentException(...);
    }
}
```

3. **record pattern**（JDK 21）：`obj instanceof Machine(int cap, int idx)` 直接解构出两个字段，连访问器都不用调。

## 3. 为什么 record 是 HashMap key 的安全选择

哈希表存取的流程是：`hashCode()` 决定条目待在哪个"桶"，`equals()` 决定桶里哪一条是你要的。**这套机制默认 key 的哈希值永不改变**。

可变类当 key 的经典事故（本课 main 的场景 3）：`MutablePoint` 的 hashCode 按字段 `x` 计算，`put` 时 x=1 落在 1 号桶；之后 `setX(99)`——对象自己的哈希值变成 99 号桶的，但条目还躺在 1 号桶里。结果：

- `get(p)` → 去 99 号桶找 → null；
- `get(new MutablePoint(1))` → 回到 1 号桶，但桶里那条的 x 已经是 99，equals 不匹配 → null。

条目还占着内存，却**永远查不到了**。record 天生不可变、哈希值终生不变，这类事故从根上不可能发生。03_design_problems 里 `Machine`、`TimeoutEvent` 等全用 record，就有这层考虑。

## 4. 什么时候不用 record？

record 隐式 final（不能被继承）、字段不可变，它是"数据载体"，不是"状态容器"：

| 场景 | 用什么 | 例子 |
|---|---|---|
| 多返回值 / pair / tuple 替代 | record | `Machine`、`TimeoutEvent`、`LogEntry` |
| HashMap/HashSet 的 key、分组签名 | record | `Percent` 这类值对象 |
| 需要可变状态的结构 | 传统类 | `LRUCache.Node`（prev/next 要改）、链表节点 |
| 有行为有状态的系统组件 | 传统类 | `TimerSystem`、`DhcpServer` |

一句话：**值用 record，状态用类**。

## 5. 边遍历边删：ConcurrentModificationException

`ArrayList` 内部有个修改计数器 `modCount`。for-each 循环持有迭代器，每次 `next()` 都检查"我的计数 == 列表的计数"——循环体里直接调 `list.remove()` 会改计数，下一次 `next()` 立刻发现不一致，抛 `ConcurrentModificationException`（ fail-fast：与其让你带着错位继续跑，不如当场炸给你看）。

两种正确姿势：

```java
Iterator<Integer> it = numbers.iterator();     // 姿势 1：Iterator.remove
while (it.hasNext()) {
    int number = it.next();
    if (条件) {
        it.remove();                           // 迭代器自己删，计数一致
    }
}

numbers.removeIf(n -> 条件);                    // 姿势 2：一行式，内部就是 Iterator.remove
```

顺带一个重载陷阱：`numbers.remove(1)` 是**按下标**删，`numbers.remove(Integer.valueOf(1))` 才是**按内容**删——`List<Integer>` 上这两个重载同时存在，写错不报错但语义全变。

## 6. 和旧课的连接

- record 的"值语义"正是第 08 课 HashMap 的理想 key（可变 key 的坑就是 08 课没来得及讲的暗面）；
- `Iterator.remove` 是 DhcpServer 移植里 `vector::erase` 的对应物，也是 07/08 课各种容器遍历的底层机制；
- record pattern 的解构思想，和第 10 课 `instanceof` 判型一脉相承。

## 7. 在 IDEA 中运行

在 IDEA 中打开工程 `D:\JavaLearning`，在 `02_algorithm/src/12_record_iterator` 中打开 `RecordAndIterator.java`，点击 `main` 左侧绿色三角。

主要输出（14 个 case 对应 7 个场景）：

```text
case 1: expected = Machine[remainingCapacity=64, machineIndex=2], actual = Machine[remainingCapacity=64, machineIndex=2], PASS
case 2: expected = true, actual = true, PASS
...
case 12: expected = ConcurrentModificationException, actual = ConcurrentModificationException, PASS
case 13: expected = [2, 4], actual = [2, 4], PASS
case 14: expected = [2, 4], actual = [2, 4], PASS
14/14 passed
```

## 8. 动手练习

1. 手动模拟 MutablePoint 事故：画出 `put(p)` 后桶的分布，再画出 `setX(99)` 之后 `get(p)` 的查找路径，解释两次 null。
2. 写一个 `record Scale(int width, int height)`，加 compact constructor 校验"都是正数"，并测试非法输入抛异常。
3. 把第 02 课 `twoSumSorted` 返回的 `int[]{left, right}` 改成 `record Pair(int left, int right)`，对比两种返回方式的可读性。
4. 写一个方法：只遍历一次，用 `Iterator` 同时删除列表里的所有 null 和负数（思考：为什么 `removeIf(n -> n == null || n < 0)` 一行就行）。
5. 思考：record 为什么隐式 final、字段为什么必须 final？从"能安全当 HashMap key"这个角度解释设计动机。
6. 回炉：打开 `03_design_problems/src/resource_dispatch_system/ResourceDispatchSystem.java`，解释 `record Machine` 是怎么和 `TreeSet` 比较器配合的（record 不自动实现 Comparable，比较器从哪来）。
7. 选做：查一下 `record` 允许定义实例方法吗？允许定义静态方法吗？动手试试 `Machine` 里加一个 `boolean canServe(int request)`。

学完后应该能解释：record 白送哪五件套？可变类当 key 为什么会失踪？CME 什么时候抛、两种正确姿势是什么？什么时候该用 record、什么时候必须用传统类？
