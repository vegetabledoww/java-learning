// 题面：见同目录 CpriFiller.md
// 手敲练习：把实现填进下面四个方法，验收标准是 DoCpriFillerMain 显示 24/24 passed
// 对答案：看同目录 CpriFiller.java（参考解）
import java.util.*;

public class DoCpriFiller {
    private final int rate;
    private final int total;
    private int totalCount; 
    private int [] cell;
    private boolean [] used;

    public DoCpriFiller(int rate) {
        totalCount = 0;
        this.rate = rate;
        this.total = 15 * rate;
        this.cell = new int[total];
        this.used = new boolean[total];
    }

    public boolean FillData(int startPos, String data) {
        int n = data.length() / 2;
        for(int i = 0; i < n; i++){
            if(used[(i + startPos) % total])//已经被占了，则不能覆盖，直接失败
                return false;
        }
        for (int i = 0; i < n; i++) {
            int idx = (startPos + i) % total;
            String ByteStr = data.substring(2 * i, 2 * i + 2);
            int value = Integer.parseInt(ByteStr, 16);
            used[idx] = true;
            cell[idx] = value;
            totalCount++;
        }
        return true;
    }

    public void EraseData(int startPos, int eraseLen) {
        for (int i = 0; i < eraseLen; i++) {
            int idx = (startPos + i) % total;
            if(used[idx])
            {
                cell[idx] = 0;
                used[idx] = false;
                totalCount--;
            }  
        }
    }

    public String QueryData() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%02X", totalCount));
        for (int row = 0; row < rate - 1; row++) {
            sb.append("00");
        }
        for (int i = 0; i < total; i++) {
            sb.append(String.format("%02X", cell[i]));
        }
        return sb.toString();
    }
}
