import java.util.TreeMap;

// 题面：见同目录 MinimumPriceDifferenceCount.md

public class MinimumPriceDifferenceCount {
    // 解法：暴力枚举所有商品对 (i, j)，把每个价格差作为 key 存入 TreeMap 计数；
    // TreeMap 对应 C++ 的 map，自动按 key 从小到大排序，最小价格差就是第一个条目，
    // 其 value 即达到最小价格差的商品对数量。
    public static int GetMinPriceDiff(int[] prices) {
        int n = prices.length;
        if (n < 2) {
            return 0;
        }

        TreeMap<Integer, Integer> diffCount = new TreeMap<>(); // key是价格差，value是该价格差对应的商品对数量
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int difference = Math.abs(prices[j] - prices[i]);
                diffCount.merge(difference, 1, Integer::sum);
            }
        }
        // map自动按照key进行排序
        return diffCount.firstEntry().getValue();
    }
}
