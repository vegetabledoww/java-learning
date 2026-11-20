import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackQueueMonotonic {

    /*
     * 题面（LeetCode 20 · 有效的括号 · Easy）
     *
     * 给定一个只包括 '('、')'、'{'、'}'、'['、']' 的字符串 s，
     * 判断字符串是否有效。有效字符串需满足：
     *   1. 左括号必须用相同类型的右括号闭合；
     *   2. 左括号必须以正确的顺序闭合；
     *   3. 每个右括号都有一个对应的相同类型的左括号。
     *
     * 示例 1：s = "()"      → true
     * 示例 2：s = "()[]{}"  → true
     * 示例 3：s = "(]"      → false
     * 示例 4：s = "([)]"    → false（嵌套顺序错：] 应该先匹配 [）
     * 示例 5：s = "{[]}"    → true
     * 示例 6：s = "(("      → false（左括号没等到配对）
     *
     * 提示：1 <= s.length <= 10^4
     */
    // 解法：栈。栈里存“还没等到右括号的左括号”；ArrayDeque 是 Java 推荐的栈实现
    public static boolean isValidParentheses(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                // 左括号：入栈，等待它未来的另一半
                stack.push(c);
            } else {
                // 右括号：栈已经空，说明没有左括号可配，直接失败
                if (stack.isEmpty()) {
                    return false;
                }
                // 弹出“最近”的那个左括号，它必须和当前右括号是同一种
                // （栈的后进先出，正好对应括号的嵌套关系）
                char left = stack.pop();
                if (c == ')' && left != '(') return false;
                if (c == ']' && left != '[') return false;
                if (c == '}' && left != '{') return false;
            }
        }
        // 字符串扫完，栈里还剩左括号说明有括号没等到配对，也不合法
        return stack.isEmpty();
    }

    /*
     * 题面（LeetCode 739 · 每日温度 · Medium）
     *
     * 给定一个整数数组 temperatures 表示每天的温度，返回一个数组 answer，
     * 其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。
     * 如果气温在这之后都不会升高，请在该位置用 0 来代替。
     *
     * 示例 1：temperatures = [73,74,75,71,69,72,76,73] → [1,1,4,2,1,1,0,0]
     * 示例 2：temperatures = [30,40,50,60]             → [1,1,0,0]
     * 示例 3：temperatures = [30,60,90]                → [1,1,0]
     *
     * 提示：1 <= temperatures.length <= 10^5，30 <= temperatures[i] <= 100
     * （暴力对每一天向右扫是 O(n^2)，n 最大 10^5 会超时，必须 O(n)）
     */
    // 解法：单调栈。栈存下标，栈底到栈顶对应的温度递减
    public static int[] dailyTemperatures(int[] temperatures) {
        // int 数组默认全 0，正好就是“等不到”时的答案，不用手动填
        int[] answer = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            // 当前温度比栈顶那天高：栈顶那天的答案出现了，弹出并结算等待天数
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prev = stack.pop();
                answer[prev] = i - prev;
            }
            // 比栈顶矮或相等时才走到这里：当前天入栈，继续等自己的更高温度
            stack.push(i);
        }
        return answer;
    }

    /*
     * 题面（LeetCode 239 · 滑动窗口最大值 · Hard · 热题 100）
     *
     * 给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧
     * 移动到数组的最右侧。你只能看到滑动窗口内的 k 个数字，窗口每次
     * 向右移动一位。返回每个窗口中的最大值。
     *
     * 示例 1：nums = [1,3,-1,-3,5,3,6,7], k = 3 → [3,3,5,5,6,7]
     * 解释：窗口位置和对应最大值：
     *   [1  3  -1] -3  5  3  6  7    → 3
     *   1 [3  -1  -3] 5  3  6  7     → 3
     *   1  3 [-1  -3  5] 3  6  7     → 5
     *   1  3  -1 [-3  5  3] 6  7     → 5
     *   1  3  -1  -3 [5  3  6] 7     → 6
     *   1  3  -1  -3  5 [3  6  7]    → 7
     * 示例 2：nums = [1], k = 1 → [1]
     *
     * 提示：1 <= nums.length <= 10^5，1 <= k <= nums.length
     * （每个窗口重新找最大值是 O(n·k)，同样必须均摊 O(n)）
     */
    // 解法：单调队列。队列存下标，队首到队尾对应的值递减，所以队首永远是窗口最大值
    public static int[] maxSlidingWindow(int[] numbers, int k) {
        // n 个元素、窗口长 k，一共滑出 n-k+1 个窗口
        int[] result = new int[numbers.length - k + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int right = 0; right < numbers.length; right++) {
            // 新元素入队前，把队尾所有“值不超过自己”的下标挤掉：
            // 它们比新元素小、又比新元素老，永远不可能再当最大值
            while (!queue.isEmpty() && numbers[queue.peekLast()] <= numbers[right]) {
                queue.pollLast();
            }
            // 当前下标从队尾入队
            queue.offerLast(right);
            // 队首下标如果已经滑出窗口左边界（下标 <= right-k），淘汰过期元素
            if (queue.peekFirst() <= right - k) {
                queue.pollFirst();
            }
            // 窗口成形（right >= k-1）后，队首就是当前窗口的最大值
            if (right >= k - 1) {
                result[right - k + 1] = numbers[queue.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // 测试 1：括号匹配
        String text = "()[]{}";
        System.out.println("text = " + text);
        System.out.println("valid parentheses = " + isValidParentheses(text));
        System.out.println("invalid = " + isValidParentheses("(]"));

        // 测试 2：每日温度（LC 739 官方示例）
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println("temperatures = " + Arrays.toString(temperatures));
        System.out.println("wait days   = " + Arrays.toString(dailyTemperatures(temperatures)));

        // 测试 3：滑动窗口最大值（LC 239 官方示例）
        int[] numbers = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("numbers = " + Arrays.toString(numbers));
        System.out.println("max of window 3 = " + Arrays.toString(maxSlidingWindow(numbers, 3)));
    }
}
