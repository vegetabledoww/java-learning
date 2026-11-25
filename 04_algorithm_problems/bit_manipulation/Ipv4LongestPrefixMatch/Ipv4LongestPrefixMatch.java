import java.util.ArrayList;
import java.util.List;

// 题面：见同目录 Ipv4LongestPrefixMatch.md

public class Ipv4LongestPrefixMatch {
    // 解法：点分十进制每段 0~255，每读一段先整体左移 8 位腾出低 8 位，
    // 再或上该段数值，四段读完拼成 32 位整数（C++ uint32_t 用 int 承载，位级一致）。
    public static int string2ip(String ip) {
        int result = 0;
        for (String segment : ip.split("\\.")) {
            result = (result << 8) | Integer.parseInt(segment);
        }
        return result;
    }

    // 解法：比较函数，前缀越长，排序后越靠前（降序）。
    private static int longerPrefixFirst(Route a, Route b) {
        return Integer.compare(b.prefix(), a.prefix());
    }

    // 解法：先把每条路由拆成（前缀长度, IP），按前缀长度降序做稳定排序；
    // 再从最长前缀开始逐条比较：掩码为高 prefix 位全 1（0xFFFFFFFF << (32 - prefix)），
    // 目标 IP 与路由 IP 分别和掩码按位与后相等即匹配，首个匹配项就是答案；
    // /0 路由单独记录为默认路由，全部不匹配时返回 "empty"。
    public static String RouterSearch(String dstIp, String[] ipTable) {
        List<Route> routes = new ArrayList<>();

        // 将每条路由拆分为前缀长度和 IP 地址
        for (String element : ipTable) {
            int pos = element.indexOf('/');
            if (pos == -1) {
                continue;
            }

            String ip = element.substring(0, pos);
            int prefix = Integer.parseInt(element.substring(pos + 1));
            routes.add(new Route(prefix, ip));
        }

        // 稳定排序保证相同前缀长度的路由仍保持原有顺序
        routes.sort(Ipv4LongestPrefixMatch::longerPrefixFirst);

        int dst = string2ip(dstIp);
        String defaultRoute = "";

        // 从最长前缀开始检查，首个匹配项就是答案
        for (Route route : routes) {
            int prefix = route.prefix();

            if (prefix == 0) {
                if (defaultRoute.isEmpty()) {
                    defaultRoute = route.ip() + "/0";
                }
                continue;
            }

            int entry = string2ip(route.ip());
            int mask = 0xFFFFFFFF << (32 - prefix);

            if ((dst & mask) == (entry & mask)) {
                return route.ip() + "/" + prefix;
            }
        }

        return defaultRoute.isEmpty() ? "empty" : defaultRoute;
    }

    private record Route(int prefix, String ip) {
    }
}
