import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// 题面：见同目录 TimerSystem.md

public class TimerSystem {
    // 一次超时事件：time 为超时时间，timerId 为定时器编号（对应 C++ 的 pair<int, int>）。
    public record TimeoutEvent(int time, int timerId) {
    }

    private int currentTime;         // 当前系统时间
    private final int[] periods;     // 每个定时器的周期
    private final boolean[] active;  // 每个定时器是否启动
    private final int[] nextTimeout; // 每个定时器的下一次超时时间

    // 解法：创建定时器系统，初始时间 0，所有定时器都未启动。
    public TimerSystem(int[] timers) {
        currentTime = 0;
        periods = timers.clone(); // 复制一份，避免外部数组后续被修改影响内部状态。
        active = new boolean[periods.length];
        nextTimeout = new int[periods.length];
    }

    // 解法：启动指定定时器，从当前系统时间重新计时；编号非法时返回 false。
    public boolean TimerStart(int timerId) {
        if (timerId < 0 || timerId >= periods.length) {
            return false;
        }

        active[timerId] = true;                                // 定时器启动
        nextTimeout[timerId] = currentTime + periods[timerId]; // 下一次的超时时间
        return true;
    }

    // 解法：停止指定定时器，停止后不再产生新的超时事件；编号非法时返回 false。
    public boolean TimerStop(int timerId) {
        if (timerId < 0 || timerId >= periods.length) {
            return false;
        }
        active[timerId] = false; // 关闭定时器
        return true;
    }

    // 解法：将系统时间推进到 nowTime，收集所有已启动定时器在此期间的超时事件，
    // 先按时间升序、同一时刻按 ID 升序排序，最后更新系统当前时间。
    public List<TimeoutEvent> RunTimerSystem(int nowTime) {
        List<TimeoutEvent> events = new ArrayList<>();
        for (int timerId = 0; timerId < periods.length; timerId++) {
            if (!active[timerId]) { // 定时器关闭了
                continue;
            }

            while (nextTimeout[timerId] <= nowTime) {
                events.add(new TimeoutEvent(nextTimeout[timerId], timerId));
                nextTimeout[timerId] += periods[timerId];
            }
        }

        // 按先 time 后 timerId 比较，对应 C++ pair 默认“先 first 再 second”的排序规则。
        events.sort(Comparator.comparingInt(TimeoutEvent::time)
                .thenComparingInt(TimeoutEvent::timerId));
        currentTime = nowTime; // 推进系统时间
        return events;
    }

    // 把事件列表格式化成题面输出的 [(3,0), (5,1), ...] 形式，便于与期望值对照。
    private static String Format(List<TimeoutEvent> events) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < events.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append('(').append(events.get(i).time())
                    .append(',').append(events.get(i).timerId()).append(')');
        }
        sb.append(']');
        return sb.toString();
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：0 号每 3 个时间单位超时，1 号每 5 个时间单位超时。
        TimerSystem timerSystem = new TimerSystem(new int[]{3, 5});
        failed += CheckCase(++total, true, timerSystem.TimerStart(0));
        failed += CheckCase(++total, true, timerSystem.TimerStart(1));
        failed += CheckCase(++total, "[(3,0), (5,1), (6,0), (9,0), (10,1)]",
                Format(timerSystem.RunTimerSystem(10)));

        // 示例二：停止 0 号并启动 1 号后，1 号按新的当前时间 3 重新计时。
        TimerSystem stopStart = new TimerSystem(new int[]{2, 4});
        failed += CheckCase(++total, true, stopStart.TimerStart(0));
        failed += CheckCase(++total, "[(2,0)]", Format(stopStart.RunTimerSystem(3)));
        failed += CheckCase(++total, true, stopStart.TimerStop(0));
        failed += CheckCase(++total, true, stopStart.TimerStart(1));
        failed += CheckCase(++total, "[(7,1)]", Format(stopStart.RunTimerSystem(8)));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
