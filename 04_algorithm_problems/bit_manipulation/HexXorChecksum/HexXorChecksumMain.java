// HexXorChecksum 的自测入口：运行 main，显示 4/4 passed 即通过。

public class HexXorChecksumMain {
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

        // 示例一："687561776569" 补 4 个 F 分成两组异或，校验和 0D1C9E88。
        failed += CheckCase(++total, "0D1C9E88",
                HexXorChecksum.SimpleCheckSum("687561776569"));

        // 示例二：两组都是 ABCDEF01，异或结果为 00000000。
        failed += CheckCase(++total, "00000000",
                HexXorChecksum.SimpleCheckSum("ABCDEF01abcdef01"));

        // 边界一：单个字符 "f" 补 7 个 F 后成为 0xFFFFFFFF。
        failed += CheckCase(++total, "FFFFFFFF",
                HexXorChecksum.SimpleCheckSum("f"));

        // 边界二：长度恰为 8 时不补字符，小写转大写后原样输出。
        failed += CheckCase(++total, "0F0F0F0F",
                HexXorChecksum.SimpleCheckSum("0f0f0f0f"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
