import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// 题面：见同目录 ArpSystem.md
// 注：方法名 Update/Forward 沿用 C++ solution.cpp（题面原文为小写 update/forward）

public class ArpSystem {
    int time;          // 新加的时间，用来删除最久未使用的那个表单
    int arpcap;        // 表单中的最大数量
    int cachedpktcap;  // 缓存ip中缓存最大数量
    int peripcap;      // 单个ip的缓存最大数量

    Map<Integer, String> arpTable = new TreeMap<>();      // 每个ip对应的mac表（C++ std::map → TreeMap，按键有序）
    Map<Integer, Integer> ipTime = new TreeMap<>();       // 每个ip出现时对应的时间表
    Map<Integer, List<Integer>> ipCache = new TreeMap<>(); // 每个ip对应的pktId，可能不止一个，因此用List

    // 初始化函数：把容量参数赋值给成员变量，便于后面方法的调用
    public ArpSystem(int arpCap, int cachedPktCap, int perIpCap) {
        time = 0;
        arpcap = arpCap;           // 表项最大数量
        cachedpktcap = cachedPktCap; // 设备最多缓存报文数
        peripcap = perIpCap;       // 每个ip最多缓存的报文数
    }

    // 解法：配置一条 ip -> macAddr 的 ARP 表项。已存在则覆盖并更新时间；表满则先淘汰最久未命中的表项；
    //       新增后如果该 ip 有缓存报文，按升序补发（返回）并清空缓存。
    public List<Integer> Update(int ip, String macAddr) {
        ++time;
        List<Integer> res = new ArrayList<>();
        if (arpTable.containsKey(ip)) { // 这个ip值存在
            arpTable.put(ip, macAddr);  // 更新该ip值
            ipTime.put(ip, time);       // 更新时间
            return res;                 // 返回空数组
        }
        // 表项满了
        if (arpTable.size() >= arpcap) {
            int earlyIp = 0;
            int minTime = Integer.MAX_VALUE;
            // 寻找最小时间项（TreeMap 按键升序遍历，与 C++ std::map 迭代顺序一致）
            for (Map.Entry<Integer, Integer> kv : ipTime.entrySet()) {
                if (kv.getValue() < minTime) {
                    earlyIp = kv.getKey();
                    minTime = kv.getValue();
                }
            }
            // 三个表都要删除，然后删除这个ip表单
            arpTable.remove(earlyIp);
            // 删除其对应的时间
            ipTime.remove(earlyIp);
            // 可能需要清理对应的缓存
            if (ipCache.containsKey(earlyIp)) {
                ipCache.remove(earlyIp);
            }
        }
        // 表单未满，则直接新增
        arpTable.put(ip, macAddr);
        ipTime.put(ip, time);
        return reIpcache(ip);
    }

    // 解法：ipCache 中已配置此 ip 的表项，则按照升序返回该值，并在缓存中删除该表项；否则返回空列表
    public List<Integer> reIpcache(int ip) {
        List<Integer> res = new ArrayList<>();
        if (ipCache.containsKey(ip)) {
            res = ipCache.get(ip);
            Collections.sort(res);
            ipCache.remove(ip);
        }
        return res;
    }

    // 解法：在 ARP 表中查询此 ip 对应的 macAddr 进行模拟转发。命中则更新时间戳并返回 macAddr；
    //       未命中则尝试缓存 pktId（先检查设备总缓存上限，再检查单 ip 缓存上限），缓存成败都返回 ""。
    public String Forward(int ip, int pktId) {
        ++time;
        // 通过ip值判断是否在缓存之中
        if (arpTable.containsKey(ip)) {
            ipTime.put(ip, time);    // 更新时间戳
            return arpTable.get(ip); // 直接返回此ip对应的mac地址
        }
        // 未返回证明当前ip并不在arp表中
        // 检查是否超过总缓存限制
        int totalCached = 0;
        for (List<Integer> cached : ipCache.values()) {
            totalCached += cached.size(); // 全部缓存的size()相加
        }

        if (totalCached >= cachedpktcap) {
            return "";
        }

        // 检查单IP缓存限制（computeIfAbsent 对应 C++ 的 operator[]：不存在时会插入空 List）
        if (ipCache.computeIfAbsent(ip, k -> new ArrayList<>()).size() >= peripcap) {
            return "";
        }

        // 未返回说明未超过总缓存限制，也未超过单ip缓存限制,则缓存成功
        // 此时，向ip缓存中添加pktId,以备arp表中有了此ip缓存之后可以直接输出pktId序列
        ipCache.get(ip).add(pktId);
        return "";
    }

    static int caseNo = 0; // 用例编号
    static int passed = 0; // 通过的用例数

    // 字符串结果比对（Forward 的返回值）
    static void checkStr(String label, String expected, String actual) {
        caseNo++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println("case " + caseNo + " (" + label + "): expected = " + expected
                + ", actual = " + actual + ", " + (ok ? "PASS" : "FAIL"));
    }

