import java.util.List;

// TextEditor 的自测入口：运行 main，显示 26/26 passed 即通过。

public class TextEditorMain {
    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 把行列表转成带引号的可读字符串，空行也能看清。
    private static String Format(List<String> lines) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lines.size(); i++) {
            if (i != 0) sb.append(", ");
            sb.append('"').append(lines.get(i)).append('"');
        }
        return sb.append("]").toString();
    }

    // 运行题面样例，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 题面示例一：上移一行、删除右侧两个 a，再插入大写 D 和小写 d。
        failed += CheckCase(++total, Format(List.of("aaDd", "bbbCC")),
                Format(TextEditor.StrEdit("aaaa+bbbb~@cc<<<^--d@d")));

        // 题面示例二：退格删除换行符，合并两行。
        failed += CheckCase(++total, Format(List.of("abcd")),
                Format(TextEditor.StrEdit("ab+cd<<~")));

        // 题面示例三：一次换行产生两个空行，最后的空行不能丢。
        failed += CheckCase(++total, Format(List.of("", "")),
                Format(TextEditor.StrEdit("+")));

        // 空输入返回单个空行。
        failed += CheckCase(++total, Format(List.of("")),
                Format(TextEditor.StrEdit("")));

        // 空文本上的退格、删除、左右移、上下移全部无效。
        failed += CheckCase(++total, Format(List.of("")),
                Format(TextEditor.StrEdit("~-><^*")));

        // 大小写开关：@ 后输入转大写，再按 @ 恢复小写。
        failed += CheckCase(++total, Format(List.of("abCDe")),
                Format(TextEditor.StrEdit("ab@cd@e")));

        // 连续两次切换大小写等于没有切换。
        failed += CheckCase(++total, Format(List.of("a")),
                Format(TextEditor.StrEdit("@@a")));

        // 光标左移后在中间插入。
        failed += CheckCase(++total, Format(List.of("abc")),
                Format(TextEditor.StrEdit("ac<b")));

        // Delete 删除换行符，合并两行。
        failed += CheckCase(++total, Format(List.of("abcd")),
                Format(TextEditor.StrEdit("ab+cd<<<-")));

        // 逐个退格删光全部字符，只剩单空行。
        failed += CheckCase(++total, Format(List.of("")),
                Format(TextEditor.StrEdit("abc~~~")));

        // 连续两次换行产生三个空行。
        failed += CheckCase(++total, Format(List.of("", "", "")),
                Format(TextEditor.StrEdit("++")));

        // 光标移到中间后按 + 拆行。
        failed += CheckCase(++total, Format(List.of("ab", "cd")),
                Format(TextEditor.StrEdit("abcd<<+")));

        // 上移到上一行同列并插入 z。
        failed += CheckCase(++total, Format(List.of("abzcd", "xy")),
                Format(TextEditor.StrEdit("abcd+xy^z")));

        // 上移到较短行时停在行尾。
        failed += CheckCase(++total, Format(List.of("az", "bcde")),
                Format(TextEditor.StrEdit("a+bcde^z")));

        // 连续上移后列被截断，下移按当前列计算、不记忆原列。
        failed += CheckCase(++total, Format(List.of("abcd", "xz")),
                Format(TextEditor.StrEdit("abcd+x^^^^>>>*z")));

        // 下移到较长行的相同列。
        failed += CheckCase(++total, Format(List.of("ab", "cdzef")),
                Format(TextEditor.StrEdit("ab+cdef^*z")));

        // 上移进入空行。
        failed += CheckCase(++total, Format(List.of("x", "abc")),
                Format(TextEditor.StrEdit("+abc^x")));

        // 下移进入空行。
        failed += CheckCase(++total, Format(List.of("abc", "x")),
                Format(TextEditor.StrEdit("abc+^*x")));

        // 第一行上移、最后一行下移均无效。
        failed += CheckCase(++total, Format(List.of("abc")),
                Format(TextEditor.StrEdit("ab^*c")));

        // 左移跨越换行符后在第一行插入。
        failed += CheckCase(++total, Format(List.of("ax", "b")),
                Format(TextEditor.StrEdit("a+b<<x")));

        // 右移跨越换行符后在第二行开头插入。
        failed += CheckCase(++total, Format(List.of("a", "xb")),
                Format(TextEditor.StrEdit("a+b<<>x")));

        // 文本末尾右移与 Delete 无效。
        failed += CheckCase(++total, Format(List.of("a")),
                Format(TextEditor.StrEdit("a>>-")));

        // 文本开头左移与退格无效。
        failed += CheckCase(++total, Format(List.of("xa")),
                Format(TextEditor.StrEdit("a<<<~x")));

        // 上下移动按当前列计算，不记忆较长行的列。
        failed += CheckCase(++total, Format(List.of("abcd", "xz", "pqrs")),
                Format(TextEditor.StrEdit("abcd+x+pqrs^^*z")));

        // 只切换大小写模式，文本仍为空。
        failed += CheckCase(++total, Format(List.of("")),
                Format(TextEditor.StrEdit("@")));

        // 每次调用独立开始：不保留上次的文本和大小写模式。
        failed += CheckCase(++total, Format(List.of("a")),
                Format(TextEditor.StrEdit("a")));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}
