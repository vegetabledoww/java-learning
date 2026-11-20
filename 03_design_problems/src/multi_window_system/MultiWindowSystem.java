import java.util.ArrayList;
import java.util.List;

// 题面：见同目录 MultiWindowSystem.md

public class MultiWindowSystem {

    // 窗口信息（对应 C++ 的私有 struct window）。
    private record Window(
            int id,     // 窗口 ID，非负 int，删除后可重用
            int row,    // 左上角所在行，可为负数
            int col,    // 左上角所在列，可为负数
            int width,  // 横向列数，正 int
            int height, // 纵向行数，正 int
            long layer  // 层级，越大越靠上，置顶时取自 ++maxLayer
    ) {
    }

    // 全部窗口，按创建顺序保存；通过下标读写，等价于 C++ 的 vector<window>。
    private final List<Window> w = new ArrayList<>();
    // 系统内已用到的最大层级；创建、移动、命中置顶共用，任何成功置顶操作都 ++maxLayer。
    private long maxLayer;

    // 构造器：初始化空系统。
    public MultiWindowSystem() {
        this.maxLayer = 0;
    }

    // 解法：判断窗口是否有部分面积在屏幕内，不要求整个窗口都在屏幕内。
    private boolean IsOnScreen(Window win) {
        // 先提升类型再相加，避免正 int 的坐标与尺寸相加溢出。
        long right = 1L * win.col() + win.width();
        long bottom = 1L * win.row() + win.height();
        if (right <= 0 || bottom <= 0) {
            return false;
        }
        if (win.col() >= 1000 || win.row() >= 1000) {
            return false;
        }
        return true;
    }

    // 解法：判断点 (row,col) 是否在窗口的半开矩形 [row,row+height) × [col,col+width) 内。
    private boolean contain(Window win, int row, int col) {
        return row >= win.row() && row < 1L * win.row() + win.height()
                && col >= win.col() && col < 1L * win.col() + win.width();
    }

    // 解法：线性查重后创建窗口并置顶；ID 已存在时返回 false，系统不变。
    public boolean CreateWindow(int id, int row, int col, int width, int height) {
        for (Window win : w) {
            if (win.id() == id) {
                return false;
            }
        }
        ++maxLayer;
        w.add(new Window(id, row, col, width, height, maxLayer));
        return true;
    }

    // 解法：线性查找并删除窗口；其余窗口的位置和相对层级不变，删除后该 ID 可重用。
    public boolean DestroyWindow(int id) {
        for (int i = 0; i < w.size(); i++) {
            if (w.get(i).id() == id) {
                w.remove(i);
                return true; // 删除后不再访问这个下标。
            }
        }
        return false;
    }

    // 解法：先构造移动后的副本检查屏幕相交，通过后才写回并置顶；失败不能改变原状态。
    public boolean MoveWindow(int id, int dstRow, int dstCol) {
        for (int i = 0; i < w.size(); i++) {
            Window win = w.get(i);
            if (win.id() == id) {
                // 对应 C++ 的 window tmp = win; tmp.row = dstRow; tmp.col = dstCol;
                Window tmp = new Window(win.id(), dstRow, dstCol, win.width(), win.height(), win.layer());
                // 先检查副本。失败不能改变原窗口的位置或层级。
                if (!IsOnScreen(tmp)) {
                    return false;
                }
                maxLayer++; // 对应 C++ 的 ++maxLayer：先自增，再取自增后的新值
                w.set(i, new Window(tmp.id(), tmp.row(), tmp.col(), tmp.width(), tmp.height(), maxLayer));
                return true;
            }
        }
        return false; // 修复原稿中 ID 不存在时缺少返回值。
    }