    // int 数组结果比对（Update / reIpcache 的返回值）
    static void checkInts(String label, int[] expected, List<Integer> actual) {
        caseNo++;
        int[] actualArr = actual.stream().mapToInt(Integer::intValue).toArray();
        boolean ok = Arrays.equals(expected, actualArr);
        if (ok) passed++;
        System.out.println("case " + caseNo + " (" + label + "): expected = " + Arrays.toString(expected)
                + ", actual = " + Arrays.toString(actualArr) + ", " + (ok ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        // 题面示例一：缓存报文并在配置 ARP 后补发，ArpSys(3, 5, 3)
        ArpSystem ex1 = new ArpSystem(3, 5, 3);
        checkStr("示例一 forward(10,30)", "", ex1.Forward(10, 30));
        checkStr("示例一 forward(10,12)", "", ex1.Forward(10, 12));
        checkInts("示例一 update(10,AA-AA...)", new int[]{12, 30}, ex1.Update(10, "AA-AA-AA-AA-AA-AA"));
        checkStr("示例一 forward(10,99)", "AA-AA-AA-AA-AA-AA", ex1.Forward(10, 99));

        // 题面示例二：同一个 IP 的缓存容量限制，ArpSys(3, 5, 2)
        ArpSystem ex2 = new ArpSystem(3, 5, 2);
        checkStr("示例二 forward(1,5)", "", ex2.Forward(1, 5));
        checkStr("示例二 forward(1,7)", "", ex2.Forward(1, 7));
        checkStr("示例二 forward(1,9) perIpCap已满", "", ex2.Forward(1, 9));
        checkInts("示例二 update(1,11-11...)", new int[]{5, 7}, ex2.Update(1, "11-11-11-11-11-11"));

        // 题面示例三：设备的缓存总容量限制，ArpSys(3, 2, 2)
        ArpSystem ex3 = new ArpSystem(3, 2, 2);
        checkStr("示例三 forward(1,11)", "", ex3.Forward(1, 11));
        checkStr("示例三 forward(2,22)", "", ex3.Forward(2, 22));
        checkStr("示例三 forward(3,33) cachedPktCap已满", "", ex3.Forward(3, 33));
        checkInts("示例三 update(3,33-33...)", new int[]{}, ex3.Update(3, "33-33-33-33-33-33"));
        checkInts("示例三 update(1,11-11...)", new int[]{11}, ex3.Update(1, "11-11-11-11-11-11"));
        checkInts("示例三 update(2,22-22...)", new int[]{22}, ex3.Update(2, "22-22-22-22-22-22"));

        // 题面示例四：ARP 表满时淘汰最久未命中的表项，ArpSys(2, 5, 3)
        ArpSystem ex4 = new ArpSystem(2, 5, 3);
        checkInts("示例四 update(1,AA-01)", new int[]{}, ex4.Update(1, "AA-AA-AA-AA-AA-01"));
        checkInts("示例四 update(2,AA-02)", new int[]{}, ex4.Update(2, "AA-AA-AA-AA-AA-02"));
        checkStr("示例四 forward(1,100)", "AA-AA-AA-AA-AA-01", ex4.Forward(1, 100));
        checkInts("示例四 update(3,AA-03) 淘汰ip=2", new int[]{}, ex4.Update(3, "AA-AA-AA-AA-AA-03"));
        checkStr("示例四 forward(2,200) ip=2已被淘汰改为缓存", "", ex4.Forward(2, 200));
        checkInts("示例四 update(2,BB-02) 补发200", new int[]{200}, ex4.Update(2, "BB-BB-BB-BB-BB-02"));

        // solution.cpp main 的调用序列，ArpSys(3, 3, 2)（期望值来自逐行推演的语义）
        ArpSystem s = new ArpSystem(3, 3, 2);
        checkInts("main序列 Update(123,AB-AB...)", new int[]{}, s.Update(123, "AB-AB-AB-AB-AB-AB"));
        checkStr("main序列 Forward(456,23) 缓存23", "", s.Forward(456, 23));
        checkStr("main序列 Forward(456,0) 缓存0", "", s.Forward(456, 0));
        checkStr("main序列 Forward(456,8) perIpCap=2已满", "", s.Forward(456, 8));
        checkInts("main序列 Update(456,BA-BA...) 补发升序", new int[]{0, 23}, s.Update(456, "BA-BA-BA-BA-BA-BA"));
        checkInts("main序列 Update(456,CD-EF...) 覆盖旧值", new int[]{}, s.Update(456, "CD-EF-AB-AA-AB-AB"));
        checkStr("main序列 Forward(123,5)", "AB-AB-AB-AB-AB-AB", s.Forward(123, 5));

        System.out.println(passed + "/" + caseNo + " passed");
    }
}

/* 收获点：
1. 设计题写法：先定义好数据结构，一般套路是把数据结构定义为成员变量，初始化（构造器）时将参数赋值给成员变量，便于后面方法的调用；
2. time 变量的引入：因为有最久未使用的限制，所以引入 ipTime（TreeMap）数据结构，实时更新 ip 调用时间；
3. 根据题目描述，一条一条的写逻辑，建议先把思路（骨架）写出，然后再丰富细节
*/
