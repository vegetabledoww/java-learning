import java.util.HashMap;

/*
 * 题面（LeetCode 146 · LRU 缓存 · Medium · 热题 100）
 *
 * 请你设计并实现一个满足 LRU（最近最少使用）缓存约束的数据结构。
 * 实现 LRUCache 类：
 *   1. LRUCache(int capacity)：以正整数容量 capacity 初始化 LRU 缓存；
 *   2. int get(int key)：如果关键字 key 存在于缓存中，返回它的值，否则返回 -1；
 *   3. void put(int key, int value)：如果 key 已存在，变更其数据值 value；
 *      如果不存在，插入该组 key-value。如果插入导致关键字数量超过 capacity，
 *      应该逐出最久未使用的关键字。
 *
 * 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
 *
 * 示例：
 *   LRUCache lRUCache = new LRUCache(2);
 *   lRUCache.put(1, 1);  // 缓存 {1=1}
 *   lRUCache.put(2, 2);  // 缓存 {1=1, 2=2}
 *   lRUCache.get(1);     // 返回 1
 *   lRUCache.put(3, 3);  // 逐出关键字 2，缓存 {1=1, 3=3}
 *   lRUCache.get(2);     // 返回 -1（未找到）
 *   lRUCache.put(4, 4);  // 逐出关键字 1，缓存 {4=4, 3=3}
 *   lRUCache.get(1);     // 返回 -1（未找到）
 *   lRUCache.get(3);     // 返回 3
 *   lRUCache.get(4);     // 返回 4
 *
 * 提示：1 <= capacity <= 3000，0 <= key <= 10^4，0 <= value <= 10^5，
 * 最多调用 2 * 10^5 次 get 和 put。
 *
 * 设计背景：03_design_problems 的 ArpSystem 用“时间戳 + 扫描”实现了
 * LRU 语义的淘汰（O(n)），本题的 O(1) 硬约束禁止这种偷懒——
 * 唯一出路是 HashMap + 手写双向链表的组合拳。
 */
public class LRUCache {

    // 链表节点：key 和 value 都要存。
    // 存 value 是为了 get 时直接返回；存 key 是因为逐出时手里只有节点，
    // 必须用 node.key 反查并从 HashMap 里删除，否则两个结构会失联
    static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map; // 负责 O(1) 定位：key -> 节点
    private final Node head;                  // dummy 哨兵：head.next 永远是“最新”
    private final Node tail;                  // dummy 哨兵：tail.prev 永远是“最旧”

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;   // 空缓存：两个哨兵互指，消灭“空表/单节点”特判
        tail.prev = head;
    }

    // 从链表中摘下一个节点（四个指针各改一处，前提：节点一定在链表里）
    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // 把节点插到 head 之后（= 标记为“最新使用”）
    private void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // get：O(1) 查到节点后，还要把它挪到“最新”位置——这就是“使用”会改变顺序
    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        unlink(node);
        addToFront(node);
        return node.value;
    }

    // put：分三条路——更新已有（不逐出）、满了先逐出、再插入新节点
    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            // key 已存在：只更新值并置顶，size 不变，不走逐出分支
            node.value = value;
            unlink(node);
            addToFront(node);
            return;
        }
        if (map.size() == capacity) {
            // 满了：tail.prev 就是最久未使用的节点，从两个结构里同时删除
            Node lru = tail.prev;
            unlink(lru);
            map.remove(lru.key); // 全靠节点里存的 key 反查
        }
        Node fresh = new Node(key, value);
        map.put(key, fresh);
        addToFront(fresh);
    }

    private static int passed = 0;

    private static void check(int caseNo, int expected, int actual) {
        boolean ok = expected == actual;
        if (ok) {
            passed++;
        }
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (ok ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        // 场景 1：LC 146 官方示例（capacity = 2）
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        check(1, 1, cache.get(1));   // get 命中，1 变最新
        cache.put(3, 3);             // 满，逐出最旧的 2
        check(2, -1, cache.get(2));
        cache.put(4, 4);             // 满，逐出最旧的 1
        check(3, -1, cache.get(1));
        check(4, 3, cache.get(3));
        check(5, 4, cache.get(4));

        // 场景 2：put 已存在的 key = 更新值并置顶，不触发逐出
        LRUCache cache2 = new LRUCache(2);
        cache2.put(1, 1);
        cache2.put(2, 2);
        cache2.put(1, 10);           // 更新 1 的值，1 变最新
        cache2.put(3, 3);            // 此时最旧的是 2，逐出 2
        check(6, 10, cache2.get(1));
        check(7, -1, cache2.get(2));

        // 场景 3：capacity = 1 的极端情况，每次 put 新 key 都逐出旧的
        LRUCache cache3 = new LRUCache(1);
        cache3.put(1, 1);
        cache3.put(2, 2);            // 逐出 1
        check(8, -1, cache3.get(1));
        check(9, 2, cache3.get(2));

        System.out.println(passed + "/9 passed");
    }
}
