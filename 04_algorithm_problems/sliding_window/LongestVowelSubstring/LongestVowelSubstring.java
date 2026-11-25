import java.util.Set;

// 题面：见同目录 LongestVowelSubstring.md

public class LongestVowelSubstring {
    private static final Set<Character> VOWELS =
            Set.of('A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u');

    // 解法：滑动窗口。right 向右扩大窗口并统计非元音数量；
    // 非元音数量超过 flaw 时左边界右移缩小窗口；
    // 窗口内非元音数量恰好等于 flaw 且两端都是元音时更新答案。
    public static int GetLongestFlawedVowelSubstrLen(int flaw, String str) {
        int left = 0;
        int nonVowelCount = 0;
        int longestLength = 0;

        for (int right = 0; right < str.length(); right++) {
            // 右边界纳入当前字符，扩大窗口。
            if (!isVowel(str.charAt(right))) {
                nonVowelCount++;
            }

            // 瑕疵度超过 flaw 时，从左侧缩小窗口。
            while (left <= right && nonVowelCount > flaw) {
                if (!isVowel(str.charAt(left))) {
                    nonVowelCount--;
                }
                left++;
            }

            // 只有瑕疵度恰好相等，且窗口两端都是元音时，才更新答案。
            if (left <= right && nonVowelCount == flaw
                    && isVowel(str.charAt(left)) && isVowel(str.charAt(right))) {
                longestLength = Math.max(longestLength, right - left + 1);
            }
        }
        return longestLength;
    }

    // 元音字母判断，对应 C++ 的 set<char> vowels。
    private static boolean isVowel(char c) {
        return VOWELS.contains(c);
    }
}
