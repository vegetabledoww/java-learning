// RegexMatch 的自测入口：运行 main，显示 2/2 passed 即通过。

public class RegexMatchMain {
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

        // 示例一：模式 "a" 只能匹配一个字符，覆盖不了 "aa"。
        failed += CheckCase(++total, false, RegexMatch.isMatch("aa", "a"));

        // 示例二："c*" 与 "a*" 均可匹配空串，"b" 匹配结尾字符。
        failed += CheckCase(++total, true, RegexMatch.isMatch("aab", "c*a*b"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
