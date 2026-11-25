import java.util.ArrayDeque;
import java.util.Queue;

// 题面：见同目录 RadiationMaze.md

public class RadiationMaze {
    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    // 解法：BFS 按层扩展，time 记录已走的步数，超过 K 则放弃。
    // 起点辐射值超过防护能力时直接返回 false。
    public static boolean canReach(int[][] maze, int n, int k, int protection) {
        if (maze[0][0] > protection) {
            return false;
        }

        boolean[][] visited = new boolean[n][n];
        Queue<int[]> queue = new ArrayDeque<>(); // 元素为 {x, y}
        queue.add(new int[]{0, 0});
        visited[0][0] = true;
        int time = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] position = queue.remove();
                int x = position[0];
                int y = position[1];

                // 到达右下角，此时步数 time 不超过 K
                if (x == n - 1 && y == n - 1) {
                    return true;
                }

                for (int[] direction : DIRECTIONS) {
                    int nx = x + direction[0];
                    int ny = y + direction[1];
                    if (nx >= 0 && nx < n && ny >= 0 && ny < n
                            && !visited[nx][ny] && maze[nx][ny] <= protection) {
                        visited[nx][ny] = true;
                        queue.add(new int[]{nx, ny});
                    }
                }
            }
            time++;
            if (time > k) {
                break;
            }
        }
        return false;
    }

    // 解法：防护能力越大能进入的格子越多，“能否在 K 步内到达”具有单调性，
    // 所以对防护能力二分：先找出辐射值的最小值 low 和最大值 high，
    // 每次取 mid，用 canReach 判断是否可行，逐步收缩到最小可行值。
    public static int minProtectionLevel(int[][] maze, int n, int k) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                low = Math.min(low, maze[i][j]);
                high = Math.max(high, maze[i][j]);
            }
        }

        int result = high;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (canReach(maze, n, k, mid)) {
                result = mid; // 可行，尝试更小的防护能力
                high = mid - 1;
            } else {
                low = mid + 1; // 不可行，提高防护能力
            }
        }
        return result;
    }
}
