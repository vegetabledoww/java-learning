# 算法第 08 课：哈希与集合应用

## 1. 这一课学什么？

| 内容 | 文件 | 重点 |
|---|---|---|
| HashMap、HashSet | `src/08_hash_set/HashAndSet.java` | O(1) 查找、分组、判重三种用法 |

前几课里你其实已经用过"手写哈希"：Do03 的 `int[26]` 计数表，就是把字符映射到数组下标。这一课把这件事交给 Java 的内置容器：`HashMap` 存"键 → 值"的对应关系，`HashSet` 只回答"见没见过"。它们把查找从 O(n) 干到 O(1)，是"用空间换时间"的万能索引。

## 2. 哈希是什么？为什么快？

哈希表的原理一句话：**数组 + 哈希函数**。哈希函数把任意 key（字符串、整数……）算成一个数组下标，存取都直接落在那个格子里，所以平均 O(1)。

| Java | C++ 对照 | 特点 |
|---|---|---|
| `HashMap<K, V>` | `unordered_map` | 键值对，O(1) 存取 |
| `HashSet<T>` | `unordered_set` | 只存 key，O(1) 判存在 |
| `TreeMap` / `TreeSet` | `map` / `set` | 有序版本，O(log n)，后面综合课会用到 |

两个高频 API：

```java
seen.containsKey(need)              // 有没有这个 key？
counts.getOrDefault(word, 0) + 1    // 没有就给默认值 0 —— 频率统计神器
```

频率统计的标准套路（main 里演示过）：

```java
counts.put(fruit, counts.getOrDefault(fruit, 0) + 1);
```

## 3. 两数之和（LC 1 · 热题 100 第 1 题）

问题：找数组里和为 target 的两个数，返回下标。

第 02 课的 `twoSumSorted` 用对撞指针，但**前提是数组有序**。LC 1 的数组无序，排序会破坏下标——这时哈希登场：**边扫边问"我需要的补数之前见过吗"**。

```java
int need = target - numbers[i];
if (seen.containsKey(need)) {
    return new int[]{seen.get(need), i};
}
seen.put(numbers[i], i);
```

对 `{2, 7, 11, 15}`，target = 9：

| i | numbers[i] | need | seen 里有 need？ | 动作 | seen（值→下标） |
|---|---|---|---|---|---|
| 0 | 2 | 7 | 否 | 存 2→0 | {2→0} |
| 1 | 7 | 2 | 有（2→0） | 返回 [0, 1] | — |

一次遍历 O(n)。两个细节：

- **先查再存**：如果先存再查，`numbers = {4}, target = 8` 时 4 会把自己当补数，返回 [0, 0]——一个元素用了两次。
- 每个下标在 HashMap 里只进不出，一次遍历到答案为止。

## 4. 字母异位词分组（LC 49 · 热题 100）

问题：把互为异位词的单词归成组。就是 Do03（LC 438）的推广：那题是"判断一个窗口和 p 是否异位"，这题是"把所有互相异位的词分堆"。

分组题的核心是**设计 key**：同一组的元素必须拿到同一把钥匙。异位词的 26 格计数表完全相同，所以把计数表转成字符串当钥匙（`Arrays.toString(counts)`），`HashMap<String, List<String>>` 就是"钥匙 → 成员列表"的户口簿：

```java
int[] counts = new int[26];
for (int i = 0; i < word.length(); i++) {
    counts[word.charAt(i) - 'a']++;
}
String key = Arrays.toString(counts);
```

对 `["eat","tea","tan","ate","nat","bat"]`（用 A/B/C 代指三把钥匙）：

| word | 计数表 | key | 分组动作 |
|---|---|---|---|
| eat | a,e,t 各 1 | A | 新开组 A → [eat] |
| tea | a,e,t 各 1 | A | A 组加入 → [eat, tea] |
| tan | a,n,t 各 1 | B | 新开组 B → [tan] |
| ate | a,e,t 各 1 | A | A 组加入 → [eat, tea, ate] |
| nat | a,n,t 各 1 | B | B 组加入 → [tan, nat] |
| bat | a,b,t 各 1 | C | 新开组 C → [bat] |

