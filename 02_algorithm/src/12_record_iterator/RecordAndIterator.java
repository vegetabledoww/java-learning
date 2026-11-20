import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/*
 * 题面（Java 语言特性专题 · JDK 16+ record 与 Iterator 安全删除）
 *
 * 本课不是算法题，而是补两个语言层空白（来自 03_design_problems 移植代码）：
 *
 * 1. record：一行顶传统类十几行的“纯数据类型”。
 *    - 白送五件套：构造器、访问器、equals、hashCode、toString；
 *    - 天生不可变，是 HashMap/HashSet key 的安全选择；
 *    - compact constructor 做参数校验；
 *    - JDK 21 record pattern 可以直接解构。
 *
 * 2. Iterator：为什么 for-each 循环里直接 remove 会炸
 *    （ConcurrentModificationException），以及两种正确姿势。
 *
 * 验证目标：main 跑完 14/14 passed，且能解释每个 case 背后的机制。
 */
public class RecordAndIterator {

    // 最简单的 record：一行 = 传统类的构造器 + 访问器 + equals + hashCode + toString
    // 03_design_problems 里用它对应 C++ 的 pair / tuple / 小 struct
    record Machine(int remainingCapacity, int machineIndex) { }

    // compact constructor：只写参数校验，赋值语句由编译器自动补全
    record Percent(int value) {
        Percent {
            if (value < 0 || value > 100) {
                throw new IllegalArgumentException("0~100 之间: " + value);
            }
        }
    }

    // 对照组：传统可变类，重写了基于字段的 equals/hashCode（模拟常见写法）
    static class MutablePoint {
        int x;
        MutablePoint(int x) {
            this.x = x;
        }
        void setX(int newX) {
            this.x = newX;
        }
        @Override
        public boolean equals(Object other) {
            return other instanceof MutablePoint point && point.x == x;
        }
        @Override
        public int hashCode() {
            return Integer.hashCode(x);
        }
    }

    public static void main(String[] args) {
        // 场景 1：record 的白送五件套
        Machine a = new Machine(64, 2);
        Machine b = new Machine(64, 2);
        check(1, "Machine[remainingCapacity=64, machineIndex=2]", a.toString());
        check(2, true, a.equals(b));              // 按内容比较，传统类默认按引用
        check(3, a.hashCode(), b.hashCode());     // 内容相同则哈希相同
        check(4, 64, a.remainingCapacity());      // 访问器是方法，不是字段（与 C++ struct 不同）

        // 场景 2：record 当 HashMap key 天然安全（不可变 → 哈希值永不改变）
        Map<Machine, String> owner = new HashMap<>();
        owner.put(a, "机房A");
        check(5, "机房A", owner.get(new Machine(64, 2)));

        // 场景 3：可变类当 key 的经典坑——字段一改，条目“失踪”
        Map<MutablePoint, String> tags = new HashMap<>();
        MutablePoint p = new MutablePoint(1);
        tags.put(p, "A");
        p.setX(99);                               // 哈希值跟着字段变了，但条目还在旧桶里
        check(6, "null", String.valueOf(tags.get(p)));
        check(7, "null", String.valueOf(tags.get(new MutablePoint(1))));

        // 场景 4：record 不可变——“修改”就是换一个新对象，原对象纹丝不动
        Machine upgraded = new Machine(a.remainingCapacity() - 10, a.machineIndex());
        check(8, "Machine[remainingCapacity=54, machineIndex=2]", upgraded.toString());
        check(9, "Machine[remainingCapacity=64, machineIndex=2]", a.toString());

        // 场景 5：compact constructor 的参数校验
        String error = "无异常";
        try {
            new Percent(150);
        } catch (IllegalArgumentException e) {
            error = e.getMessage();
        }
        check(10, "0~100 之间: 150", error);

        // 场景 6：JDK 21 record pattern——直接解构出字段，不用手动调访问器
        Object obj = new Machine(32, 1);
        if (obj instanceof Machine(int cap, int idx)) {
            check(11, "cap=32, idx=1", "cap=" + cap + ", idx=" + idx);
        } else {
            check(11, "cap=32, idx=1", "没有命中 record pattern");
        }

        // 场景 7：for-each 里直接 remove → ConcurrentModificationException
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        String crash = "无异常";
        try {
            for (int number : numbers) {
                if (number % 2 == 1) {
                    // 陷阱之一：remove(Integer.valueOf(number)) 按“对象”删，
                    // 写成 remove(number) 会变成按“下标”删，语义完全不同
                    numbers.remove(Integer.valueOf(number));
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            crash = "ConcurrentModificationException";
        }
        check(12, "ConcurrentModificationException", crash);

        // 正确姿势 1：Iterator.remove——唯一一边遍历一边删的“官方通道”
        List<Integer> numbers2 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        Iterator<Integer> it = numbers2.iterator();
        while (it.hasNext()) {
            int number = it.next();
            if (number % 2 == 1) {
                it.remove();
            }
        }
        check(13, "[2, 4]", numbers2.toString());

        // 正确姿势 2：removeIf 一行式（内部就是 Iterator.remove）
        List<Integer> numbers3 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        numbers3.removeIf(number -> number % 2 == 1);
        check(14, "[2, 4]", numbers3.toString());

        System.out.println(passed + "/" + total + " passed");
    }

    private static int passed = 0;
    private static int total = 0;

    private static void check(int caseNo, Object expected, Object actual) {
        total++;
        boolean ok = Objects.equals(expected, actual);
        if (ok) {
            passed++;
        }
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (ok ? "PASS" : "FAIL"));
    }
}
