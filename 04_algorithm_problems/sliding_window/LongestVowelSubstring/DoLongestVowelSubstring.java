// 题面：见同目录 LongestVowelSubstring.md

public class DoLongestVowelSubstring {
    // 解法提示：滑动窗口套路——for 循环向右扩大窗口，while 控制左边界向右缩小窗口；
    // 维护窗口内非元音数量 nonVowelCount，瑕疵度恰好等于 flaw 且窗口两端都是元音
    // 时更新答案；元音判断可以写一个 isVowel 辅助方法（大小写共 10 个字母）。
    // 返回 -1 只是未完成标记，补齐后运行 DoLongestVowelSubstringMain 应 9/9 passed。

    // TODO：补齐最长元音子串。
    public static int GetLongestFlawedVowelSubstrLen(int flaw, String str) {
        return -1;
    }
}
