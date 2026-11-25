// HouseRobberIII 的自测入口：运行 main，显示 2/2 passed 即通过。

public class HouseRobberIIIMain {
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

        // 示例一：root=[3,2,3,null,3,null,1]，偷 3 + 3 + 1 = 7。
        HouseRobberIII.TreeNode a3 = new HouseRobberIII.TreeNode(3);
        HouseRobberIII.TreeNode a1 = new HouseRobberIII.TreeNode(1);
        HouseRobberIII.TreeNode a2 = new HouseRobberIII.TreeNode(2, null, a3);
        HouseRobberIII.TreeNode aRight = new HouseRobberIII.TreeNode(3, null, a1);
        HouseRobberIII.TreeNode root1 = new HouseRobberIII.TreeNode(3, a2, aRight);
        failed += CheckCase(++total, 7, HouseRobberIII.rob3(root1));

        // 示例二：root=[3,4,5,1,3,null,1]，不偷根节点，偷 4 + 5 = 9。
        HouseRobberIII.TreeNode b1 = new HouseRobberIII.TreeNode(1);
        HouseRobberIII.TreeNode b3 = new HouseRobberIII.TreeNode(3);
        HouseRobberIII.TreeNode bRight1 = new HouseRobberIII.TreeNode(1);
        HouseRobberIII.TreeNode b4 = new HouseRobberIII.TreeNode(4, b1, b3);
        HouseRobberIII.TreeNode b5 = new HouseRobberIII.TreeNode(5, null, bRight1);
        HouseRobberIII.TreeNode root2 = new HouseRobberIII.TreeNode(3, b4, b5);
        failed += CheckCase(++total, 9, HouseRobberIII.rob3(root2));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
