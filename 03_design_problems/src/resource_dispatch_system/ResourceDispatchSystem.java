import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

// 题面：见同目录 ResourceDispatchSystem.md

public class ResourceDispatchSystem {

    /** 机器状态：对应 C++ pair<int, int>，first 是剩余容量，second 是机器下标 */
    record Machine(int remainingCapacity, int machineIndex) {}

    // 解法：用 TreeSet + 自定义比较器维护“剩余容量升序、容量相同下标升序”的机器集合（对应 C++ set<pair<int,int>>）；
    //       每个请求用 ceiling(new Machine(request, -1)) 一次找到容量最小且足够的机器（ceiling 即 lower_bound），
    //       分配成功先删除旧状态再插入扣除后的新状态，失败则集合完全不变。
    public static List<Integer> DispatchRequests(List<Integer> capacities, List<Integer> requests) {
        // 比较器：先按剩余容量排序，容量相同再按下标排序，
        // 正好对应“最小足够容量优先，下标小者优先”。
        TreeSet<Machine> machines = new TreeSet<>((a, b) -> {
            if (a.remainingCapacity() != b.remainingCapacity()) {
                return Integer.compare(a.remainingCapacity(), b.remainingCapacity());
            }
            return Integer.compare(a.machineIndex(), b.machineIndex());
        });
        for (int i = 0; i < capacities.size(); ++i) {
            machines.add(new Machine(capacities.get(i), i));
        }

        List<Integer> result = new ArrayList<>();

        for (int request : requests) {
            // -1 小于任何合法机器下标，因此会找到容量至少为 request
            // 的第一台机器；如果容量相同，就是其中下标最小的一台。
            Machine position = machines.ceiling(new Machine(request, -1));
            if (position == null) {
                result.add(-1);
                continue; // 分配失败，集合中的机器状态完全不变。
            }

            int remainingCapacity = position.remainingCapacity();
            int machineIndex = position.machineIndex();

            // TreeSet 元素是排序依据，不能原地修改。先删除旧状态，
            // 再扣除本次请求，把机器的新状态重新放回有序集合。
            machines.remove(position);
            remainingCapacity -= request;
            machines.add(new Machine(remainingCapacity, machineIndex));
            result.add(machineIndex);
        }

        return result;
    }

    static int caseNo = 0; // 用例编号
    static int passed = 0; // 通过的用例数

    // 通用比对：List<Integer> 直接 equals，打印用 List.toString，内容可比对
    static void check(String label, List<Integer> expected, List<Integer> actual) {
        caseNo++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println("case " + caseNo + " (" + label + "): expected = " + expected
                + ", actual = " + actual + ", " + (ok ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        // 以下用例与 C++ solution.cpp main 中 CheckResult 的用例一一对应
        check("原始样例与容量并列",
                List.of(2, 2, 3, -1),
                DispatchRequests(List.of(32, 256, 192, 64), List.of(128, 64, 64, 512)));

        check("重复选择当前最小足够容量",
                List.of(0, 0, 1),
                DispatchRequests(List.of(100, 100, 150), List.of(60, 30, 80)));

        check("失败请求不改变机器状态",
                List.of(-1, 0, 1),
                DispatchRequests(List.of(50, 80), List.of(100, 50, 30)));

        check("容量不必是32的倍数",
                List.of(0, 1, -1),
                DispatchRequests(List.of(7, 10), List.of(6, 3, 8)));

        check("没有机器",
                List.of(-1, -1),
                DispatchRequests(List.of(), List.of(1, 2)));

        check("没有请求",
                List.of(),
                DispatchRequests(List.of(10), List.of()));

        System.out.println(passed + "/" + caseNo + " passed");
    }
}

/*
收获点：
1. TreeSet + 自定义比较器可以直接维护“第一关键字容量、第二关键字下标”的顺序（对应 C++ 的 set<pair<int, int>>）。
2. TreeSet.ceiling(new Machine(request, -1)) 等价于 C++ 的 lower_bound({request, -1})，
   能一次找到容量最小且足够的机器，并自动处理并列。
3. TreeSet 中的值决定排序位置，状态变化时要先删除旧值，再插入新值。
4. 设机器数为 N、请求数为 M：总时间复杂度为 O((N+M)logN)，
   额外空间复杂度为 O(N)。
*/
