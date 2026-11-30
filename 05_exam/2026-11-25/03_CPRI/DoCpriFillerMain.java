// DoCpriFiller 的自测入口：补齐 DoCpriFiller 后，运行 main 显示 24/24 passed。
// 未实现时期望 false 的用例（4、9、13、17、22）会侥幸通过，属正常现象，以全绿为准。

public class DoCpriFillerMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 按裁决的五个关键点分组构造用例：初始化/回绕填充/整体失败、0x00 占用、计数格式、空操作。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // ---- 组 1：rate=4（数据区 60 格），环形填充与"失败不留脏数据" ----
        DoCpriFiller sys4 = new DoCpriFiller(4);
        // 初始化后整报文 16*4=64 格全 "00"。
        failed += CheckCase(++total, "0".repeat(128), sys4.QueryData());
        // 从位置 0 填 3 字节，成功。
        failed += CheckCase(++total, true, sys4.FillData(0, "AABBCC"));
        // 控制格计数 "03" + 3 个 "00"，数据区 AABBCC 后全零。
        failed += CheckCase(++total, "03000000AABBCC" + "0".repeat(114), sys4.QueryData());
        // 从 58 填 3 字节需占 58、59、0，位置 0 被占 → 整体放弃。
        failed += CheckCase(++total, false, sys4.FillData(58, "DDEEFF"));
        // 失败后状态不变（无部分写入）。
        failed += CheckCase(++total, "03000000AABBCC" + "0".repeat(114), sys4.QueryData());
        // 擦除位置 1、2 后只剩 1 格，计数回落到 "01"。
        sys4.EraseData(1, 2);
        failed += CheckCase(++total, "01000000AA" + "0".repeat(118), sys4.QueryData());

        // ---- 组 2：rate=2（数据区 30 格），回绕填充/回绕擦除 ----
        DoCpriFiller sys2 = new DoCpriFiller(2);
        // 从 28 填 4 字节：28、29、0、1，跨尾回绕成功。
        failed += CheckCase(++total, true, sys2.FillData(28, "11223344"));
        // 按填充顺序落位：pos28=11 pos29=22 pos0=33 pos1=44。
        failed += CheckCase(++total, "0400" + "3344" + "0".repeat(52) + "1122", sys2.QueryData());
        // pos29 已占用，填充失败。
        failed += CheckCase(++total, false, sys2.FillData(29, "55"));
        // 从 29 擦 2 格：29（存 22）、0（存 33），剩 pos1=44、pos28=11。
        sys2.EraseData(29, 2);
        failed += CheckCase(++total, "0200" + "0044" + "0".repeat(52) + "1100", sys2.QueryData());

        // ---- 组 3：rate=1（数据区 15 格），0x00 也算占用（used 与内容解耦）----
        DoCpriFiller sys1 = new DoCpriFiller(1);
        // 填一个 0x00 字节：内容看不见变化，但格子被占。
        failed += CheckCase(++total, true, sys1.FillData(0, "00"));
        // 计数已是 "01"，数据区表面仍全零。
        failed += CheckCase(++total, "01" + "0".repeat(30), sys1.QueryData());
        // 再填同位置必须失败——若按"非 0 即占用"实现，这里会错判为空闲。
        failed += CheckCase(++total, false, sys1.FillData(0, "AA"));
        // 擦除后计数归零，整串回到全零。
        sys1.EraseData(0, 1);
        failed += CheckCase(++total, "0".repeat(32), sys1.QueryData());

        // ---- 组 4：rate=16（数据区 240 格），计数 240 → "F0" 仍占两位 ----
        DoCpriFiller sys16 = new DoCpriFiller(16);
        failed += CheckCase(++total, true, sys16.FillData(0, "11".repeat(240)));
        // 控制列 "F0" + 15 个 "00"，数据区 240 个 "11"。
        failed += CheckCase(++total, "F0" + "0".repeat(30) + "11".repeat(240), sys16.QueryData());
        // 全满后任何填充都失败。
        failed += CheckCase(++total, false, sys16.FillData(5, "22"));

        // ---- 组 5：rate=3，空操作语义 ----
        DoCpriFiller sys3 = new DoCpriFiller(3);
        // 空 data 是成功的空操作。
        failed += CheckCase(++total, true, sys3.FillData(10, ""));
        // 擦 0 格无副作用。
        sys3.EraseData(0, 0);
        failed += CheckCase(++total, "0".repeat(96), sys3.QueryData());

        // ---- 组 6：rate=2，复杂混合场景（对应 md 的复杂示例）----
        DoCpriFiller sysMix = new DoCpriFiller(2);
        // 中段填 3 字节：AA@14 BB@15 CC@16。
        failed += CheckCase(++total, true, sysMix.FillData(14, "AABBCC"));
        // 从 28 填 3 字节跨尾回绕：DD@28 00@29 EE@0，计数 6。
        failed += CheckCase(++total, true, sysMix.FillData(28, "DD00EE"));
        // pos29 内容虽是 00 但已被占用，必须失败（used 与内容解耦）。
        failed += CheckCase(++total, false, sysMix.FillData(29, "11"));
        // 从 28 回绕擦 3 格：pos28、29、0 清零，计数回落。
        sysMix.EraseData(28, 3);
        // 腾位后从 29 回绕填成功：11@29 22@0 33@1。
        failed += CheckCase(++total, true, sysMix.FillData(29, "112233"));
        // 终态：计数 "06"；pos0=22 pos1=33 pos14=AA pos15=BB pos16=CC pos29=11。
        failed += CheckCase(++total,
                "06002233" + "0".repeat(24) + "AABBCC" + "0".repeat(24) + "11",
                sysMix.QueryData());

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
