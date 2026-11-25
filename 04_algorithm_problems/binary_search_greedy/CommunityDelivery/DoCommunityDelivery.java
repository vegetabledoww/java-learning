// 题面：见同目录 CommunityDelivery.md

public class DoCommunityDelivery {
    // 解法提示：贪心判断——顺序扫描 communities，当前配送员装不下（sum + v > maxSum）
    // 就新安排一名并从当前社区重新起算，最后看需要的人数是否不超过 num。
    public static boolean Check(int maxSum, int num, int[] communities) {
        return false;
    }

    // 解法提示：二分答案——num 不少于社区数时直接返回 communities 中的最大值；
    // 否则在 [max(communities), sum(communities)] 里二分出最小可行的最大工作量，用 Check 判定可行性。
    public static int Deliver(int num, int[] communities) {
        return -1;
    }
}
