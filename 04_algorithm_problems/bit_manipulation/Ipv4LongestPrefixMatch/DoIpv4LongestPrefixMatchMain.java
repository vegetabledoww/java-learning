// DoIpv4LongestPrefixMatch 的自测入口：补齐 DoIpv4LongestPrefixMatch.java 后运行 main，
// 显示 4/4 passed 即通过；未补齐前显示 FAIL 属预期。

public class DoIpv4LongestPrefixMatchMain {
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

        // 示例一：两条 /24 路由都能匹配，返回路由表中先出现的 "192.168.0.1/24"。
        failed += CheckCase(++total, "192.168.0.1/24",
                DoIpv4LongestPrefixMatch.RouterSearch("192.168.0.3",
                        new String[]{"10.166.50.0/23", "192.0.0.0/8", "10.255.255.255/32",
                                "192.168.0.1/24", "127.0.0.0/8", "192.168.0.0/24"}));

        // 示例二：前两条路由都不匹配，返回能匹配任意 IP 的默认路由 "0.0.0.0/0"。
        failed += CheckCase(++total, "0.0.0.0/0",
                DoIpv4LongestPrefixMatch.RouterSearch("8.8.8.8",
                        new String[]{"10.0.0.0/8", "172.16.0.0/12", "0.0.0.0/0"}));

        // 边界一：没有任何路由匹配且没有默认路由，返回 "empty"。
        failed += CheckCase(++total, "empty",
                DoIpv4LongestPrefixMatch.RouterSearch("1.2.3.4",
                        new String[]{"10.0.0.0/8", "192.168.0.0/24"}));

        // 边界二：/32 路由（掩码左移 0 位）按最长前缀胜过 /8 路由。
        failed += CheckCase(++total, "10.255.255.255/32",
                DoIpv4LongestPrefixMatch.RouterSearch("10.255.255.255",
                        new String[]{"10.0.0.0/8", "10.255.255.255/32"}));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
