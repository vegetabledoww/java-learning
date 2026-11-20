import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 题面：见同目录 SimpleFileSystem.md

public class SimpleFileSystem {
    // 目录节点：父目录编号和直接子目录编号列表。
    private static final class DirectoryNode {
        int parentId;                                     // 父目录编号，-1 表示根级目录
        final List<Integer> children = new ArrayList<>(); // 直接子目录编号列表

        DirectoryNode(int parentId) {
            this.parentId = parentId;
        }
    }

    // -1 表示没有编号的虚拟根目录。
    private int currentDirId;
    // 目录编号 -> 目录节点。
    private final Map<Integer, DirectoryNode> directories = new HashMap<>();

    // 构造器：初始化为空文件系统，当前目录指向虚拟根目录。
    public SimpleFileSystem() {
        this.currentDirId = -1;
    }

    // 解法：根据当前目录不断寻找父目录，并拼接出从根到当前目录的完整路径。
    private String GetCurrentPath() {
        List<Integer> path = new ArrayList<>();
        int dirId = currentDirId;

        while (dirId != -1) {
            path.add(dirId);
            dirId = directories.get(dirId).parentId;
        }

        Collections.reverse(path);

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i != 0) {
                result.append('-');
            }
            result.append(path.get(i));
        }
        return result.toString();
    }

    // 解法：判断当前目录是否等于 dirId，或者是否位于 dirId 的后代中。
    private boolean CurrentDirectoryWillBeDeleted(int dirId) {
        int current = currentDirId;
        while (current != -1) {
            if (current == dirId) {
                return true;
            }
            current = directories.get(current).parentId;
        }
        return false;
    }

    // 解法：递归删除指定目录及其所有后代。
    private void DeleteSubtree(int dirId) {
        // 拷贝一份孩子列表，与 C++ 按值拷贝的行为一致。
        List<Integer> children = new ArrayList<>(directories.get(dirId).children);
        for (int childId : children) {
            DeleteSubtree(childId);
        }
        directories.remove(dirId);
    }

    // 解法：创建并进入新目录。inherit 决定新目录继承当前目录，还是另起根级分支。
    public String Enter(int dirId, boolean inherit) {
        int parentId = inherit ? currentDirId : -1;
        directories.put(dirId, new DirectoryNode(parentId));

        if (parentId != -1) {
            directories.get(parentId).children.add(dirId);
        }

        currentDirId = dirId;
        return GetCurrentPath();
    }

    // 解法：在当前完整路径后显示给定内容；位于虚拟根目录时只返回内容。
    public String show(String content) {
        String currentPath = GetCurrentPath();
        if (currentPath.isEmpty()) {
            return content;
        }
        return currentPath + ": " + content;
    }

    // 解法：删除指定目录及其所有后代，并返回操作完成后的当前目录路径。
    public String leave(int dirId) {
        DirectoryNode target = directories.get(dirId);
        if (target == null) {
            return GetCurrentPath();
        }

        int parentId = target.parentId;
        boolean currentWillBeDeleted = CurrentDirectoryWillBeDeleted(dirId);

        // 从父目录的孩子列表中断开 dirId；根级目录没有真实父节点，无需处理。
        if (parentId != -1) {
            List<Integer> siblings = directories.get(parentId).children;
            siblings.remove(Integer.valueOf(dirId));
        }

        DeleteSubtree(dirId);
        if (currentWillBeDeleted) {
            currentDirId = parentId;
        }

        return GetCurrentPath();
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckResult(int caseNo, String expected, String actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = \"" + expected
                + "\", actual = \"" + actual + "\", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面中的两个样例和删除边界测试。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        SimpleFileSystem example1 = new SimpleFileSystem();
        failed += CheckResult(++total, "5", example1.Enter(5, true));
        failed += CheckResult(++total, "5-6", example1.Enter(6, true));
        failed += CheckResult(++total, "5-6-7", example1.Enter(7, true));
        failed += CheckResult(++total, "5-6-7: jzq", example1.show("jzq"));
        failed += CheckResult(++total, "5", example1.leave(6));
        failed += CheckResult(++total, "5: zm", example1.show("zm"));

        SimpleFileSystem example2 = new SimpleFileSystem();
        failed += CheckResult(++total, "5", example2.Enter(5, true));
        failed += CheckResult(++total, "5-6", example2.Enter(6, true));
        failed += CheckResult(++total, "8", example2.Enter(8, false));
        failed += CheckResult(++total, "8-9", example2.Enter(9, true));
        failed += CheckResult(++total, "8-9", example2.leave(5));
        failed += CheckResult(++total, "8-9: abc", example2.show("abc"));

        // 删除当前目录的祖先后退回其父目录；删除不存在的目录不改变当前路径。
        SimpleFileSystem boundaryCase = new SimpleFileSystem();
        boundaryCase.Enter(10, false);
        boundaryCase.Enter(11, true);
        boundaryCase.Enter(12, true);
        failed += CheckResult(++total, "10", boundaryCase.leave(11));
        failed += CheckResult(++total, "10", boundaryCase.leave(99));
        failed += CheckResult(++total, "", boundaryCase.leave(10));
        failed += CheckResult(++total, "root", boundaryCase.show("root"));

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 多个根级目录组成“森林”；每个目录保存父目录和直接子目录。
2. currentDirId 记录当前目录，沿 parentId 向上可以恢复完整路径。
3. 删除目录时需要递归删除整棵子树，并判断当前目录是否也会被删除。
4. 设目录总数为 n、当前路径高度为 h、被删子树大小为 k、目标目录的兄弟数为 d：
   Enter 和 show 的时间复杂度为 O(h)，leave 的时间复杂度为 O(h + k + d)，
   整个系统的空间复杂度为 O(n)。
*/
