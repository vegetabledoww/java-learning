// 题面：见同目录 CpriFiller.md
// 手敲练习：把实现填进下面四个方法，验收标准是 DoCpriFillerMain 显示 24/24 passed
// 对答案：看同目录 CpriFiller.java（参考解）
import java.util.*;

public class DoCpriFiller {
    private final int rate;
    private int [] cell;
    private boolean[] used;
    private final  int Totalcount; 
    private int TotalSum;
    public DoCpriFiller(int rate) {
        this.rate = rate;
        this.Totalcount= 15 * rate;
        this.TotalSum = 0;
        this.used = new boolean[Totalcount];
        this.cell = new int [Totalcount];
    }

    public boolean FillData(int startPos, String data) {
        int n = data.length() / 2;
        for (int i = 0; i < n; i++) {
            int idx = (startPos + i) % Totalcount;
            if (used[idx]) {
                return false;
            }
        }
        for (int i = 0; i < n; i++) {
            String ByteStr = data.substring(2 * i, 2 * i + 2);
            int idx = (startPos + i) % Totalcount;
            // String str = String.format("%02X", ByteStr);
            // cell[idx] = Integer.getInteger(str);
            cell[idx] = Integer.parseInt(ByteStr,16);//字符串-->数字
            used[idx] = true;
            TotalSum++;
        }
        return true;
    }

    public void EraseData(int startPos, int eraseLen) {
        for (int i = 0; i < eraseLen; i++) {
            int idx = (startPos + i) % Totalcount;   
            if (used[idx]) {
                cell[idx] = 0;
                used[idx] = false;
                TotalSum--;
            }
        }
    }

    public String QueryData() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%02X", TotalSum));
        for (int i = 0; i < rate - 1; i++) {
            sb.append("00");
        }
        for (int i = 0; i < Totalcount; i++) {
            sb.append(String.format("%02X",cell[i]));
        }
        return sb.toString();
    }
}
