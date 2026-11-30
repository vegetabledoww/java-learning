// 题面：见同目录 CpriFiller.md

public class CpriFiller {
    private static final int COLS = 16;

    private final int rate;
    private final int total;      // 数据区单元格数 = rate * 15
    private final boolean[] used; // 占用标记，与内容解耦（填 0x00 也算占用）
    private final int[] cell;     // 数据区每格的字节值
    private int filledCount;      // 已填充数据的单元格个数，写入控制区 [0][0]

    // 解法：数据区看成环形数组（下标对 total 取模），维护 used/cell/filledCount 三件套。
    public CpriFiller(int rate) {
        this.rate = rate;
        this.total = rate * (COLS - 1);
        this.used = new boolean[total];
        this.cell = new int[total];
        this.filledCount = 0;
    }

    // 解法：两轮循环。第一轮沿环形检查 [startPos, +n) 是否全部空闲，
    // 任一被占就整体放弃（失败不留部分写入）；第二轮才真正逐字节写入并计数。
    // data 每两个十六进制字符对应一个单元格；空 data 是成功的空操作。
    public boolean FillData(int startPos, String data) {
        int n = data.length() / 2;
        for (int i = 0; i < n; i++) {  //这个区间内的所有值都必须为0（false），才满足能放下
            if (used[(startPos + i) % total]) {
                return false; // 没有足够的连续空闲位置
            }
        }
        for (int i = 0; i < n; i++) {
            int idx = (startPos + i) % total;//环形搞起来
            // 第 i 个字节是 data 里的两个字符，比如 "AA"
            String byteStr = data.substring(2 * i, 2 * i + 2);
            // 按十六进制把它转成数字，比如 "AA" -> 170
            int value = Integer.parseInt(byteStr, 16);
            cell[idx] = value;
            used[idx] = true;
            filledCount++;
        }
        return true;
    }

    // 解法：同样环形回绕逐格擦除；只有原本占用的格子才回收计数，擦空闲格无副作用。
    public void EraseData(int startPos, int eraseLen) {
        for (int i = 0; i < eraseLen; i++) {
            int idx = (startPos + i) % total;
            if (used[idx]) {
                used[idx] = false;
                cell[idx] = 0;
                filledCount--;
            }
        }
    }

    // 解法：按列优先拼接整个矩阵：控制列 = [0][0] 计数（两位大写 16 进制）+ rate-1 个 "00"；
    // 数据区按位置编号 0 ~ total-1 顺序输出，恰等于第 1~15 列从上到下的列优先遍历。
    public String QueryData() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%02X", filledCount));
        for (int row = 1; row < rate; row++) {
            sb.append("00");
        }
        for (int pos = 0; pos < total; pos++) {
            sb.append(String.format("%02x",cell[pos]));
        }
        return sb.toString();
    }
}
