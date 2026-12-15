import java.util.*;

// 题面：见同目录 MiniFileSystem.md

public class MiniFileSystem {
    // 一个节点 = 一个目录或文件。目录有 children 表（TreeMap 按名字自动升序），
    // 文件没有子项，isDir 用来区分（changeDir 只能进目录、listDir 要分前后）。
    private static class Node {
        boolean isDir;
        Map<String, Node> children = new TreeMap<>();
        Node(boolean isDir) {
            this.isDir = isDir;
        }
    }

    private final Node root = new Node(true); // 根目录
    private Node current = root;              // 当前目录指针

    // 解法：目录和文件共用 children 这一张表，containsKey 一次就完成"重名"判定。
    public boolean makeDir(String dirName) {
        if (current.children.containsKey(dirName)) {//已经存在，直接返回false
            return false;
        }
        current.children.put(dirName, new Node(true));//没有的话标记为有
        return true;
    }

    public boolean createFile(String fileName) {
        if (current.children.containsKey(fileName)) {
            return false;
        }
        current.children.put(fileName, new Node(false));//不能创建同文件名字的目录
        return true;
    }

    // 解法：先在临时指针 target 上逐级下钻，任何一级"不存在或是文件"就失败返回，
    // current 保持不动；全部走通才提交 current = target。
    // split("/") 对 "/a/b/" 会切出空串段，跳过空段就同时消化了开头斜杠和末尾斜杠。
    public boolean changeDir(String pathName) {
        if (pathName.equals("")) {
            return true; // 空路径：不移动，直接成功
        }
        Node target = pathName.startsWith("/") ? root : current;
        for (String seg : pathName.split("/")) {
            if (seg.isEmpty()) {
                continue;
            }
            Node next = target.children.get(seg);
            if (next == null || !next.isDir) {
                return false; // 不存在、或走到文件上，都算切换失败
            }
            target = next;
        }
        current = target;
        return true;
    }

    // 解法：从当前目录的表里摘掉条目即可；整棵子树再没有任何引用，
    // 由 GC 回收，不需要手写递归删除。
    public boolean remove(String name) {
        if (!current.children.containsKey(name)) {
            return false;
        }
        current.children.remove(name);
        return true;
    }

    // 解法：TreeMap 遍历天然按名字升序，一趟分成目录、文件两组，
    // 目录组拼上文件组就是答案。
    public List<String> listDir() {
        List<String> dirs = new ArrayList<>();
        List<String> files = new ArrayList<>();
        for (Map.Entry<String, Node> entry : current.children.entrySet()) {
            if (entry.getValue().isDir) {
                dirs.add(entry.getKey());
            } else {
                files.add(entry.getKey());
            }
        }
        dirs.addAll(files);
        return dirs;
    }
}
