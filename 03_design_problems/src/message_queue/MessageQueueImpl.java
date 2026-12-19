import java.util.*;

public class MessageQueueImpl {
    private final int cap;
    Map<String, Boolean> sub = new HashMap<>(); // 存放是否被订阅

    // 设计一个消息结构体
    private static class MessageBody {
        String topic;
        String content;
        int priority;
        int seq; // 发布序号，从全局计数器领取编号
    }

    // 优先队列：自定义排序规则，分为两级
    Queue<MessageBody> maxHeap = new PriorityQueue<>((a, b) -> {
        if (a.priority != b.priority) {
            return b.priority - a.priority; // 优先级大的先出（降序）
        }
        return a.seq - b.seq; // 升序：seq 小的先出（同优先级下先发布的先出）
    });
    private int nextSeq = 1;

    public MessageQueueImpl(int capacity) {
        cap = capacity;
    }

    public boolean subscribe(String topic) {
        if (!sub.containsKey(topic)) { // 没有订阅
            sub.put(topic, true);
            return true;
        }
        return false;
    }

    public boolean publish(String topic, String content, int priority) {
        // 三重验证确保合规：已订阅、队列未满、优先级在 1~9
        if (!sub.containsKey(topic) || maxHeap.size() >= cap || priority < 1 || priority > 9) {
            return false;
        }

        MessageBody mb = new MessageBody();
        mb.topic = topic;
        mb.content = content;
        mb.priority = priority;
        mb.seq = nextSeq;
        maxHeap.add(mb);
        nextSeq++; // 成功入队之后序号自增
        return true;
    }

    public String poll() {
        if (maxHeap.isEmpty()) {
            return null; // 空队列返回 null，避免和合法内容混淆
        }
        MessageBody mb = maxHeap.poll();
        return mb.topic + ":" + mb.content + ":" + mb.priority;
    }

    public List<String> listTopic() {
        Map<String, Integer> count = new HashMap<>();
        for (MessageBody m : maxHeap) {
            int old = count.getOrDefault(m.topic, 0);
            count.put(m.topic, old + 1);
        }

        // HashMap 无序，转到列表里排序
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(count.entrySet());
        entries.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue(); // 条数降序
            }
            return a.getKey().compareTo(b.getKey()); // 名字升序
        });

        List<String> ret = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entries) {
            ret.add(entry.getKey() + "=" + entry.getValue());
        }
        return ret;
    }
}
