import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

// 题面：见同目录 ApplicationUsage.md

// [appName, userName, cpuUsed, memUsed]
public class ApplicationUsage {

    /** 进程信息：对应 C++ tuple<string, string, int, int>，字段依次为应用名、用户名、CPU占用、内存占用 */
    record ProcessRecord(String appName, String userName, int cpu, int mem) {}

    /** 聚合后的应用使用量：对应 C++ tuple<string, int, int>，字段依次为应用名、CPU总占用、内存总占用 */
    record AppUsageRecord(String appName, int cpu, int mem) {}

    // 可以使用 record 字段访问其中的成员，比如 obj.appName() 可访问 obj 中第一个成员（对应 C++ 的 std::get<0>(obj)）
    // 解法：先筛选出指定用户下的进程信息，并按应用名聚合CPU和内存使用量；用 TreeMap（对应 C++ std::map，按键有序）聚合后输出
    public static List<AppUsageRecord> GetUseVec(List<ProcessRecord> processes, List<String> selectedUsers) {
        List<AppUsageRecord> useVec = new ArrayList<>(); // appName, cpu, mem
        Map<String, AppUsageRecord> maps = new TreeMap<>(); // appName -> (appName, cpu, mem)
        Set<String> uset = new HashSet<>(selectedUsers); // 被选中的user names（对应 C++ unordered_set）
        for (ProcessRecord process : processes) {
            if (uset.contains(process.userName())) { // 找到userName分组了,只关心当前user下的东西
                AppUsageRecord found = maps.get(process.appName()); // 得到当前user的第一个app的名字
                if (found != null) { // 同一个userName 中appName 相同的情况，对其进行合并处理
                    // record 不可变，用累加后的新对象覆盖第一次出现时的值（对应 C++ 中修改 tuple 后再覆盖 maps[it->first]）
                    maps.put(process.appName(), new AppUsageRecord(
                            found.appName(),
                            found.cpu() + process.cpu(), // cpuUsed累加
                            found.mem() + process.mem())); // memUsed累加
                } else {
                    maps.put(process.appName(),
                            new AppUsageRecord(process.appName(), process.cpu(), process.mem()));
                }
            }
        }
        // step2. 返回的是user下的app列表
        for (AppUsageRecord it : maps.values()) {
            useVec.add(it);
        }
        return useVec;
    }

    // 解法：聚合后按 sortRules 依次降序排序（靠前的规则优先级高），全部相等时按应用名升序兜底，最后只取前3个应用名
    public static List<String> GetTop3App(List<ProcessRecord> processes, List<String> sortRules, List<String> selectedUsers) {
        Set<String> userSet = new HashSet<>(selectedUsers); // 用集合去重，存放选中的用户
        Map<String, int[]> agg = new HashMap<>(); // app -> {cpu, mem}（对应 C++ unordered_map<string, pair<int,int>>）
        for (ProcessRecord p : processes) {
            if (!userSet.contains(p.userName())) continue; // 仅统计选中用户的进程
            int[] pair = agg.computeIfAbsent(p.appName(), k -> new int[2]);
            pair[0] += p.cpu(); // 累加 CPU 占用（对应 pair.first）
            pair[1] += p.mem(); // 累加内存占用（对应 pair.second）
        }
        List<AppUsageRecord> apps = new ArrayList<>(); // 用加和之后的结果进行后续的操作
        for (Map.Entry<String, int[]> e : agg.entrySet()) {
            apps.add(new AppUsageRecord(e.getKey(), e.getValue()[0], e.getValue()[1]));
        }
        // 排序规则：先按 sortRules 中的顺序，再按应用名升序（lambda 对应 C++ sort 的比较器）
        apps.sort((a, b) -> {
            for (String rule : sortRules) { // 这里妙用，其实是双重排序：sortRules 中的顺序，即先按 cpuUsed 排序，再按 memUsed 排序
                if (rule.equals("cpuUsed") && a.cpu() != b.cpu())
                    return Integer.compare(b.cpu(), a.cpu()); // 大于 --> 降序排列
                if (rule.equals("memUsed") && a.mem() != b.mem())
                    return Integer.compare(b.mem(), a.mem()); // 大于 --> 降序排列
            }
            return a.appName().compareTo(b.appName()); // tie-breaker: 应用名升序（兜底排序放到外部）
        });

        List<String> res = new ArrayList<>();
        int n = Math.min(apps.size(), 3); // 只取前3个应用名
        for (int i = 0; i < n; ++i) {
            res.add(apps.get(i).appName());
        }
        return res;
    }

    static int caseNo = 0; // 用例编号
    static int passed = 0; // 通过的用例数

