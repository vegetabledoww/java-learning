# 算法第 11 课：综合设计题 —— LRU 缓存（毕业课）

## 1. 这一课学什么？

| 内容 | 文件 | 重点 |
|---|---|---|
| LRU 缓存 | `src/11_lru_cache/LRUCache.java` | HashMap + 手写双向链表的焊接，get/put 全 O(1) |

毕业课的定位：把前 10 课的工具合体。第 08 课的 `HashMap` 负责"找得到"，第 10 课的双向链表负责"排得快"，LRU 缓存把两者焊死在一起。它是面试出现率最高的设计题（没有之一），也是检验链表课学得扎不扎实的试金石。

## 2. 需求分析与"偷懒"的对照

LRU（Least Recently Used）缓存的行为规则：

- 容量固定为 `capacity`；
- `get(key)` 命中 → 该 key 变成"最新使用"；
- `put(key, value)`：key 已存在 → 更新值并变最新；不存在 → 插入为最新，若超出容量则**逐出最久未使用**的 key。

关键约束：`get` 和 `put` 都必须 **O(1)**。回头看，`03_design_problems` 里的两个题都用过"偷懒"实现 LRU 语义：ArpSystem 给每个表项记时间戳、淘汰时线性扫描找最旧（O(n)）；MultiWindowSystem 用 `++maxLayer` 计数器表达置顶。本题 O(1) 硬约束下，这些手段**全部被禁止**。

需要同时满足两个 O(1)：

1. **O(1) 找到任意 key 的数据**；
2. **O(1) 把任意节点摘下来、插到"最新"位置**（并 O(1) 知道"最旧"是谁）。

单一结构都做不到，必须组合拳。

## 3. 结构设计：HashMap + 双向链表

| 结构 | 负责 | 提供 |
|---|---|---|
| `HashMap<Integer, Node>` | O(1) 定位：key → 节点 | `map.get(key)` |
| 双向链表（头端=最新，尾端=最旧） | 维护使用顺序 | `unlink` / `addToFront` / `tail.prev` |

**为什么必须双向？** 摘除任意节点要修改"它前驱的后继"——单向链表找前驱要 O(n)，双向链表 `node.prev` 一步到位。

**为什么要 dummy 哨兵？** 第 10 课的老朋友：`head`/`tail` 两个假节点互指后，"链表为空"、"只有一个节点"、"逐出后变空"全都不再是特判，`unlink`/`addToFront` 永远安全。

**节点里为什么要存 key？** 逐出时手里只有 `tail.prev` 这个节点，必须用 `node.key` 反查并 `map.remove`——节点不带 key，两个结构就失联了。这是本题最容易被面试官追问的点。

两个核心辅助操作（各改 4 个指针，顺序建议先接后断）：

```java
private void unlink(Node node) {
    node.prev.next = node.next;
    node.next.prev = node.prev;
}

private void addToFront(Node node) {
    node.next = head.next;
    node.prev = head;
    head.next.prev = node;
    head.next = node;
}
```

## 4. get 与 put 的流程

`get(key)`：查 map → 没有返回 -1；有 → `unlink` + `addToFront`（命中也是"使用"，要置顶）→ 返回 `node.value`。

`put(key, value)` 分三条路：

1. **key 已存在**：更新值 + 置顶，`size` 不变，**不走逐出分支**（易错点！）；
2. **不存在且已满**：摘 `tail.prev`（最旧）→ `unlink` → `map.remove(lru.key)`；
3. **新建节点**：`map.put(key, fresh)` + `addToFront(fresh)`。

复杂度：get/put 均 O(1)，空间 O(capacity)。

## 5. 单结构为什么不行？

| 方案 | 查 key | 摘/插节点 | 找最旧 | 结论 |
|---|---|---|---|---|
| 只有 HashMap | O(1) | — | O(n) 扫描 | ✗ |
| 只有链表（数组同理） | O(n) | O(1) | O(1)（尾端） | ✗ |
| HashMap + 双向链表 | O(1) | O(1) | O(1)（tail.prev） | ✓ |

本质：HashMap 知道"每个元素在哪"但不知道"谁最旧"；链表知道"顺序"但查东西要一步步走。两个结构各补对方的短板，代价是**每次操作都要同步维护两边**——这是所有"组合结构"设计题的通用心法。

## 6. 进阶预告：LFU 缓存（LC 460 · Hard · 选做）

LFU（Least Frequently Used）按**访问频率**逐出：频率最低的先走，频率相同再逐出最久未使用的。思路是在 LRU 外面加一层"频率桶"：

- `HashMap<Integer, Node>`：key → 节点（不变）；
- `HashMap<Integer, DoubleList>`：频率 → 该频率的双向链表（桶）；
- 节点多存一个 `freq`，每次命中就把它从旧桶摘下、插进新桶头；
- 逐出时去最小频率桶摘 `tail.prev`，桶空了删桶。

建议先把 LRU 写熟、能默写，再挑战 LFU。

## 7. 在 IDEA 中运行

在 IDEA 中打开工程 `D:\JavaLearning`，在 `02_algorithm/src/11_lru_cache` 中打开 `LRUCache.java`，点击 `main` 左侧绿色三角。

主要输出：

```text
case 1: expected = 1, actual = 1, PASS
case 2: expected = -1, actual = -1, PASS
case 3: expected = -1, actual = -1, PASS
case 4: expected = 3, actual = 3, PASS
case 5: expected = 4, actual = 4, PASS
case 6: expected = 10, actual = 10, PASS
case 7: expected = -1, actual = -1, PASS
case 8: expected = -1, actual = -1, PASS
case 9: expected = 2, actual = 2, PASS
9/9 passed
```

三个场景分别覆盖：官方示例（命中置顶、两次逐出）、put 已存在 key（更新置顶、改变逐出对象）、capacity = 1 的极端情况。

## 8. 动手练习

1. 手动模拟官方示例的每一步，画出链表形状（`head ↔ a ↔ b ↔ tail`），标注每步谁最新谁最旧。
2. 手动模拟 capacity = 1 的场景，体会"每次 put 新 key 都逐出"。
3. 写一个调试方法 `keysFromNewToOld()`：从 `head.next` 沿 `next` 走到 `tail`，打印沿途所有 key——用来随时核对两个结构是否同步。
4. 思考：为什么 put 已存在的 key 不触发逐出？（提示：size 会变大吗？）
5. 思考：如果只有单向链表 + HashMap，`unlink` 退化成什么复杂度？
6. 回炉：用本题的 O(1) 结构重做 `03_design_problems` 里 ArpSystem 的 ARP 表淘汰（替换"时间戳 + 扫描"），对比两种实现的复杂度。
7. 选做：LC 460 LFU Cache（Hard），按第 6 节的频率桶思路实现。
8. 面试加餐：LRU 如何支持并发？了解"分段锁 / ConcurrentHashMap + 各段独立链表"的思路即可，不必深究。

学完后应该能解释：两个结构各管什么？节点里为什么必须存 key？为什么必须双向链表 + 哨兵？put 已存在 key 和新建 key 的流程差在哪？——能白板默写 LRU，这门课就算毕业了。
