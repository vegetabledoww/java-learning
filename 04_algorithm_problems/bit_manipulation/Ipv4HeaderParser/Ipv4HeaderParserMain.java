// Ipv4HeaderParser 的自测入口：运行 main，显示 4/4 passed 即通过。

public class Ipv4HeaderParserMain {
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

        // 示例一：总长度 0x103c = 4156，Flags 001 = 1，目的 IP 192.168.20.184。
        failed += CheckCase(++total, "4156,1,192.168.20.184",
                Ipv4HeaderParser.parseIPHeader("45 00 10 3c 7c 48 20 03 80 06 00 00 c0 a8 01 02 c0 a8 14 b8"));

        // 示例二：总长度 0x003c = 60，Flags 010 = 2，目的 IP 172.16.0.5。
        failed += CheckCase(++total, "60,2,172.16.0.5",
                Ipv4HeaderParser.parseIPHeader("45 00 00 3c 12 34 40 00 40 11 00 00 0a 00 00 01 ac 10 00 05"));

        // 边界一：总长度、Flags、目的 IP 全为 0。
        failed += CheckCase(++total, "0,0,0.0.0.0",
                Ipv4HeaderParser.parseIPHeader("45 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00"));

        // 边界二：总长度 0xffff = 65535，Flags 111 = 7，目的 IP 255.255.255.255。
        failed += CheckCase(++total, "65535,7,255.255.255.255",
                Ipv4HeaderParser.parseIPHeader("45 00 ff ff 00 00 ff 00 00 00 00 00 00 00 00 00 ff ff ff ff"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
