// MacAddressCounter 的自测入口：运行 main，显示 5/5 passed 即通过。

public class MacAddressCounterMain {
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

        // 示例一：一个 '-' 分隔的合法 MAC。
        failed += CheckCase(++total, 1, MacAddressCounter.ParseMacNum("AA-BB-CC-DD-EE-FF"));

        // 示例二：大小写与分隔符不同的等价 MAC 去重后剩 2 个。
        failed += CheckCase(++total, 2,
                MacAddressCounter.ParseMacNum("AA:BB:CC:DD:EE:FF aa-bb-cc-dd-ee-ff 01-23-45-67-89-AB"));

        // 示例三（补充测试）：等价写法只计一次，非法片段不计入。
        failed += CheckCase(++total, 1,
                MacAddressCounter.ParseMacNum("01-23-45-67-89-AA 01:23:45:67:89:AA invalid-MAC"));

        // 边界一：空串，凑不出长度 17 的窗口，返回 0。
        failed += CheckCase(++total, 0, MacAddressCounter.ParseMacNum(""));

        // 边界二：单个 ':' 分隔的合法 MAC，返回 1。
        failed += CheckCase(++total, 1, MacAddressCounter.ParseMacNum("00:11:22:33:44:55"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
