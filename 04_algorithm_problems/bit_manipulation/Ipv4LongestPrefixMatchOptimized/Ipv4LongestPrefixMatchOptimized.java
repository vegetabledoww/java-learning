// 题面：见同目录 Ipv4LongestPrefixMatchOptimized.md

public class Ipv4LongestPrefixMatchOptimized {
    // 解法：点分十进制每段 0~255，每读一段先整体左移 8 位腾出低 8 位，
    // 再或上该段数值，四段读完拼成 32 位整数（C++ uint32_t 用 int 承载，位级一致）。
    public static int string2ip(String ip) {
        int result = 0;
        for (String segment : ip.split("\\.")) {
            //先左移八位，再或上分段的ip地址，即得到32位无符号整数
            result = (result << 8) | Integer.parseInt(segment);
        }
        return result;
    }

    // 解法：与排序版不同，这里一次遍历所有路由，只记录当前前缀最长且匹配的一项：
    // 掩码为高 prefix 位全 1（prefix==0 时掩码为 0，可匹配任意 IP；否则为
    // 0xFFFFFFFF << (32 - prefix)），目标 IP 与路由 IP 分别和掩码按位与后相等即匹配；
    // 仅当 prefix 严格大于已记录的最长前缀时才更新，保证相同长度时保留先出现的路由。
    public static String RouterSearch(String dstIp, String[] ipTable) {
        int dst = string2ip(dstIp);
        int bestPrefix = -1;
        String bestRoute = "";

        // 一次遍历所有路由，只记录当前最长的匹配项
        for (String element : ipTable) {
            int pos = element.indexOf('/');
            if (pos == -1) { //表示没找到，路由格式不正确
                continue;
            }

            String ip = element.substring(0, pos); //字符串分割
            int prefix = Integer.parseInt(element.substring(pos + 1)); //这个就是后面的掩码数
            int entry = string2ip(ip);

            // /0 的掩码为 0，能够匹配任意目标 IP
            int mask = prefix == 0
                    ? 0
                    : 0xFFFFFFFF << (32 - prefix);

            boolean matched = (dst & mask) == (entry & mask); //表示掩码条件下是否相等
            if (matched && prefix > bestPrefix) {
                bestPrefix = prefix;
                bestRoute = element;
            }
        }

        return bestPrefix == -1 ? "empty" : bestRoute;
    }
}