    // 解法：屏幕外点击直接拒绝；线性扫描取命中窗口中层级最高者，扫描结束后再置顶。
    public int DispatchClickEvent(int row, int col) {
        // 屏幕外不是可接收点击的位置，即使某个窗口延伸到了那里。
        if (row < 0 || row >= 1000 || col < 0 || col >= 1000) {
            return -1;
        }

        int topIndex = -1;      // 对应 C++ 的 topwindow 指针：命中窗口在列表中的下标
        long highestLayer = -1; // 只记录本次命中候选的最高层。
        for (int i = 0; i < w.size(); i++) {
            Window win = w.get(i);
            if (contain(win, row, col) && win.layer() > highestLayer) {
                highestLayer = win.layer();
                topIndex = i;
            }
        }
        if (topIndex < 0) {
            return -1;
        }

        // 必须使用成员 maxLayer。不能只给命中窗口原来的层级加 1。
        maxLayer++;
        Window topwindow = w.get(topIndex);
        w.set(topIndex, new Window(topwindow.id(), topwindow.row(), topwindow.col(),
                topwindow.width(), topwindow.height(), maxLayer));
        return topwindow.id();
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckResult(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行 C++ main 的全部检查，按六个分组依次执行。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例一与用户原始操作序列：重复 ID、重叠命中、移动失败保持状态、
        // 部分/完全离屏创建、删除与 ID 重用。
        MultiWindowSystem sys = new MultiWindowSystem();
        failed += CheckResult(++total, true, sys.CreateWindow(1, 0, 0, 100, 100));
        failed += CheckResult(++total, true, sys.CreateWindow(2, 50, 50, 100, 100));
        failed += CheckResult(++total, true, sys.CreateWindow(3, 75, 75, 100, 100));
        failed += CheckResult(++total, false, sys.CreateWindow(1, 10, 10, 50, 50));
        failed += CheckResult(++total, 3, sys.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, true, sys.MoveWindow(1, 900, 900));
        failed += CheckResult(++total, false, sys.MoveWindow(1, 2000, 2000));
        failed += CheckResult(++total, 1, sys.DispatchClickEvent(950, 950));
        failed += CheckResult(++total, true, sys.CreateWindow(4, -50, -50, 100, 100));
        failed += CheckResult(++total, true, sys.CreateWindow(5, -200, -200, 100, 100));
        failed += CheckResult(++total, 4, sys.DispatchClickEvent(0, 0));
        failed += CheckResult(++total, -1, sys.DispatchClickEvent(500, 500));
        failed += CheckResult(++total, true, sys.DestroyWindow(2));
        failed += CheckResult(++total, false, sys.DestroyWindow(99));
        failed += CheckResult(++total, false, sys.MoveWindow(99, 0, 0));
        failed += CheckResult(++total, true, sys.MoveWindow(5, 0, 0));
        failed += CheckResult(++total, 5, sys.DispatchClickEvent(0, 0));

        // 示例二：点击低层窗口必须全局置顶；删除后露出下层；ID 重用与移动置顶。
        MultiWindowSystem layers = new MultiWindowSystem();
        failed += CheckResult(++total, true, layers.CreateWindow(1, 0, 0, 100, 100));
        failed += CheckResult(++total, true, layers.CreateWindow(2, 50, 50, 100, 100));
        failed += CheckResult(++total, true, layers.CreateWindow(3, 75, 75, 100, 100));
        failed += CheckResult(++total, 1, layers.DispatchClickEvent(10, 10));
        failed += CheckResult(++total, 1, layers.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, true, layers.DestroyWindow(1));
        failed += CheckResult(++total, 3, layers.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, 3, layers.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, true, layers.CreateWindow(1, 75, 75, 100, 100));
        failed += CheckResult(++total, 1, layers.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, true, layers.MoveWindow(2, 75, 75));
        failed += CheckResult(++total, 2, layers.DispatchClickEvent(80, 80));
        failed += CheckResult(++total, true, layers.MoveWindow(3, 75, 75));
        failed += CheckResult(++total, 3, layers.DispatchClickEvent(80, 80));

        // 失败操作不得改变状态：重复创建、失败移动、失败删除都不影响位置和层级。
        MultiWindowSystem unchanged = new MultiWindowSystem();
        failed += CheckResult(++total, true, unchanged.CreateWindow(1, 0, 0, 20, 20));
        failed += CheckResult(++total, true, unchanged.CreateWindow(2, 0, 0, 20, 20));
        failed += CheckResult(++total, false, unchanged.CreateWindow(1, 500, 500, 10, 10));
        failed += CheckResult(++total, 2, unchanged.DispatchClickEvent(1, 1));
        failed += CheckResult(++total, -1, unchanged.DispatchClickEvent(500, 500));
        failed += CheckResult(++total, false, unchanged.MoveWindow(1, 1000, 1000));
        failed += CheckResult(++total, 2, unchanged.DispatchClickEvent(1, 1));
        failed += CheckResult(++total, -1, unchanged.DispatchClickEvent(500, 500));
        failed += CheckResult(++total, false, unchanged.DestroyWindow(9));
        failed += CheckResult(++total, 2, unchanged.DispatchClickEvent(1, 1));
        failed += CheckResult(++total, true, unchanged.MoveWindow(2, 100, 100));
        failed += CheckResult(++total, 1, unchanged.DispatchClickEvent(1, 1));

        // 行列、尺寸和半开区间：width 对应列、height 对应行，上左包含、下右不包含。
        MultiWindowSystem rectangle = new MultiWindowSystem();
        failed += CheckResult(++total, true, rectangle.CreateWindow(0, 10, 20, 30, 5));
        failed += CheckResult(++total, 0, rectangle.DispatchClickEvent(10, 20));
        failed += CheckResult(++total, 0, rectangle.DispatchClickEvent(14, 49));
        failed += CheckResult(++total, -1, rectangle.DispatchClickEvent(15, 20));
        failed += CheckResult(++total, -1, rectangle.DispatchClickEvent(10, 50));
        failed += CheckResult(++total, -1, rectangle.DispatchClickEvent(9, 20));
        failed += CheckResult(++total, -1, rectangle.DispatchClickEvent(10, 19));
        failed += CheckResult(++total, true, rectangle.MoveWindow(0, 100, 200));
        failed += CheckResult(++total, 0, rectangle.DispatchClickEvent(104, 229));
        failed += CheckResult(++total, -1, rectangle.DispatchClickEvent(10, 20));

        // 屏幕相交与屏幕外点击：恰好无交集的移动失败，只有一个像素相交也算成功。
        MultiWindowSystem edges = new MultiWindowSystem();
        failed += CheckResult(++total, true, edges.CreateWindow(1, 0, 0, 100, 100));
        failed += CheckResult(++total, false, edges.MoveWindow(1, -100, 0));
        failed += CheckResult(++total, false, edges.MoveWindow(1, 0, -100));
        failed += CheckResult(++total, false, edges.MoveWindow(1, 1000, 0));
        failed += CheckResult(++total, false, edges.MoveWindow(1, 0, 1000));
        failed += CheckResult(++total, true, edges.MoveWindow(1, -99, -99));
        failed += CheckResult(++total, 1, edges.DispatchClickEvent(0, 0));
        failed += CheckResult(++total, -1, edges.DispatchClickEvent(-1, 0));
        failed += CheckResult(++total, -1, edges.DispatchClickEvent(0, -1));
        failed += CheckResult(++total, true, edges.MoveWindow(1, 999, 999));
        failed += CheckResult(++total, 1, edges.DispatchClickEvent(999, 999));
        failed += CheckResult(++total, -1, edges.DispatchClickEvent(1000, 999));
        failed += CheckResult(++total, -1, edges.DispatchClickEvent(999, 1000));

        // 大数边界与独立实例：坐标与尺寸相加超过 int 时用 long 计算；各实例状态互不影响。
        MultiWindowSystem large = new MultiWindowSystem();
        failed += CheckResult(++total, true, large.CreateWindow(1, 1, 1, Integer.MAX_VALUE, Integer.MAX_VALUE));
        failed += CheckResult(++total, 1, large.DispatchClickEvent(999, 999));
        failed += CheckResult(++total, true, large.MoveWindow(1, 2, 2));
        MultiWindowSystem empty = new MultiWindowSystem();
        failed += CheckResult(++total, -1, empty.DispatchClickEvent(10, 10));
        failed += CheckResult(++total, false, empty.DestroyWindow(1));
        failed += CheckResult(++total, false, empty.MoveWindow(1, 0, 0));
        failed += CheckResult(++total, true, large.DestroyWindow(1));
        failed += CheckResult(++total, -1, large.DispatchClickEvent(999, 999));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 层级是持久状态：创建、移动、点击置顶共用同一个成员 maxLayer。
   highestLayer 只是本次查询的局部结果，两者不要同名，也不要混用。
2. 屏幕相交和点在窗口内是两种不同判断，均注意右、下边界不包含。
3. 先检查移动副本，再修改真实状态，失败操作自然保留旧位置与层级。
4. topwindow 在 Java 版中用列表下标定位 ArrayList 中的窗口；本函数期间不插入、删除窗口，所以下标有效。
   不要把该下标长期保存到对象中，因为后续列表扩容或删除可能让它失效。
5. 当前有 W 个窗口：创建、销毁、移动、点击的时间均为 O(W)，
   系统存储空间 O(W)，除 ArrayList 扩容外每次操作只需 O(1) 辅助空间。
*/
