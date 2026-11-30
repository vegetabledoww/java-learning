// VersionOrder 的自测入口：运行 main，显示 6/6 passed 即通过。

import java.util.List;

public class VersionOrderMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把结果列表格式化成 ["release.21", "release.23"] 形式，便于与期望值对照。
    private static String Format(List<String> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append('"').append(list.get(i)).append('"');
        }
        sb.append(']');
        return sb.toString();
    }

    // 运行题面样例与边界用例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 用例 1：题面样例。24 号 2 个补丁排最前，21/23 各 1 个按版本号升序，09 无补丁垫底。
        failed += CheckCase(++total,
                "[\"release.24\", \"release.21\", \"release.23\", \"release.09\"]",
                Format(VersionOrder.sortVersion(new String[]{"release.21", "release.23",
                        "patch.21.01", "patch.23.02", "patch.24.05", "release.24", "release.09",
                        "patch.24.06"})));

        // 用例 2：补丁个数成为主序——10 号有 2 个补丁排最前，20/30 无补丁按版本号升序。
        failed += CheckCase(++total,
                "[\"release.10\", \"release.20\", \"release.30\"]",
                Format(VersionOrder.sortVersion(new String[]{"release.10", "release.20",
                        "patch.10.01", "patch.10.02", "release.30"})));

        // 用例 3：99 号只有补丁没有正式版本，不出现在结果中。
        failed += CheckCase(++total,
                "[\"release.01\"]",
                Format(VersionOrder.sortVersion(new String[]{"release.01", "patch.99.01"})));

        // 用例 4：空输入，返回空列表。
        failed += CheckCase(++total, "[]",
                Format(VersionOrder.sortVersion(new String[]{})));

        // 用例 5：全部无补丁，退化为大版本号升序（两位数字，字典序即数值序）。
        failed += CheckCase(++total,
                "[\"release.01\", \"release.02\"]",
                Format(VersionOrder.sortVersion(new String[]{"release.02", "release.01"})));

        // 用例 6：补丁数 3/2/1 各不相同，降序打乱版本号自然顺序。
        failed += CheckCase(++total,
                "[\"release.11\", \"release.13\", \"release.12\"]",
                Format(VersionOrder.sortVersion(new String[]{"release.11", "release.12", "release.13",
                        "patch.13.01", "patch.13.02", "patch.12.01",
                        "patch.11.01", "patch.11.02", "patch.11.03"})));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
