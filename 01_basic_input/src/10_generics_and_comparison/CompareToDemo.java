/*
 * String.compareTo 机制演示（配合 GenericsAndComparison / 06 排序课复习）。
 * compareTo 逐字符比较 Unicode 码位值，伪代码：
 *   for (i = 0; i < min(lenA, lenB); i++)
 *       if (a[i] != b[i]) return a[i] - b[i];  // 第一个不同字符定胜负
 *   return a.length() - b.length();            // 前缀相同则短的排前
 * 返回的是真实差值（如 -2、+3），排序只看符号：负→a 在前，0→相等，正→b 在前。
 * 关键结论：字典序只在"等长补零"时才等于数值序。
 */
class CompareToDemo {
    public static void main(String[] args) {
        // 数字字符值连续：'0'=48 ... '9'=57
        System.out.println("字符值：'0'=" + (int) '0' + " '1'=" + (int) '1'
                + " '2'=" + (int) '2' + " '3'=" + (int) '3' + " '9'=" + (int) '9');

        // 两位补零的版本号：逐字符比 = 从高位比低位，字典序 == 数值序
        System.out.println("\"21\" vs \"23\" -> " + "21".compareTo("23")
                + "   // '1'-'3' = -2，负数，21 排前");
        System.out.println("\"09\" vs \"21\" -> " + "09".compareTo("21")
                + "   // '0'-'2' = -2，首位定胜负");
        System.out.println("\"24\" vs \"21\" -> " + "24".compareTo("21")
                + "   // '4'-'1' = 3，正数，21 排前");
        System.out.println("\"21\" vs \"21\" -> " + "21".compareTo("21")
                + "   // 全同返回 0");

        // 前缀规则：短的是长的前缀，返回长度差
        System.out.println("\"2\" vs \"21\" -> " + "2".compareTo("21")
                + "  // 长度差 -1，短串排前");

        // 反例：不等长时字典序 ≠ 数值序（Version_order 靠题面"固定两位"避开此坑）
        System.out.println("\"9\" vs \"21\" -> " + "9".compareTo("21")
                + "   // '9'-'2' = 7，正数：9 排到 21 后面，数值序是错的！");
        System.out.println("\"2\" vs \"10\" -> " + "2".compareTo("10")
                + "   // '2'-'1' = 1，同样错序");

        // 不等长要按数值比：转成数字再比
        System.out.println("parseInt 修正：\"9\" vs \"21\" -> "
                + Integer.compare(Integer.parseInt("9"), Integer.parseInt("21"))
                + "  // 负数，正确");
    }
}
