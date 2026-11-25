import java.util.ArrayList;
import java.util.List;

// 题面：见同目录 TextEditor.md

public class TextEditor {
    // 正在编辑的全文，换行符 '\n' 也是普通字符，可被插入和删除。
    private static StringBuilder text = new StringBuilder();

    // 解法：从 pos 向左找换行符，得到边界换行位置；找不到返回 -1
    // （-1 同时充当“前面没有换行符”的哨兵），调用处允许 pos 为 -1。
    private static int find_pre(int pos) {
        for (int i = pos; i >= 0; i--) {
            if (text.charAt(i) == '\n') return i;
        }
        return -1;
    }

    // 解法：从 pos 向右找换行符；找不到返回文本长度，作为最后一行的右边界，
    // 让首尾行也能套用统一的行长公式。
    private static int find_back(int pos) {
        for (int i = pos; i < text.length(); i++) {
            if (text.charAt(i) == '\n') return i;
        }
        return text.length();
    }

    // 解法：单串模拟。光标 pos 是插入位置（右侧字符下标），初始在文本开头且小写模式；
    // 逐个处理操作：字母/换行插入后光标右移，~ 退格删左侧，- 删右侧，
    // < > 左右移动可跨换行符，^ * 上下移动依据当前列与目标行长度取同列或行尾。
    // 结束后按换行符把全文拆成各行，末行无条件保留（空文本即返回单空行）。
    public static List<String> StrEdit(String inputStr) {
        text.setLength(0); // 修正：重复调用时，不保留上次的文本
        int pos = 0; // 光标是插入位置，范围为 [0, text.length()]
        boolean open = false; // 小写
        for (char op : inputStr.toCharArray()) {
            if (op >= 'a' && op <= 'z') {
                char letter = open ? Character.toUpperCase(op) : op; // 用标准转换函数表达转大写
                text.insert(pos, letter);
                pos++;
            }
            if (op == '@') open = !open;
            if (op == '+') {
                text.insert(pos, '\n');
                pos++;
            }
            if (op == '~') { // 类似backspace
                if (pos == 0) continue;
                pos--;
                text.deleteCharAt(pos);
            }
            if (op == '-') { // 类似delete
                if (pos == text.length()) continue; // 没删除的
                text.deleteCharAt(pos);
            }
            if (op == '^') {
                int previousEnd = find_pre(pos - 1); // 上一行末尾的换行位置
                if (previousEnd == -1) continue; // 没找到换行符，说明是第一行，无事发生
                int previousSeparator = find_pre(previousEnd - 1); // 上一行前面的换行位置
                // 当前列 = pos-previousEnd-1，上一行长度 = previousEnd-previousSeparator-1，
                // 比较时两边的 -1 抵消，保留原代码的写法。
                if (pos - previousEnd <= previousEnd - previousSeparator)
                    pos = previousSeparator + pos - previousEnd;
                else
                    pos = previousEnd;
            }
            if (op == '*') {
                int previousEnd = find_pre(pos - 1); // 当前行前面的换行位置
                int currentEnd = find_back(pos); // 当前行末尾
                if (currentEnd == text.length()) continue;
                int nextEnd = find_back(currentEnd + 1); // 下一行末尾
                // 当前列 = pos-previousEnd-1，下一行长度 = nextEnd-currentEnd-1
                if (pos - previousEnd <= nextEnd - currentEnd)
                    pos = currentEnd + pos - previousEnd;
                else
                    pos = nextEnd;
            }
            if (op == '<' && pos > 0) pos--;
            if (op == '>' && pos < text.length()) pos++;
        }

        List<String> result = new ArrayList<>();
        StringBuilder currentLine = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '\n') {
                result.add(currentLine.toString());
                currentLine.setLength(0);
            } else currentLine.append(ch);
        }
        // 无条件保存最后一行，同时覆盖空文本和末尾换行的情况
        result.add(currentLine.toString());
        return result;
    }
}
