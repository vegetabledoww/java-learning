// DoLongestVowelSubstring 的自测入口：补齐 DoLongestVowelSubstring 后，运行 main 显示 9/9 passed。

public class DoLongestVowelSubstringMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行与 LongestVowelSubstringMain 相同的用例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例：题目原始样例，"uio" 和 "auu" 的瑕疵度都是 0。
        failed += CheckCase(++total, 3,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(0, "asdbuiodevauufgh"));

        // 没有元音，返回 0。
        failed += CheckCase(++total, 0,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(0, "bbb"));

        // 空字符串，返回 0。
        failed += CheckCase(++total, 0,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(0, ""));

        // 单个元音，长度为 1。
        failed += CheckCase(++total, 1,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(0, "a"));

        // 恰好一个非元音，整串 "aba" 瑕疵度为 1。
        failed += CheckCase(++total, 3,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(1, "aba"));

        // 大写元音，整串 "AxxE" 瑕疵度为 2。
        failed += CheckCase(++total, 4,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(2, "AxxE"));

        // 字符串以非元音开头，最长窗口是末尾的 "a"。
        failed += CheckCase(++total, 1,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(0, "bba"));

        // 瑕疵度要求恰好等于 flaw，不是至多；全元音串不满足 flaw = 1。
        failed += CheckCase(++total, 0,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(1, "aeiou"));

        // 窗口需要收缩，最长子串是 "eDa"。
        failed += CheckCase(++total, 3,
                DoLongestVowelSubstring.GetLongestFlawedVowelSubstrLen(1, "aBCeDa"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
