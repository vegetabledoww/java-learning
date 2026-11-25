import java.util.Arrays;

// 题面：见同目录 CommunityDelivery.md

public class CommunityDelivery {
    // 解法：贪心判断。顺序扫描 communities：当前配送员装不下（sum + v > maxSum）时
    // 新安排一名配送员（cnt++，新配送员从当前社区开始起算），否则当前社区继续交给该配送员；
    // 扫描结束后 cnt <= num 说明 maxSum 的限制下人手够用。
    public static boolean Check(int maxSum, int num, int[] communities) {
        int cnt = 1; // 当前需要的配送员数量，至少需要 1 名
        int sum = 0; // 当前配送员已经承担的工作量
        for (int v : communities) {
            if (sum + v > maxSum) {
                cnt++;  // 当前配送员装不下，新安排一名配送员
                sum = v; // 新配送员从当前社区开始配送
            } else {
                sum += v; // 当前社区仍然交给当前配送员
            }
        }
        return cnt <= num;
    }

    // 解法：二分答案。left = max(communities)（每人只负责一个社区时的下界），
    // right = 全部物资之和（一人负责整条线路时的上界）；Check(mid) 成立说明限制还可以
    // 进一步缩小（right = mid），否则 left = mid + 1；num 不少于社区数时直接返回最大值。
    public static int Deliver(int num, int[] communities) {
        if (num >= communities.length) {
            return Arrays.stream(communities).max().getAsInt();
        }
        // 将数组 communities 分成 num 组，分组必须是下标连续的，使得每组之和的最大值最小，并返回该值
        int left = Arrays.stream(communities).max().getAsInt();
        int right = 0;
        for (int v : communities) {
            right += v;
        }
        while (left < right) { // 标准的二分算法的写法
            int mid = left + (right - left) / 2;
            if (Check(mid, num, communities)) { // 在 mid 的限制下可以分配成功，表明该限制可以进一步缩小
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
