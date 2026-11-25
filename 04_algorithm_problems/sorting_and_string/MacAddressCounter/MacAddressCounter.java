import java.util.HashSet;
import java.util.Set;

// 题面：见同目录 MacAddressCounter.md

public class MacAddressCounter {
    // 解法：字符串规范化解析 + 集合去重。标准 MAC 地址长度为 17
    // （12 个十六进制字符 + 5 个分隔符），以长度 17 的窗口枚举每个起点，
    // 每个起点分别尝试 '-' 与 ':' 作为分隔符解析；解析成功则把 MAC 统一转大写、
    // 用 '-' 连接成规范形式插入 HashSet（对应 C++ 的 unordered_set）去重，
    // 最后返回集合大小即为不同 MAC 的数量。
    public static int ParseMacNum(String s) {
        Set<String> macs = new HashSet<>(); // 用集合去重，存放规范化后的 MAC
        for (int i = 0; i + 17 <= s.length(); i++) { // 滑动窗口枚举每个起点 i
            trySep(s, i, '-', macs); // 尝试用 '-' 作为分隔符解析
            trySep(s, i, ':', macs); // 尝试用 ':' 作为分隔符解析
        }
        return macs.size(); // 返回不同 MAC 的数量
    }

    // 解法：从位置 i 开始按分隔符 sep 解析 MAC。每个字节占 2 个字符、字节间步长 3，
    // 两位必须都是十六进制字符；前 5 个字节后必须跟一致的 sep（不能混用分隔符），
    // 任何一步不合法就放弃本次解析；成功则拼成大写、以 '-' 连接的规范形式加入 macs。
    private static void trySep(String s, int i, char sep, Set<String> macs) {
        StringBuilder mac = new StringBuilder(17); // 预分配 17 字节，避免反复扩容
        for (int g = 0; g < 6; g++) { // MAC 共 6 个字节
            char a = s.charAt(i + g * 3);
            char b = s.charAt(i + g * 3 + 1);
            if (!isXDigit(a) || !isXDigit(b)) { // 两位必须都是十六进制字符
                return; // 不是合法十六进制，放弃本次解析
            }
            mac.append(Character.toUpperCase(a)); // 统一转大写，便于去重
            mac.append(Character.toUpperCase(b));
            if (g < 5) { // 前 5 个字节后需要跟分隔符，最后一个不用
                if (s.charAt(i + g * 3 + 2) != sep) { // 分隔符必须保持一致，不能混用
                    return;
                }
                mac.append('-'); // 规范化时统一用 '-' 连接
            }
        }
        macs.add(mac.toString()); // 解析成功，插入集合（自动去重）
    }

    // 解法：判断字符是否为十六进制字符，等价于 C++ 的 isxdigit（0-9、a-f、A-F）。
    private static boolean isXDigit(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
    }
}