    // 通用比对：期望与实际都是 List，直接用 equals 比较，打印用 List.toString（record 自带 toString，内容可比对）
    static <T> void check(String label, List<T> expected, List<T> actual) {
        caseNo++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println("case " + caseNo + " (" + label + "): expected = " + expected
                + ", actual = " + actual + ", " + (ok ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        // 题面示例1：单用户，按CPU排序
        List<ProcessRecord> ex1 = List.of(
                new ProcessRecord("微信", "张三", 30, 20),
                new ProcessRecord("QQ", "张三", 20, 10),
                new ProcessRecord("微信", "张三", 10, 30));
        check("示例1 GetTop3App cpuUsed",
                List.of("微信", "QQ"),
                GetTop3App(ex1, List.of("cpuUsed"), List.of("张三")));

        // 题面示例2：单用户，按内存排序
        List<ProcessRecord> ex2 = List.of(
                new ProcessRecord("IDE", "小王", 80, 100),
                new ProcessRecord("浏览器", "小王", 20, 400),
                new ProcessRecord("IDE", "小王", 10, 150),
                new ProcessRecord("音乐", "小王", 30, 300));
        check("示例2 GetTop3App memUsed",
                List.of("浏览器", "音乐", "IDE"),
                GetTop3App(ex2, List.of("memUsed"), List.of("小王")));

        // 题面示例3：多用户，按CPU排序，CPU相同时再按内存排序
        List<ProcessRecord> ex3 = List.of(
                new ProcessRecord("浏览器", "张三", 20, 60),
                new ProcessRecord("浏览器", "李四", 30, 20),
                new ProcessRecord("编译器", "张三", 50, 40),
                new ProcessRecord("终端", "李四", 40, 30),
                new ProcessRecord("音乐", "王五", 100, 100));
        check("示例3 GetTop3App cpuUsed+memUsed 多用户过滤",
                List.of("浏览器", "编译器", "终端"),
                GetTop3App(ex3, List.of("cpuUsed", "memUsed"), List.of("张三", "李四")));

        // solution_verified.cpp 测试 1：按 cpuUsed 排序，选中所有用户
        // appA cpu=300, appB cpu=200, appC cpu=100, appD cpu=50
        List<ProcessRecord> v1 = List.of(
                new ProcessRecord("appA", "u1", 100, 10),
                new ProcessRecord("appA", "u2", 200, 20),
                new ProcessRecord("appB", "u1", 200, 5),
                new ProcessRecord("appC", "u2", 100, 100),
                new ProcessRecord("appD", "u1", 50, 50));
        check("verified test1 cpuUsed 全部用户",
                List.of("appA", "appB", "appC"),
                GetTop3App(v1, List.of("cpuUsed"), List.of("u1", "u2")));

        // solution_verified.cpp 测试 2：按 memUsed 排序
        // appC mem=100, appD mem=50, appA mem=30 -> 顺序 appC > appD > appA
        check("verified test2 memUsed",
                List.of("appC", "appD", "appA"),
                GetTop3App(v1, List.of("memUsed"), List.of("u1", "u2")));

        // solution_verified.cpp 测试 3：用户过滤——只选 u1，未选中用户的进程不计入
        // appA(u1)=100, appB(u1)=200, appD(u1)=50, appC 只有 u2 被过滤掉
        check("verified test3 用户过滤",
                List.of("appB", "appA", "appD"),
                GetTop3App(v1, List.of("cpuUsed"), List.of("u1")));

        // solution_verified.cpp 测试 4：tie-breaker——CPU 相同则按应用名升序
        // appB/appC/appD 的 cpu 都是 100，应用名升序 -> appB, appC, appD
        List<ProcessRecord> v4 = List.of(
                new ProcessRecord("appD", "u1", 100, 1),
                new ProcessRecord("appC", "u1", 100, 2),
                new ProcessRecord("appB", "u1", 100, 3),
                new ProcessRecord("appA", "u1", 50, 999));
        check("verified test4 tie-breaker 应用名升序",
                List.of("appB", "appC", "appD"),
                GetTop3App(v4, List.of("cpuUsed"), List.of("u1")));

        // solution_verified.cpp 测试 5：应用数少于 3，返回全部
        List<ProcessRecord> v5 = List.of(
                new ProcessRecord("onlyApp", "u1", 10, 10));
        check("verified test5 应用数少于3",
                List.of("onlyApp"),
                GetTop3App(v5, List.of("cpuUsed", "memUsed"), List.of("u1")));

        // GetUseVec：TreeMap 按应用名升序输出（对应 C++ std::map 的迭代顺序），示例1 输入
        check("示例1 输入 GetUseVec",
                List.of(new AppUsageRecord("QQ", 20, 10), new AppUsageRecord("微信", 40, 50)),
                GetUseVec(ex1, List.of("张三")));

        // GetUseVec：示例3 输入，TreeMap 按应用名升序输出
        check("示例3 输入 GetUseVec",
                List.of(new AppUsageRecord("浏览器", 50, 80),
                        new AppUsageRecord("终端", 40, 30),
                        new AppUsageRecord("编译器", 50, 40)),
                GetUseVec(ex3, List.of("张三", "李四")));

        System.out.println(passed + "/" + caseNo + " passed");
    }
}

/*
收获点：
1. new HashSet<>(selectedUsers)：将 List 替换为 HashSet，利用其 contains 方法，提高查找效率
   （对应 C++ unordered_set<string> uset(selectedUsers.begin(), selectedUsers.end()) 与 count 函数）
2. C++ 中可以使用 std::get 访问 tuple 中的成员，比如 std::get<0>(obj) 可访问 obj 中第一个成员；
   Java 中对应 record 的字段访问，比如 obj.appName() 可访问 obj 中第一个成员
3. lambda（Comparator）进行复杂数据结构的排序   大于-->降序排列，小于-->升序排列
*/
