// DoMiniFileSystem 的自测入口：补齐 DoMiniFileSystem 后，运行 main，显示 78/78 passed 即通过。

import java.util.List;

public class DoMiniFileSystemMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把 listDir 结果格式化成 [a, b, c] 形式，便于与期望值对照。
    private static String Format(List<String> names) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(names.get(i));
        }
        sb.append(']');
        return sb.toString();
    }

    // 单实例连续操作，模拟考试的调用流：创建/重名、相对与绝对切换、
    // 失败切换不动状态、递归删除、删后重建、字典序细节。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;
        DoMiniFileSystem fs = new DoMiniFileSystem();

        // ---- 组 1：根目录创建与命名空间互斥 ----
        // 初始为空。
        failed += CheckCase(++total, "[]", Format(fs.listDir()));
        failed += CheckCase(++total, true, fs.makeDir("b"));
        failed += CheckCase(++total, true, fs.makeDir("a"));
        failed += CheckCase(++total, true, fs.createFile("c"));
        // 文件名撞上已有目录名，必须失败。
        failed += CheckCase(++total, false, fs.createFile("a"));
        // 目录名撞上已有文件名，必须失败。
        failed += CheckCase(++total, false, fs.makeDir("c"));
        // 目录 a、b 在前，文件 c 在后，各自字典序。
        failed += CheckCase(++total, "[a, b, c]", Format(fs.listDir()));

        // ---- 组 2：相对切换与失败不动状态 ----
        // 相对路径 a（当前在根）。
        failed += CheckCase(++total, true, fs.changeDir("a"));
        failed += CheckCase(++total, "[]", Format(fs.listDir()));
        failed += CheckCase(++total, true, fs.makeDir("x"));
        failed += CheckCase(++total, true, fs.createFile("y"));
        failed += CheckCase(++total, "[x, y]", Format(fs.listDir()));
        // b 在根不在 a 下，相对切换应失败。
        failed += CheckCase(++total, false, fs.changeDir("b"));
        // 失败后仍在 a，没被挪走。
        failed += CheckCase(++total, "[x, y]", Format(fs.listDir()));

        // ---- 组 3：绝对路径、空路径、进入文件失败 ----
        failed += CheckCase(++total, true, fs.changeDir("/b"));
        failed += CheckCase(++total, "[]", Format(fs.listDir()));
        // 空路径：不移动，返回 true。
        failed += CheckCase(++total, true, fs.changeDir(""));
        failed += CheckCase(++total, true, fs.createFile("inB"));
        failed += CheckCase(++total, "[inB]", Format(fs.listDir()));
        // 末尾斜杠应被忽略。
        failed += CheckCase(++total, true, fs.changeDir("/a/"));
        failed += CheckCase(++total, "[x, y]", Format(fs.listDir()));
        // 目标是文件，切换失败。
        failed += CheckCase(++total, false, fs.changeDir("/a/y"));
        failed += CheckCase(++total, "[x, y]", Format(fs.listDir()));
        // 多级绝对路径。
        failed += CheckCase(++total, true, fs.changeDir("/a/x"));
        failed += CheckCase(++total, true, fs.createFile("inX"));
        failed += CheckCase(++total, "[inX]", Format(fs.listDir()));
        // 路径中间出现文件（y），整条失败且不动。
        failed += CheckCase(++total, false, fs.changeDir("/a/y/deep"));
        failed += CheckCase(++total, "[inX]", Format(fs.listDir()));

        // ---- 组 4：递归删除与重建 ----
        failed += CheckCase(++total, true, fs.changeDir("/"));
        failed += CheckCase(++total, "[a, b, c]", Format(fs.listDir()));
        // 删 a：a 连同 x、y、inX 整棵消失。
        failed += CheckCase(++total, true, fs.remove("a"));
        failed += CheckCase(++total, false, fs.changeDir("/a"));
        // 子项 x 也随之不存在（证明是递归删，不是只删壳）。
        failed += CheckCase(++total, false, fs.changeDir("/a/x"));
        // 重复删除失败。
        failed += CheckCase(++total, false, fs.remove("a"));
        failed += CheckCase(++total, "[b, c]", Format(fs.listDir()));
        // 名字已释放，可重建。
        failed += CheckCase(++total, true, fs.makeDir("a"));

        // ---- 组 5：字典序是逐字符比，不是数字比 ----
        failed += CheckCase(++total, true, fs.makeDir("m2"));
        failed += CheckCase(++total, true, fs.makeDir("m10"));
        failed += CheckCase(++total, true, fs.makeDir("m1"));
        // 字典序：m1 < m10 < m2。
        failed += CheckCase(++total, "[a, b, m1, m10, m2, c]", Format(fs.listDir()));
        failed += CheckCase(++total, true, fs.remove("c"));
        failed += CheckCase(++total, "[a, b, m1, m10, m2]", Format(fs.listDir()));
        // 删除不存在的名字。
        failed += CheckCase(++total, false, fs.remove("zzz"));
        failed += CheckCase(++total, "[a, b, m1, m10, m2]", Format(fs.listDir()));

        // ---- 组 6：md 示例一（简单：创建、重名、列出）----
        DoMiniFileSystem ex1 = new DoMiniFileSystem();
        failed += CheckCase(++total, true, ex1.makeDir("abc"));
        failed += CheckCase(++total, true, ex1.createFile("xyz"));
        // xyz 已被文件占用，同名目录建不了。
        failed += CheckCase(++total, false, ex1.makeDir("xyz"));
        // 目录 abc 在前，文件 xyz 在后。
        failed += CheckCase(++total, "[abc, xyz]", Format(ex1.listDir()));

        // ---- 组 7：md 示例二（切换全家桶：相对/绝对/空串/尾斜杠/失败不动）----
        DoMiniFileSystem ex2 = new DoMiniFileSystem();
        failed += CheckCase(++total, true, ex2.makeDir("a"));
        failed += CheckCase(++total, true, ex2.makeDir("b"));
        // 相对切换：从根进入 a。
        failed += CheckCase(++total, true, ex2.changeDir("a"));
        failed += CheckCase(++total, true, ex2.makeDir("c"));
        // 绝对切换：从 a 直接跳到 /b。
        failed += CheckCase(++total, true, ex2.changeDir("/b"));
        // b 是空的；c 在 a 下面，不在 b 下面。
        failed += CheckCase(++total, "[]", Format(ex2.listDir()));
        // 相对路径从 b 找 c，找不到，切换失败。
        failed += CheckCase(++total, false, ex2.changeDir("c"));
        // 空路径：不移动，直接成功。
        failed += CheckCase(++total, true, ex2.changeDir(""));
        failed += CheckCase(++total, "[]", Format(ex2.listDir()));
        // 多级绝对路径 + 末尾斜杠。
        failed += CheckCase(++total, true, ex2.changeDir("/a/c/"));
        failed += CheckCase(++total, "[]", Format(ex2.listDir()));
        // "/" 切回根。
        failed += CheckCase(++total, true, ex2.changeDir("/"));
        failed += CheckCase(++total, "[a, b]", Format(ex2.listDir()));

        // ---- 组 8：md 示例三（综合：递归删除与重建）----
        DoMiniFileSystem ex3 = new DoMiniFileSystem();
        failed += CheckCase(++total, true, ex3.makeDir("data"));
        failed += CheckCase(++total, true, ex3.changeDir("data"));
        failed += CheckCase(++total, true, ex3.makeDir("log"));
        // a1 建在 data 下（当前目录是 data），不在 log 里。
        failed += CheckCase(++total, true, ex3.createFile("a1"));
        failed += CheckCase(++total, true, ex3.changeDir("/"));
        failed += CheckCase(++total, "[data]", Format(ex3.listDir()));
        // 多级相对路径进入 log。
        failed += CheckCase(++total, true, ex3.changeDir("data/log"));
        failed += CheckCase(++total, true, ex3.createFile("a2"));
        // log 的直接子项只有文件 a2；a1 在上一级，listDir 不含孙辈。
        failed += CheckCase(++total, "[a2]", Format(ex3.listDir()));
        // 删除 data：整棵 data（含 log、a1、a2）一并消失。
        failed += CheckCase(++total, true, ex3.changeDir("/"));
        failed += CheckCase(++total, true, ex3.remove("data"));
        failed += CheckCase(++total, false, ex3.changeDir("data"));
        failed += CheckCase(++total, "[]", Format(ex3.listDir()));
        // 名字已释放，可以重建。
        failed += CheckCase(++total, true, ex3.makeDir("data"));
        failed += CheckCase(++total, true, ex3.createFile("data2"));
        failed += CheckCase(++total, "[data, data2]", Format(ex3.listDir()));
        failed += CheckCase(++total, false, ex3.remove("nope"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
