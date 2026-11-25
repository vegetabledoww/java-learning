// 题面：见同目录 HexXorChecksum.md

public class HexXorChecksum {
    // 解法：先按 (8 - len % 8) % 8 计算补字符数，在末尾补 'F' 使长度成为 8 的倍数，
    // 再统一转大写；每 8 个十六进制字符一组，每个字符代表 4 个二进制位，
    // 逐字符左移 4 位拼接成 32 位整数；异或满足交换律和结合律，
    // 从左到右直接累计即可；最后按题面规则 5 格式化为 8 位大写十六进制并前补 '0'。
    public static String SimpleCheckSum(String inputStr) {
        // 在末尾补 F，使总长度成为 8 的倍数。
        StringBuilder s = new StringBuilder(inputStr);
        int pad = (8 - inputStr.length() % 8) % 8;
        for (int i = 0; i < pad; i++) {
            s.append('F');
        }

        // 统一转换成大写，后面只需处理 0~9 和 A~F。
        String str = s.toString().toUpperCase();

        // 每 8 个字符转换成一个 32 位整数，再依次进行异或。
        int token = 0;
        for (int i = 0; i < str.length(); i += 8) {
            token ^= Hex8ToUint(str.substring(i, i + 8));
        }

        // 格式化为 8 位大写十六进制字符串，不足 8 位时在前面补 '0'。
        return String.format("%08X", token);
    }

    // 把连续 8 个大写十六进制字符转换成一个 32 位无符号整数。
    private static int Hex8ToUint(String p) {
        int value = 0;
        for (int i = 0; i < 8; i++) {
            char c = p.charAt(i);
            int digit = (c <= '9') ? (c - '0') : (c - 'A' + 10);
            value = (value << 4) | digit;
        }
        return value;
    }
}
