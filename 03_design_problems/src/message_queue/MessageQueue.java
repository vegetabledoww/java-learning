import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// 题面：见同目录 MessageQueue.md

public class MessageQueue {
    // 一条消息 = 主题 + 内容 + 优先级 + 发布序号。
    // 同优先级的消息靠序号比先后，所以发布时必须把序号带上。
    private static class Message {
        String topic;
        String content;
        int priority;
        int seq;

        Message(String topic, String content, int priority, int seq) {
            this.topic = topic;
            this.content = content;
            this.priority = priority;
            this.seq = seq;
        }
    }

    private final int capacity;                      // 最多同时存放的未消费消息数
    private final List<Message> messages = new ArrayList<>(); // 当前未消费的消息
    private final Set<String> subscribed = new HashSet<>();   // 已订阅的主题
    private int nextSeq = 1;                         // 下一条消息的发布序号

    public MessageQueue(int capacity) {
        this.capacity = capacity;
    }

    // 解法：Set 自带查重，add 返回 false 就是"已经订阅过"。
    public boolean subscribe(String topic) {
        return subscribed.add(topic);
    }

    // 解法：三道关卡按顺序查，任一不过就整体放弃；
    // 注意失败的 publish 不占发布序号，nextSeq 只在成功后自增。
    public boolean publish(String topic, String content, int priority) {
        if (!subscribed.contains(topic)) {
            return false; // 未订阅
        }
        if (messages.size() >= capacity) {
            return false; // 已满
        }
        if (priority < 1 || priority > 9) {
            return false; // 优先级越界
        }
        messages.add(new Message(topic, content, priority, nextSeq));
        nextSeq++;
        return true;
    }

    // 解法：线性扫全表选最优——先比优先级（大者优先），
    // 并列时比序号（小者先发）。选中后从列表移除，腾出容量。
    public String poll() {
        if (messages.isEmpty()) {
            return "";
        }
        int best = 0;
        for (int i = 1; i < messages.size(); i++) {
            Message b = messages.get(best);
            Message c = messages.get(i);
            if (c.priority > b.priority
                    || (c.priority == b.priority && c.seq < b.seq)) {
                best = i;
            }
        }
        Message winner = messages.remove(best);
        return winner.topic + ":" + winner.content + ":" + winner.priority;
    }

    // 解法：一趟 HashMap 统计各主题未消费条数，
    // 再把条目收集成列表，按"条数降序、名字升序"两级排序后拼串。
    public List<String> listTopic() {
        Map<String, Integer> count = new HashMap<>();
        for (Message m : messages) {
            int old = count.getOrDefault(m.topic, 0);
            count.put(m.topic, old + 1);
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(count.entrySet());
        entries.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue(); // 条数降序
            }
            return a.getKey().compareTo(b.getKey()); // 名字升序
        });

        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entries) {
            result.add(entry.getKey() + "=" + entry.getValue());
        }
        return result;
    }
}