另一常见 key：把单词按字符排序（`"eat"` → `"aet"`）。两种 key 都是 O(k) 或 O(k log k)，效果相同；计数签名版和你 Do03 的代码更连贯。

**注意**：`HashMap` 遍历组的顺序和插入顺序无关（运行输出里 [bat] 排在第二组就是这个原因）；组**内部**的顺序是插入顺序。

## 5. 最长连续序列（LC 128 · 热题 100）

问题：无序数组里找"数字连续的最长序列"的长度，要求 O(n)——排序的 O(n log n) 都不收。

用 `HashSet` 去重 + 判存在。直接想：对每个数向右数 `number+1, number+2, ...`，最坏是 O(n²)。关键技巧一句话：

> **只从序列起点开始数。** 起点 = `number - 1` 不在集合里；不是起点直接跳过。

为什么这样就是 O(n)？每条连续序列只被它的**头**完整走一遍——内层 while 的总步数等于集合元素总数，和"多少个起点"无关。非起点的判断是一次 O(1) 查询。

对 `{100, 4, 200, 1, 3, 2}`（集合 `{1,2,3,4,100,200}`）：

| number | 是起点？（number-1 不在集合） | 向右数 | 长度 |
|---|---|---|---|
| 100 | 是（99 不在） | 100 | 1 |
| 4 | 否（3 在） | 跳过 | — |
| 200 | 是 | 200 | 1 |
| 1 | 是（0 不在） | 1→2→3→4 | 4 |
| 3 | 否（2 在） | 跳过 | — |
| 2 | 否（1 在） | 跳过 | — |

答案 4。

## 6. 哈希的四种用法

| 需求 | 写法 | 本课例子 |
|---|---|---|
| 判"见过没有" | `HashSet.contains` | longestConsecutive |
| 查找 + 带附加信息 | `HashMap<值, 下标>` | twoSum |
| 按特征分组 | `HashMap<key, List<V>>` | groupAnagrams |
| 频率统计 | `getOrDefault` | main 的水果计数 |

判断该不该用哈希，看两件事：**是否在反复查找**（哈希把每次查找降到 O(1)）、**是否需要给 key 挂信息**（需要就 HashMap，不需要就 HashSet）。空间换时间——哈希解法的空间开销通常就是 O(n)。

## 7. 在 IDEA 中运行

在 IDEA 中打开工程 `D:\JavaLearning`，在 `02_algorithm/src/08_hash_set` 中打开 `HashAndSet.java`，点击 `main` 左侧绿色三角。

主要输出（分组的先后顺序来自 HashMap 内部实现，你的运行顺序可能不同）：

```text
twoSum(9) = [0, 1]
group = [eat, tea, ate]
group = [bat]
group = [tan, nat]
longest consecutive = 4
fruit counts = {apple=3, pear=2, fig=1}
```

## 8. 动手练习

1. 手动模拟 `twoSum({3, 2, 4}, 6)` 每一步，答案应为 `[1, 2]`。
2. 写出 `"tan"` 的 26 格计数表：哪些格子是 1？它和 `"nat"` 的 key 一样吗？
3. 手动模拟 `longestConsecutive({0,3,7,2,5,8,4,6,0,1})`，答案应为 9。注意两件事：重复的 0 会被 HashSet 去重；0 是起点因为 -1 不在集合里。
4. 把 main 里的水果计数抽成方法 `countFrequency(String[] words)`，返回 `HashMap<String, Integer>`。
5. 用 `computeIfAbsent` 把 `groupAnagrams` 里的 containsKey 三行改成一行：`groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);` 这是 Java 程序员更地道的写法。
6. 思考：twoSum 为什么先查再存？如果反过来先存再查，`numbers = {4}, target = 8` 会发生什么？
7. 选做：LC 560 和为 K 的子数组——前缀和（第 04 课）+ HashMap 的组合，热题 100 经典，是本课最好的实战题。

学完后应该能解释：哈希为什么平均 O(1)？twoSum 先查再存防的是什么？分组题的 key 怎么设计？longestConsecutive 为什么只从起点数？
