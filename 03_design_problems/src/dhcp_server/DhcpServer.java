import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// 题面：见同目录 DhcpServer.md

public class DhcpServer {
    // 一条 {MAC, IP} 记录，占用表与回收表共用同一结构（对应 C++ 的 pair<string, string>）。
    private record Lease(String mac, String ip) {
    }

    private final List<Lease> mp = new ArrayList<>();  // 正在使用的表：{MAC, IP}。
    private final List<Lease> jc = new ArrayList<>();  // 已释放且尚未被复用的表：{原 MAC, IP}。
    private final List<String> addressPool = new ArrayList<>(); // 地址池，按最后一段数字升序保存。

    // 解法：构造系统，生成地址池 192.168.0.1～192.168.0.4。
    public DhcpServer() {
        for (int last = 1; last <= 4; last++) {
            addressPool.add("192.168.0." + last);
        }
    }

    // 解法：判断某张表中是否已存在该地址的记录。
    private static boolean HasAddress(List<Lease> table, String ip) {
        for (Lease record : table) {
            if (record.ip().equals(ip)) return true;
        }
        return false;
    }

    // 解法：为设备申请地址，按“使用表 -> 回收表 -> 未使用地址 -> 回收表最小地址”的优先级分配。
    public String Request(String mac) {
        for (Lease record : mp) {
            if (record.mac().equals(mac)) return record.ip();
        }
        // 必须遍历完使用表，才能确定不存在；不能放在首个不匹配元素的 else 中。

        for (Iterator<Lease> it = jc.iterator(); it.hasNext(); ) {
            Lease record = it.next();
            if (record.mac().equals(mac)) {
                String ip = record.ip();
                mp.add(record); // 取回地址，同时恢复占用状态。
                it.remove();
                return ip;
            }
        }

        for (String ip : addressPool) {
            // 既不在使用表也不在回收表，说明该地址从未分配过。
            if (!HasAddress(mp, ip) && !HasAddress(jc, ip)) {
                mp.add(new Lease(mac, ip));
                return ip;
            }
        }

        // 按地址池顺序挑选，不能依赖回收时间顺序。
        for (String ip : addressPool) {
            for (Iterator<Lease> it = jc.iterator(); it.hasNext(); ) {
                Lease record = it.next();
                if (record.ip().equals(ip)) {
                    it.remove(); // 撤销原设备的回收记录，防止原设备以后抢回地址。
                    mp.add(new Lease(mac, ip));
                    return ip;
                }
            }
        }
        return "";
    }

    // 解法：若设备正在使用地址，将其移入回收表并返回 true；否则返回 false。
    public boolean Release(String mac) {
        for (Iterator<Lease> it = mp.iterator(); it.hasNext(); ) {
            Lease record = it.next();
            if (record.mac().equals(mac)) {
                jc.add(record); // 先保存，删除之后原来的记录引用才不会被误用。
                it.remove();
                return true;
            }
        }
        return false;
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例和边界测试，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一：重复请求、重复释放与回收取回。
        DhcpServer first = new DhcpServer();
        failed += CheckCase(++total, false, first.Release("A"));               // release on empty table
        failed += CheckCase(++total, "192.168.0.1", first.Request("A"));       // example 1 first request
        failed += CheckCase(++total, "192.168.0.1", first.Request("A"));       // example 1 repeated request
        failed += CheckCase(++total, true, first.Release("A"));                // example 1 release
        failed += CheckCase(++total, false, first.Release("A"));               // example 1 repeated release
        failed += CheckCase(++total, "192.168.0.1", first.Request("A"));       // example 1 reclaim
        failed += CheckCase(++total, true, first.Release("A"));                // reclaim restores active state
        failed += CheckCase(++total, "192.168.0.1", first.Request("A"));       // second reclaim

        // 示例二：新地址优先于回收地址，地址耗尽后旧设备无法抢回。
        DhcpServer second = new DhcpServer();
        failed += CheckCase(++total, "192.168.0.1", second.Request("A"));      // example 2 independent system
        failed += CheckCase(++total, true, second.Release("A"));               // example 2 release
        failed += CheckCase(++total, "192.168.0.2", second.Request("B"));      // example 2 unused before recycled
        failed += CheckCase(++total, "192.168.0.3", second.Request("C"));      // example 2 next unused
        failed += CheckCase(++total, "192.168.0.3", second.Request("C"));      // find MAC beyond first record
        failed += CheckCase(++total, "192.168.0.4", second.Request("D"));      // example 2 last unused
        failed += CheckCase(++total, "192.168.0.1", second.Request("E"));      // example 2 reuse old address
        failed += CheckCase(++total, "", second.Request("A"));                 // example 2 old owner cannot reclaim
        failed += CheckCase(++total, "", second.Request("F"));                 // exhausted pool
        failed += CheckCase(++total, false, second.Release("F"));              // failed request creates no lease
        failed += CheckCase(++total, false, second.Release("A"));              // old owner cannot release new lease
        failed += CheckCase(++total, "192.168.0.1", second.Request("E"));      // current owner unchanged

        // 先回收较大地址 4，再回收较小地址 2，验证不是按回收顺序分配。
        failed += CheckCase(++total, true, second.Release("D"));               // release larger first
        failed += CheckCase(++total, true, second.Release("B"));               // release smaller second
        failed += CheckCase(++total, "192.168.0.2", second.Request("F"));      // smallest recycled first
        failed += CheckCase(++total, "192.168.0.4", second.Request("B"));      // old owner gets different free address
        failed += CheckCase(++total, "", second.Request("D"));                 // displaced owner blocked
        failed += CheckCase(++total, true, second.Release("F"));               // reused lease can release
        failed += CheckCase(++total, "192.168.0.2", second.Request("F"));      // reused lease can reclaim

        // 自己的旧地址优先级高于“回收表中的最小地址”。
        failed += CheckCase(++total, true, second.Release("E"));               // free smallest
        failed += CheckCase(++total, true, second.Release("C"));               // free personal address
        failed += CheckCase(++total, "192.168.0.3", second.Request("C"));      // own address has priority
        failed += CheckCase(++total, "192.168.0.1", second.Request("G"));      // other device reuses smallest
        failed += CheckCase(++total, "192.168.0.1", first.Request("A"));       // first instance unaffected

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 查表的“不存在”结论必须在完整查找后得出，不能根据第一个元素判断。
2. Request/Release 都在改变状态：返回地址的同时，要更新它属于哪个表。
3. 同一个 IP 不能同时出现在使用表和回收表，也不能同时分配给两个 MAC。
4. 遍历中删除元素要用 Iterator.remove()；删除前先把需要的数据保存下来。
5. 地址池 N 个地址时，本扫描版本 Request 最坏 O(N^2)，Release O(N)，
   总存储 O(N)（按固定长度地址与 MAC 计）。练习采用小池，优先保证清晰易懂。
*/
