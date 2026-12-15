// DoMessageQueue 的自测入口：补齐 DoMessageQueue 后，运行 main，显示 54/54 passed 即通过。

import java.util.List;

public class DoMessageQueueMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把 listTopic 结果格式化成 [a=2, b=1] 形式，便于与期望值对照。
    private static String Format(List<String> names) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(names.get(i));
        }
        sb.append(']');
        return sb.toString();
    }

    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // ---- 组 1：md 示例一（基本流程）----
        DoMessageQueue q1 = new DoMessageQueue(3);
        failed += CheckCase(++total, true, q1.subscribe("news"));
        failed += CheckCase(++total, true, q1.publish("news", "a1", 5));
        // 一条消息消费一条，格式 topic:content:priority。
        failed += CheckCase(++total, "news:a1:5", q1.poll());
        // 收完队列空。
        failed += CheckCase(++total, "", q1.poll());
        failed += CheckCase(++total, "[]", Format(q1.listTopic()));

        // ---- 组 2：md 示例二（三道关卡 + 容量上限）----
        DoMessageQueue q2 = new DoMessageQueue(2);
        // 未订阅的主题不能发布。
        failed += CheckCase(++total, false, q2.publish("x", "m1", 3));
        failed += CheckCase(++total, true, q2.subscribe("x"));
        // 重复订阅失败。
        failed += CheckCase(++total, false, q2.subscribe("x"));
        failed += CheckCase(++total, true, q2.publish("x", "m1", 3));
        failed += CheckCase(++total, true, q2.publish("x", "m2", 1));
        // capacity=2 已满，m3 进不来。
        failed += CheckCase(++total, false, q2.publish("x", "m3", 2));
        // 优先级合法也进不来（容量关卡先于一切）。
        failed += CheckCase(++total, false, q2.publish("x", "m4", 9));
        // 3 级比 1 级紧急，先被消费。
        failed += CheckCase(++total, "x:m1:3", q2.poll());
        failed += CheckCase(++total, "[x=1]", Format(q2.listTopic()));
        failed += CheckCase(++total, "x:m2:1", q2.poll());

        // ---- 组 3：md 示例三（排序规则综合）----
        DoMessageQueue q3 = new DoMessageQueue(10);
        failed += CheckCase(++total, true, q3.subscribe("a"));
        failed += CheckCase(++total, true, q3.subscribe("b"));
        failed += CheckCase(++total, true, q3.subscribe("c"));
        failed += CheckCase(++total, true, q3.publish("c", "m1", 9));
        failed += CheckCase(++total, true, q3.publish("a", "m2", 9));
        failed += CheckCase(++total, true, q3.publish("a", "m3", 1));
        failed += CheckCase(++total, true, q3.publish("b", "m4", 9));
        failed += CheckCase(++total, true, q3.publish("b", "m5", 8));
        // 优先级 0 非法。
        failed += CheckCase(++total, false, q3.publish("a", "m6", 0));
        // a、b 条数并列 2 按字典序，c 只 1 条。
        failed += CheckCase(++total, "[a=2, b=2, c=1]", Format(q3.listTopic()));
        // 三条 9 级按发布序号先后消费。
        failed += CheckCase(++total, "c:m1:9", q3.poll());
        failed += CheckCase(++total, "a:m2:9", q3.poll());
        failed += CheckCase(++total, "b:m4:9", q3.poll());
        // 9 级取完轮到 8 级。
        failed += CheckCase(++total, "b:m5:8", q3.poll());
        // 只剩 a 的 1 级消息。
        failed += CheckCase(++total, "[a=1]", Format(q3.listTopic()));
        failed += CheckCase(++total, "a:m3:1", q3.poll());
        failed += CheckCase(++total, "", q3.poll());

        // ---- 组 4：空队列消费 + 满后腾位 ----
        DoMessageQueue q4 = new DoMessageQueue(1);
        // 没发任何消息就 poll，返回空串。
        failed += CheckCase(++total, "", q4.poll());
        failed += CheckCase(++total, "[]", Format(q4.listTopic()));
        failed += CheckCase(++total, true, q4.subscribe("t"));
        failed += CheckCase(++total, true, q4.publish("t", "p1", 9));
        // capacity=1 已满。
        failed += CheckCase(++total, false, q4.publish("t", "p2", 5));
        failed += CheckCase(++total, "t:p1:9", q4.poll());
        // 腾出一格后同一主题可再发。
        failed += CheckCase(++total, true, q4.publish("t", "p2", 5));
        failed += CheckCase(++total, "[t=1]", Format(q4.listTopic()));

        // ---- 组 5：优先级边界 1/9 与同级 FIFO ----
        DoMessageQueue q5 = new DoMessageQueue(5);
        failed += CheckCase(++total, true, q5.subscribe("k"));
        failed += CheckCase(++total, true, q5.publish("k", "lo", 1));
        failed += CheckCase(++total, true, q5.publish("k", "hi", 9));
        // 边界外：0 和 10 都非法。
        failed += CheckCase(++total, false, q5.publish("k", "bad0", 0));
        failed += CheckCase(++total, false, q5.publish("k", "bad10", 10));
        failed += CheckCase(++total, "k:hi:9", q5.poll());
        failed += CheckCase(++total, "k:lo:1", q5.poll());
        // 三条同优先级，按发布先后依次消费。
        failed += CheckCase(++total, true, q5.publish("k", "f1", 3));
        failed += CheckCase(++total, true, q5.publish("k", "f2", 3));
        failed += CheckCase(++total, true, q5.publish("k", "f3", 3));
        failed += CheckCase(++total, "k:f1:3", q5.poll());
        failed += CheckCase(++total, "k:f2:3", q5.poll());
        failed += CheckCase(++total, "k:f3:3", q5.poll());
        failed += CheckCase(++total, "", q5.poll());

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
