# 简易消息队列

> 对应实现：MessageQueue.java（自测入口 MessageQueueMain.java，54/54 passed）

设计并实现一个简易的进程内消息队列，支持订阅、发布、消费与统计。

## 概念约定

- 消息按 topic（主题）分类；一条消息由 topic、content（内容）、priority（优先级，1~9，**数值越大越紧急**）确定
- 每条消息有系统自动分配的**发布序号**：从 1 开始全局递增，按**成功**的 publish 调用顺序编号（失败的 publish 不占号）
- 队列最多同时存放 capacity 条**未被消费**的消息

## 接口说明

1. MessageQueue(capacity)

   初始化，队列为空，无任何订阅。

2. subscribe(topic)

   订阅主题；此前未订阅返回 true，重复订阅返回 false。

3. publish(topic, content, priority)

   向 topic 发布一条消息。三道关卡按顺序校验，任一不过返回 false
   且**不产生任何效果**（不占序号、不影响队列）：
   -1. topic 未订阅
   -2. 队列已满（未消费消息数已达 capacity）
   -3. priority 不在 [1, 9]

   全部通过则消息入队，返回 true。

4. poll()

   消费并移除一条消息：取**优先级最高**的；优先级相同时取**发布最早**的。
   返回格式 `"topic:content:priority"`；队列为空返回 `""`。

5. listTopic()

   统计当前**仍有未消费消息**的主题，返回形如 `"topic=条数"` 的列表：
   按**条数降序**，条数相同按**主题名字典序升序**。
   没有未消费消息时返回空列表。

## 输入约束

- `1 <= capacity <= 100`；累计函数调用不超过 1000 次
- topic：仅含小写字母和数字，长度 [1, 20]
- content：仅含小写字母和数字，长度 [1, 100]

## 示例一（基本流程）

输入：

```
MessageQueue(3)
subscribe("news")           // true
publish("news","a1",5)      // true
poll()                      // "news:a1:5"
poll()                      // ""
listTopic()                 // []
```

解释：发一条收一条；收完后队列空、无未消费消息，listTopic 为空列表。

## 示例二（校验与容量）

输入：

```
MessageQueue(2)
publish("x","m1",3)         // false，x 未订阅
subscribe("x")              // true
subscribe("x")              // false，重复订阅
publish("x","m1",3)         // true
publish("x","m2",1)         // true，此时 2/2 已满
publish("x","m3",2)         // false，队列已满
publish("x","m4",9)         // false，已满（优先级合法也进不来）
poll()                      // "x:m1:3"，3 级比 1 级紧急
listTopic()                 // ["x=1"]，只剩 m2
poll()                      // "x:m2:1"
```

解释：publish 的三道关卡（未订阅、已满、优先级越界）逐一演示；
poll 取走 m1 腾出一格，listTopic 显示剩余条数。

## 示例三（排序规则综合）

输入：

```
MessageQueue(10)
subscribe("a")              // true
subscribe("b")              // true
subscribe("c")              // true
publish("c","m1",9)         // true
publish("a","m2",9)         // true
publish("a","m3",1)         // true
publish("b","m4",9)         // true
publish("b","m5",8)         // true
publish("a","m6",0)         // false，优先级 0 非法
listTopic()                 // ["a=2", "b=2", "c=1"]
poll()                      // "c:m1:9"
poll()                      // "a:m2:9"
poll()                      // "b:m4:9"
poll()                      // "b:m5:8"
listTopic()                 // ["a=1"]
poll()                      // "a:m3:1"
poll()                      // ""
```

解释：三条 9 级消息按发布序号依次被取走（同优先级先来先得）；
8 级的 m5 其次；listTopic 里 a、b 条数并列 2 按字典序排前，
c 只 1 条垫底；最后只剩 a 的 1 级消息 m3。

## 函数签名

Java 练习骨架（整块复制到新文件即可开练）：

```java
import java.util.ArrayList;
import java.util.List;

public class MessageQueue {

    public MessageQueue(int capacity) {
        // TODO：初始化，队列为空，无订阅
        //       先想清楚：要记录哪些状态？（容量？订阅了谁？消息们？序号？）
    }

    public boolean subscribe(String topic) {
        // TODO：未订阅返回 true 并登记；重复订阅返回 false
        return false;
    }

    public boolean publish(String topic, String content, int priority) {
        // TODO：三道关卡（未订阅/已满/优先级越界）任一不过返回 false 且无副作用；
        //       通过则消息入队
        return false;
    }

    public String poll() {
        // TODO：取优先级最高、同级最早的未消费消息并移除；
        //       返回 "topic:content:priority"，空队列返回 ""
        return "";
    }

    public List<String> listTopic() {
        // TODO：仍有未消费消息的主题，"topic=条数"，
        //       条数降序、并列按名字字典序升序；无则空列表
        return new ArrayList<>();
    }
}
```

来源：自拟练习题（设计类，语法强化向）
