import java.util.HashMap;
import java.util.Map;

// 题面：见同目录 HouseRobberIII.md

public class HouseRobberIII {
    // 解法：树形 DP（后序遍历）。f 记录选中当前节点的最大金额，g 记录不选当前节点的最大金额：
    // f[node] = node.val + g[left] + g[right]（选了当前节点，孩子只能不选）；
    // g[node] = max(f[left], g[left]) + max(f[right], g[right])（孩子可选可不选）。
    // 答案为 max(f[root], g[root])。
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
            this(0);
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    private static final Map<TreeNode, Integer> f = new HashMap<>();
    private static final Map<TreeNode, Integer> g = new HashMap<>();

    public static int rob3(TreeNode root) {
        f.clear();
        g.clear();
        dfs(root);
        return Math.max(f.getOrDefault(root, 0), g.getOrDefault(root, 0));
    }

    // 后序遍历：先处理左右子树，再合并出当前节点的 f/g。
    private static void dfs(TreeNode node) {
        if (node == null) return;
        dfs(node.left);
        dfs(node.right);
        f.put(node, node.val + g.getOrDefault(node.left, 0) + g.getOrDefault(node.right, 0)); // 选中当前层
        g.put(node, Math.max(f.getOrDefault(node.left, 0), g.getOrDefault(node.left, 0))
                + Math.max(f.getOrDefault(node.right, 0), g.getOrDefault(node.right, 0))); // 未选中当前层
    }
}
