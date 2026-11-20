import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * 练习：找到字符串中所有字母异位词（LeetCode 438 · 热题 100 · 滑动窗口）
 *
 * 给定字符串 s 和 p，找到 s 中所有 p 的异位词子串，返回这些子串的
 * 起始下标（按从小到大的顺序）。s 和 p 只含小写字母。
 *
 * 异位词：字母相同、每个字母出现次数也相同，但顺序可以不同。
 * 例如 "cab" 是 "abc" 的异位词，"aab" 不是。
 *
 * 示例 1：s = "cbaebabacd", p = "abc" → [0, 6]（子串 "cba" 和 "bac"）
 * 示例 2：s = "abab", p = "ab" → [0, 1, 2]（子串 "ab"、"ba"、"ab"）
 *
 * 要求：
 *   1. 只在 findAnagrams 方法里写代码，不要修改 main 里的测试；
 *   2. 返回 List<Integer>（用 ArrayList，语言基础第 04 课讲过）；
 *   3. 时间复杂度 O(26·n) 以内即可；运行 main，显示 6/6 passed 即完成。
 *
 * 提示：
 *   - 窗口是什么？——s 中长度固定为 p.length() 的子串（固定窗口）；
 *   - 窗口滑一格：进一个字符 count[c]++、出一个字符 count[c]--，
 *     对照第 03 课 maxSumFixed 的“进一个出一个”；
 *   - 怎么判断当前窗口是 p 的异位词？先写朴素版：每次和 p 的计数表
 *     完整比较 26 个格子。跑通 6/6 之后，再想进阶版（选做）：
 *     维护一个“还差几个字母没对上”的计数器，进出窗口时增减，
 *     它变成 0 就命中，省掉每轮 26 次比较。
 */
public class Do03 {
    public static List<Integer> findAnagrams(String s, String p)
    {
        int[] count_p = new int[26];
        int[] count_s = new int[26];
        List<Integer>ans = new ArrayList<>();
        int n = p.length();
        if(n > s.length())
            return ans;
        for (int i = 0; i < n;i++)
        {
            count_p[p.charAt(i)-'a']++;
            count_s[s.charAt(i)-'a']++;
        }
        if (Arrays.equals(count_p, count_s)) ans.add(0);
        for(int i = 0; i < s.length() - n; i++)
        {
            count_s[s.charAt(i)-'a']--;
            count_s[s.charAt(i+n)-'a']++;
            if (Arrays.equals(count_p, count_s))
                ans.add(i+1);
        }
        return ans;
    }

    public static void main(String[] args) {
        String[] strings = {"cbaebabacd", "abab", "aa", "a", "baa", "abacbabc"};
        String[] patterns = {"abc", "ab", "bb", "ab", "aa", "abc"};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(0, 6),
                Arrays.asList(0, 1, 2),
                Arrays.asList(),
                Arrays.asList(),
                Arrays.asList(1),
                Arrays.asList(1, 2, 3, 5)
        );

        int passed = 0;
        for (int i = 0; i < strings.length; i++) {
            List<Integer> result = findAnagrams(strings[i], patterns[i]);
            boolean ok = expected.get(i).equals(result);
            if (ok) {
                passed++;
            }
            System.out.println("case " + (i + 1) + ": s = \"" + strings[i] + "\", p = \"" + patterns[i]
                    + "\", expected = " + expected.get(i)
                    + ", got = " + result
                    + ", " + (ok ? "PASS" : "FAIL"));
        }
        System.out.println(passed + "/" + strings.length + " passed");
    }
}
/*
收获点：
1. 数组：int[] count_p = new int[26];
   - int[] 表示“元素类型为 int 的数组”；count_p 是变量名。
   - new int[26] 创建一个长度为 26 的数组，所有元素默认都是 0，不需要手动清零。
   - 下标范围是 0~25；数组创建后长度固定，用 count_p.length 获取长度。
     注意：数组用 .length，字符串用 .length()，List 用 .size()。
   - 本题让下标 0~25 分别代表字母 a~z：
       'a' - 'a' == 0，'b' - 'a' == 1，'z' - 'a' == 25。
     因此 count_p[p.charAt(i) - 'a']++ 表示“这个字母的出现次数加 1”。
     例如 p = "aab"，统计后 count_p[0] == 2、count_p[1] == 1，其余为 0。
   - 类比 C++：用途类似 int count_p[26] = {};，但 Java 数组是对象。

2. Arrays.equals 和 == 的区别
   - 比较 int、char 等基本类型时，== 比较的是值：例如 3 == 3 为 true。
   - 比较数组等引用类型时，== 判断是否指向同一个对象，不会逐个比较元素：
       int[] a = {1, 2};
       int[] b = {1, 2};
       int[] c = a;
       a == b                 // false：分别创建了两个数组。
       a == c                 // true：c 和 a 指向同一个数组，并没有复制数组。
       Arrays.equals(a, b)    // true：长度相同，各位置的元素值也相同。
   - 数组直接调用 a.equals(b) 也不会逐个比较元素；本题应使用 Arrays.equals。
   - 本题中，两张计数表相等，就表示 26 种字母的出现次数全部相等。
     Arrays.equals 比较的是“计数表各位置的值”，不是直接忽略字符串的字母顺序。
   - 字符串比较内容则用 s.equals(p)；String 的 == 仍然比较是否为同一个对象。
     即使有时两个字符串用 == 得到 true，也不要用它判断字符串内容是否相同。

3. s.charAt(i) 的用法
   - 返回字符串 s 在下标 i 处的 char；下标从 0 开始。
     例如 s = "cab"：s.charAt(0) 是 'c'，s.charAt(2) 是 'b'。
     注意：'c' 是 char，"c" 是 String，两者类型不同。
   - 合法下标是 0~s.length()-1；s.charAt(s.length()) 会越界。
   - Java 的 String 不能写成 s[i]；读取本题中的字母可类比 C++ 的 s[i]。
     String 内容不可修改，也不能通过 s.charAt(i) = 'a' 来修改字符。
   - char 参与减法时会转换为 int，因此 s.charAt(i) - 'a' 可以直接作为数组下标。
     这个映射依赖本题“只含小写英文字母”的约定；大写字母等不能直接这样处理。
   - 对应本题的窗口移动：
       s.charAt(i)     是即将离开窗口的字母，对应计数减 1；
       s.charAt(i + n) 是即将进入窗口的字母，对应计数加 1。
     更新前窗口是 [i, i+n-1]，更新后窗口是 [i+1, i+n]，所以答案加入 i+1。
   - 补充：严格说，charAt 返回一个 UTF-16 代码单元；有些表情需要两个这样的单元。
     本题只有小写英文字母，可以直接把返回值当作一个字母处理。
* */
