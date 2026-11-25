import java.util.ArrayList;
import java.util.List;

// 题面：见同目录 MaxNonzeroSubarraySum.md

public class MaxNonzeroSubarraySum {
    // 解法：滑动窗口，两个限制——长度不超过 num、不含 0。right 向右扩大窗口；
    // 遇到 0 时窗口清零并从 0 的右侧重启；窗口超长时左边界收缩。
    // 元素均为非负数，对同一个右端点，最长的合法窗口一定不劣于更短窗口。
    // 求和用 long，防止 int 相加溢出。
    public static long GetMaxNonZeroSubarraySum(int[] locs, int num) {
        if (locs.length == 0 || num <= 0) {
            return 0;
        }

        int left = 0;
        long windowSum = 0;
        long answer = 0;
        for (int right = 0; right < locs.length; right++) {
            if (locs[right] == 0) {
                // 合法子数组不能包含 0，因此下一个窗口从 0 的右侧重新开始。
                left = right + 1;
                windowSum = 0;
                continue;
            }

            windowSum += locs[right];

            // 窗口长度超过 num 时移动左边界，直到长度重新合法。
            while (right - left + 1 > num) {
                windowSum -= locs[left];
                left++;
            }

            if (windowSum > answer) {
                answer = windowSum;
            }
        }
        return answer;
    }

    // 解法：先按 0 拆分成若干非零分组（对应 C++ 的 vector<vector<int>>），
    // 再逐组求长度不超过 num 的最大和：加入新元素后只保留最近 num 个元素。
    public static long GetMaxNonZeroSubarraySumByGroups(int[] locs, int num) {
        if (locs.length == 0 || num <= 0) {
            return 0;
        }

        List<List<Integer>> groups = new ArrayList<>();
        List<Integer> currentGroup = new ArrayList<>();

        // 第一步：0 是分隔符，将两个 0 之间的非零元素保存成一组。
        for (int value : locs) {
            if (value == 0) {
                if (!currentGroup.isEmpty()) {
                    groups.add(currentGroup);
                    currentGroup = new ArrayList<>();
                }
            } else {
                currentGroup.add(value);
            }
        }

        // 数组末尾没有 0 时，最后一组需要单独放入。
        if (!currentGroup.isEmpty()) {
            groups.add(currentGroup);
        }

        long answer = 0;

        // 第二步：每一组都不含 0，分别寻找长度不超过 num 的最大和。
        for (List<Integer> group : groups) {
            long windowSum = 0;
            for (int i = 0; i < group.size(); i++) {
                windowSum += group.get(i);

                // 加入新元素后只保留最近 num 个元素。
                if (i >= num) {
                    windowSum -= group.get(i - num);
                }

                if (windowSum > answer) {
                    answer = windowSum;
                }
            }
        }
        return answer;
    }
}
