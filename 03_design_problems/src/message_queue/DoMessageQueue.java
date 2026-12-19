// 题面：见同目录 MessageQueue.md
// 手敲练习：把实现填进下面五个方法，验收标准是 DoMessageQueueMain 显示 54/54 passed
// 对答案：看同目录 MessageQueue.java（参考解）

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class DoMessageQueue {
    private final int cap;
    Map<String, Boolean> sub = new HashMap<>();
    private static class messagebody {
        String topic;
        String content;
        int priority;
        int seq;//发布序号：构造时从全局计数器领取编号
    }
    // 堆的出队规则：优先级高的先出；优先级相同时，先发布的先出。
    // 注意 PriorityQueue 是小顶堆：比较器认为谁"小"谁先出，
    // 所以想让优先级大的先出，要反着减（b.priority - a.priority）。
    Queue<messagebody> maxHeap = new PriorityQueue<>((a, b) -> {
        // 第一关键字：优先级，值大的先出（反着减 = 降序）
        if (a.priority != b.priority) {
            return b.priority - a.priority;
        }
        // 第二关键字：发布序号，小的先出（正着减 = 升序，先发布的排前面）
        return a.seq - b.seq;
    });
    private int nextSeq = 1;//全局发布序号，成功的 publish 才领号

    public DoMessageQueue(int capacity) {
        cap = capacity;   //直接给容量赋值
    }

    public boolean subscribe(String topic) {
        if (sub.containsKey(topic)) {            //订阅过
            return false;
        }
        sub.put(topic, true);
        return true;
    }

    public boolean publish(String topic, String content, int priority) {
        // 三道关卡按顺序校验——未订阅、已满、优先级越界 [1,9]；
        // 任一不过返回 false 且无副作用（失败的发布不占发布序号）
        if (!sub.containsKey(topic) || maxHeap.size() == cap || priority > 9 || priority < 1) {
            return false;
        }
        messagebody mb = new messagebody();
        mb.topic = topic;
        mb.content = content;
        mb.priority = priority;
        mb.seq = nextSeq;//从全局计数器领号
        nextSeq++;
        maxHeap.add(mb);//优先队列入队吸收
        return true;
    }

    public String poll() {
        if (maxHeap.isEmpty()) {
            return "";
        }
        messagebody mb = maxHeap.poll();//poll 的返回值就是堆顶元素，取走即移除
        String ans = mb.topic + ":" + mb.content + ":" + mb.priority;
        return ans;
    }

    public List<String> listTopic() {
        //现场统计：遍历堆，每个主题数一遍（堆遍历顺序不保证，但每条消息都在）
        Map<String, Integer> count = new HashMap<>();
        for (messagebody m : maxHeap) {
            int old = count.getOrDefault(m.topic, 0);
            count.put(m.topic, old + 1);
        }

        //HashMap 排不了序 → 条目倒进 List，按条数降序、名字升序两级排
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(count.entrySet());
        entries.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue();//数量大的在前面，小的在后
            }
            return a.getKey().compareTo(b.getKey());
        });

        List<String> ret = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entries) {
            ret.add(entry.getKey() + "=" + entry.getValue());
        }
        return ret;
    }
}
