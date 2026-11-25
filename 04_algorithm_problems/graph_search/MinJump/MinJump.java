import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

// 题面：见同目录 MinJump.md

public class MinJump {
    // 解法：BFS，队列按最少按动次数递增扩展弹簧编号，dist[i] 记录到达弹簧 i
    // 的最少按动次数（-1 表示未访问）。弹出编号 i 时向右弹到 i+jump[i]，
    // 越界即弹出机器，返回 d+1；向左可弹到 0..i-1 任意位置，用 leftmost 记录
    // 左侧已访问的最左编号，只把 (leftmost, i) 内未访问的位置入队，防止重复扫描。
    public static int minJump(int[] jump) {
        int n = jump.length;
        int[] dist = new int[n];
        Arrays.fill(dist, -1); // dist[i]：到达弹簧 i 的最少按动次数，-1 表示未访问
        Queue<Integer> queue = new ArrayDeque<>();
        dist[0] = 0;
        queue.add(0);
        int leftmost = 0; // [0, leftmost] 内的弹簧都已访问过

        while (!queue.isEmpty()) {
            int i = queue.remove(); // 取出队首弹簧，开始扩展
            int d = dist[i];

            // 操作一：向右弹射到 i + jump[i]
            int r = i + jump[i];
            if (r >= n) {
                return d + 1; // 弹出机器
            }
            if (dist[r] == -1) {
                dist[r] = d + 1; // 标记为最少第 d+1 次按动可到达
                queue.add(r);
            }

            // 操作二：向左可弹到 0..i-1 任意位置，
            // 其中 [0, leftmost] 已访问过，只需处理 (leftmost, i) 中的未访问位置。
            for (int k = leftmost + 1; k < i; k++) {
                if (dist[k] == -1) {
                    dist[k] = d + 1; // 到达 k 的最少按动次数 = 到达 i 的最少按动次数 + 1
                    queue.add(k);
                }
            }
            if (i - 1 > leftmost) {
                leftmost = i - 1; // 此时 [0, i-1] 已全部访问
            }
        }
        return -1; // 题目保证有解，不会执行到这里
    }
}
