import java.util.PriorityQueue;

public class LinkedListLesson {

    // 链表节点：一个值 + 一个指向下一个节点的引用（相当于 C++ 的指针）
    // next 默认为 null，表示“没有下一个”
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    /*
     * 题面（LeetCode 206 · 反转链表 · Easy · 热题 100）
     *
     * 给你单链表的头节点 head，请你反转链表，并返回反转后的新头节点。
     *
     * 示例 1：head = [1,2,3,4,5] → [5,4,3,2,1]
     * 示例 2：head = [1,2]       → [2,1]
     * 示例 3：head = []          → []
     *
     * 提示：链表节点数目范围 [0, 5000]
     * 官方进阶：迭代和递归两种方法都试试（本课写迭代版，
     * 递归版作为练习挑战——递归思路类似你没选的递归回溯课）。
     */
    // 解法：迭代三指针。prev 是“已反转部分”的头，current 是待处理节点，
    // next 暂存后继防止断链；每步把 current 的箭头掉头指向 prev
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next; // 先记住后面的路，掉头之后就找不到了
            current.next = prev;          // 箭头掉头
            prev = current;               // prev 前进
            current = next;               // current 前进
        }
        return prev;
    }

    /*
     * 题面（LeetCode 141 · 环形链表 · Easy · 热题 100）
     *
     * 给你一个链表的头节点 head，判断链表中是否有环。
     * 如果链表中某个节点可以通过连续跟踪 next 指针再次到达，
     * 则链表中存在环。
     *
     * 示例 1：head = [3,2,0,-4]，尾节点接到下标 1 的节点 → true
     * 示例 2：head = [1,2]，尾节点接到下标 0 → true
     * 示例 3：head = [1]，无环 → false
     *
     * 提示：节点数目范围 [0, 10^4]
     * 官方进阶：你能用 O(1) 空间解决吗？
     * （哈希表存“见过的节点”是 O(n) 空间的朴素解；快慢指针是 O(1) 空间的经典解）
     */
    // 解法：快慢指针——第 02 课双指针的链表形态。慢的每次走 1 步、
    // 快的每次走 2 步；若有环，快指针会先“套圈”追上慢指针
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // 注意：== 比较的是“同一个节点对象”（引用相等），不是值相等！
            // 值可以重复，但节点是唯一对象；类比 C++ 的指针地址相等
            if (slow == fast) {
                return true;
            }
        }
        // fast 或 fast.next 走到了 null：到底了，无环
        return false;
    }

    /*
     * 题面（LeetCode 21 · 合并两个升序链表 · Easy · 热题 100）
     *
     * 将两个升序链表合并为一个新的升序链表并返回。
     * 新链表是通过拼接给定的两个链表的所有节点组成的。
     *
     * 示例 1：list1 = [1,2,4], list2 = [1,3,4] → [1,1,2,3,4,4]
     * 示例 2：list1 = [], list2 = []           → []
     * 示例 3：list1 = [], list2 = [0]          → [0]
     */
    // 解法：dummy 哨兵 + 双指针。dummy 是假头，让“新链表的头”不再特殊
    // （省掉“第一个接谁要单独处理”的特判）；依次比较两条链的当前头，
    // 小的接到结果后面——归并思想，和第 06/09 课一脉相承
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0); // 哨兵：值随便填，我们只用它的 next
        ListNode current = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        // 有一条走完了：把另一条的剩余整段接上（剩余部分本来就升序）
        current.next = (list1 != null) ? list1 : list2;
        return dummy.next; // 真正的头在哨兵后面
    }

    /*
     * 题面（LeetCode 23 · 合并 K 个升序链表 · Hard · 热题 100）
     *
     * 给你一个链表数组 lists，每个链表都已按升序排列，
     * 请你将所有链表合并成一个升序链表并返回。
     *
     * 示例：lists = [[1,4,5],[1,3,4],[2,6]] → [1,1,2,3,4,4,5,6]
     *
     * 提示：0 <= k <= 10^4 条链表，节点总数 0 <= n <= 10^4
     *
     * 这是第 09 课欠下的“链表版”——当时用 int[][] 模拟，现在用真链表实现，
     * 堆的用法完全相同，还更简洁。
     */
    // 解法：第 09 课的 k 路归并 + 真链表。堆里放每条链的当前头节点；
    // 弹出全局最小接到结果上，再把它的下一个补进堆。
    // 链表版比数组版简洁的原因：节点自带 next，不用手动记录 (row, col) 位置
    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        while (!minHeap.isEmpty()) {
            ListNode top = minHeap.poll();
            current.next = top;
            current = current.next;
            if (top.next != null) {
                minHeap.offer(top.next);
            }
        }
        return dummy.next;
    }

    // 工具：把数组连成链表，返回头节点（内部也用了 dummy 哨兵）
    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }
        return dummy.next;
    }

    // 工具：把链表打印成 1 -> 2 -> 3 的样子
    private static String listToString(ListNode head) {
        StringBuilder text = new StringBuilder();
        for (ListNode current = head; current != null; current = current.next) {
            if (text.length() > 0) {
                text.append(" -> ");
            }
            text.append(current.val);
        }
        return text.toString();
    }

    public static void main(String[] args) {
        // 测试 1：反转链表
        ListNode head = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("original = " + listToString(head));
        System.out.println("reversed = " + listToString(reverseList(head)));

        // 测试 2：环形链表（LC 141 官方示例：[3,2,0,-4]，尾节点接到下标 1）
        ListNode cycleHead = buildList(new int[]{3, 2, 0, -4});
        ListNode tail = cycleHead;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = cycleHead.next;
        System.out.println("with cycle    = " + hasCycle(cycleHead));
        System.out.println("without cycle = " + hasCycle(buildList(new int[]{1, 2, 3})));

        // 测试 3：合并两个升序链表
        ListNode merged = mergeTwoLists(buildList(new int[]{1, 2, 4}), buildList(new int[]{1, 3, 4}));
        System.out.println("merged two = " + listToString(merged));

        // 测试 4：合并 K 个升序链表（第 09 课 LC 23 的链表版）
        ListNode[] lists = {buildList(new int[]{1, 4, 5}), buildList(new int[]{1, 3, 4}), buildList(new int[]{2, 6})};
        System.out.println("merged k   = " + listToString(mergeKLists(lists)));
    }
}
