import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 题面：见同目录 CodeStatsSystem.md

public class CodeStatsSystem {
    // 初始化参数中的一项：产品编号及其仓库编号列表（对应 C++ 的 pair<int, vector<int>>）。
    public record ProductRepos(int productId, List<Integer> repoIds) {
    }

    // 汇总排序时的一条记录：total 为语言总行数（可能超过 int），languageId 为语言编号。
    private record LanguageTotal(long total, int languageId) {
    }

    private List<Integer> repo;              // 全部仓库编号；产品 0 的仓库列表就是这份全局列表。
    private List<int[]> repoCodeLines;       // 每行：{仓库编号, 语言编号, 代码量}。
    private Map<Integer, List<Integer>> mp;  // 产品编号 -> 仓库列表；0 对应全部仓库。

    // 解法：初始化系统，清空旧数据，所有代码量从 0 开始。
    public CodeStatsSystem(List<ProductRepos> products) {
        // 重新初始化时必须清空上一轮数据（Java 用新建对象表达 C++ 的重复初始化，状态完全等价）。
        repo = new ArrayList<>();
        repoCodeLines = new ArrayList<>();
        mp = new HashMap<>();
        for (ProductRepos product : products) {
            repo.addAll(product.repoIds());
            mp.put(product.productId(), new ArrayList<>(product.repoIds()));
        }
        mp.put(0, repo);
    }

    // 解法：在记录表中查找 (仓库编号, 语言编号)；没找到返回 0，找到则返回下标加 1。
    private static int exist(List<int[]> v, int a, int b) {
        for (int i = 0; i < v.size(); i++) {
            if (v.get(i)[0] == a && v.get(i)[1] == b) {
                return i + 1;
            }
        }
        return 0; // 保留原约定：0 表示没找到，找到则返回下标加 1。
    }

    // 解法：将指定仓库、指定语言的代码量加上 codeline，返回修改后的代码量。
    public int ChangeCodelines(int repoId, int languageId, int codeline) {
        int flag = exist(repoCodeLines, repoId, languageId);
        if (flag != 0) {
            repoCodeLines.get(flag - 1)[2] += codeline;
            return repoCodeLines.get(flag - 1)[2];
        }
        // 空表也会走到这里，不需要再单独写 empty 分支。
        repoCodeLines.add(new int[]{repoId, languageId, codeline});
        return codeline;
    }

    // 比较方法：先按总行数降序，总量相同再按语言编号升序。
    private static int CompareLanguage(LanguageTotal a, LanguageTotal b) {
        if (a.total != b.total) return Long.compare(b.total, a.total);
        return Integer.compare(a.languageId, b.languageId);
    }

    // 解法：汇总该产品所有仓库中各语言的代码量，只返回总量大于 0 的语言编号，
    // 按总量降序、总量相同时按语言编号升序排列；productId=0 表示全部仓库。
    public List<Integer> StatLanguage(int productId) {
        List<Integer> repoId = mp.get(productId);
        if (repoId == null) return new ArrayList<>();

        long[] languageIdLines = new long[7]; // 0 号位置不使用；汇总可能超过 int。
        for (int ele : repoId) {
            for (int[] record : repoCodeLines) {
                if (record[0] == ele) {
                    languageIdLines[record[1]] += record[2];
                }
            }
        }

        List<LanguageTotal> noZero = new ArrayList<>(); // total：总行数，languageId：语言编号。
        for (int languageId = 1; languageId <= 6; languageId++) {
            if (languageIdLines[languageId] > 0) {
                noZero.add(new LanguageTotal(languageIdLines[languageId], languageId));
            }
        }
        noZero.sort(CodeStatsSystem::CompareLanguage);

        List<Integer> res = new ArrayList<>();
        for (LanguageTotal value : noZero) res.add(value.languageId());
        return res;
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

        // 示例一：单产品单仓库的增减与统计。
        CodeStatsSystem example1 = new CodeStatsSystem(
                List.of(new ProductRepos(10, List.of(102, 101))));
        failed += CheckCase(++total, List.of(), example1.StatLanguage(0));            // initially empty
        failed += CheckCase(++total, 100, example1.ChangeCodelines(102, 2, 100));     // add
        failed += CheckCase(++total, List.of(2), example1.StatLanguage(0));           // language appears
        failed += CheckCase(++total, 0, example1.ChangeCodelines(102, 2, -100));      // subtract
        failed += CheckCase(++total, List.of(), example1.StatLanguage(0));            // zero excluded

        // 示例二：多产品隔离、同量排序、全局排名与空产品。
        CodeStatsSystem example2 = new CodeStatsSystem(List.of(
                new ProductRepos(10, List.of(101, 102)),
                new ProductRepos(20, List.of(201)),
                new ProductRepos(30, List.of())));
        failed += CheckCase(++total, 100, example2.ChangeCodelines(101, 2, 100));     // first repo
        failed += CheckCase(++total, 50, example2.ChangeCodelines(102, 2, 50));       // second repo
        failed += CheckCase(++total, 150, example2.ChangeCodelines(101, 1, 150));     // another language
        failed += CheckCase(++total, 200, example2.ChangeCodelines(201, 3, 200));     // another product
        failed += CheckCase(++total, List.of(1, 2), example2.StatLanguage(10));       // product tie
        failed += CheckCase(++total, List.of(3), example2.StatLanguage(20));          // isolated product
        failed += CheckCase(++total, List.of(3, 1, 2), example2.StatLanguage(0));     // global ranking
        failed += CheckCase(++total, List.of(), example2.StatLanguage(30));           // empty product
        failed += CheckCase(++total, List.of(), example2.StatLanguage(99));           // unknown product
        failed += CheckCase(++total, List.of(3, 1, 2), example2.StatLanguage(0));     // query preserves data
        failed += CheckCase(++total, 250, example2.ChangeCodelines(102, 2, 200));     // same record grows
        failed += CheckCase(++total, List.of(2, 3, 1), example2.StatLanguage(0));     // rank changes after add
        failed += CheckCase(++total, 0, example2.ChangeCodelines(101, 1, -150));      // subtract to zero
        failed += CheckCase(++total, List.of(2), example2.StatLanguage(10));          // zero disappears
        failed += CheckCase(++total, 0, example2.ChangeCodelines(201, 6, 0));         // zero delta new record
        failed += CheckCase(++total, List.of(3), example2.StatLanguage(20));          // zero record excluded
        failed += CheckCase(++total, 200, example2.ChangeCodelines(201, 6, 200));     // language 6 enabled
        failed += CheckCase(++total, List.of(3, 6), example2.StatLanguage(20));       // language boundary tie

        // 重新初始化：清空全部旧数据；跨仓库汇总可能超过 int。
        CodeStatsSystem reset1 = new CodeStatsSystem(List.of(
                new ProductRepos(10, List.of(101, 102)),
                new ProductRepos(20, List.of(201))));
        failed += CheckCase(++total, List.of(), reset1.StatLanguage(0));              // reset all old amounts
        failed += CheckCase(++total, 2000000000, reset1.ChangeCodelines(101, 1, 2000000000)); // large repo 1
        failed += CheckCase(++total, 2000000000, reset1.ChangeCodelines(102, 1, 2000000000)); // large repo 2
        failed += CheckCase(++total, 2100000000, reset1.ChangeCodelines(201, 2, 2100000000)); // competing language
        // 语言 1 合计 40 亿，必须排在 21 亿的语言 2 之前。
        failed += CheckCase(++total, List.of(1, 2), reset1.StatLanguage(0));          // sum exceeds int

        // 再次重新初始化：旧产品不再出现；最后允许空产品列表。
        CodeStatsSystem reset2 = new CodeStatsSystem(
                List.of(new ProductRepos(40, List.of(401))));
        failed += CheckCase(++total, List.of(), reset2.StatLanguage(10));             // reset removes old product
        failed += CheckCase(++total, List.of(), reset2.StatLanguage(0));              // new system empty
        failed += CheckCase(++total, 10, reset2.ChangeCodelines(401, 4, 10));         // new repo update
        failed += CheckCase(++total, List.of(4), reset2.StatLanguage(0));             // only new repo counted
        CodeStatsSystem empty = new CodeStatsSystem(List.of());
        failed += CheckCase(++total, List.of(), empty.StatLanguage(0));               // no products

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 先维护每个“仓库+语言”的当前行数，再按产品查询、汇总、筛零、排序。
2. 产品已存入 HashMap，用 get 直接查，不必再遍历整个 map。
3. 保留原来的二维记录表和 exist；具名比较方法表达两级排序，无需内联 lambda。
4. 单仓库数值合法，不代表跨仓库汇总仍能放进 int；排序键也要使用 long。
5. 设已有记录 M 条，查询产品含 R 个仓库，语言数 L=6：
   修改 O(M)，查询平均 O(R*M + L*log L)，查询额外空间 O(L)。
   总存储为 O(P+R_all+M)，P 为产品数、R_all 为全部仓库数。
   没有给出大规模性能约束，主版本采用易读的扫描方式。
*/
