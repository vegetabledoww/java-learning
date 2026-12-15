// 题面：见同目录 MiniFileSystem.md
// 手敲练习：把实现填进下面六个方法，验收标准是 DoMiniFileSystemMain 显示 78/78 passed
// 对答案：看同目录 MiniFileSystem.java（参考解）

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class DoMiniFileSystem {
        //先想清楚：一个"节点"需要存哪些信息？目录和文件怎么区分？
        //一个节点 = 一个目录或文件。目录有children表
        //文件没有子项，isDir 用来区别是目录还是文件（changeDir只能进目录、listDir要分前后）
    private static class Node {
        boolean isDir;
        Map<String, Node>children = new TreeMap<>();
        Node(boolean isDir){
            this.isDir = isDir;
        }
    }
    private final Node root = new Node(true);//true就是指当前是目录不是文件
    private Node current = root;//当前的指针从根目录开始，向下递归查询
    //目录和文件共用children一张表，containkey一次就完成重名的判定
    public boolean makeDir(String dirName) {
        if (current.children.containsKey(dirName)) {
            return false;
        }
        current.children.put(dirName, new Node(true));//新建一个目录
        return true;
    }
    //创建一个文件
    public boolean createFile(String fileName) {
        if (current.children.containsKey(fileName)) {
            return false;
        }
        current.children.put(fileName, new Node(false));//新建一个文件
        return true;
    }

    public boolean changeDir(String pathName) {        // TODO：空路径不移动返回 true；
        //       以 / 开头从根走，否则从当前目录走，逐级都必须是已存在的目录；
        //       中途失败返回 false，且当前目录不许变动
        if (pathName.equals("")) {
            return true;//空路径，不移动，直接成功
        }
        Node target = pathName.startsWith("/") ? root : current;
        for(String seg : pathName.split("/"))//以'/'为分隔符进行分割
        {
            if (seg.isEmpty()) {
                continue;
            }
            Node next = target.children.get(seg);//next为当前的下一个
            if(next == null || !next.isDir)//不存在或者走到文件上都算失败
                return false;
            target = next;
        }
        current = target;
        return true;
    }

    public boolean remove(String name) {
        //不存在返回 false
        if (!current.children.containsKey(name)) {
            return false;
        }
        current.children.remove(name);
        return true;
    }

    public List<String> listDir() {
        List<String>dirs = new ArrayList<>();
        List<String>files = new ArrayList<>();
        for(Map.Entry<String, Node>entry : current.children.entrySet())
        {
            if (entry.getValue().isDir) {
                dirs.add(entry.getKey());
            }else{
                files.add(entry.getKey());
            }
        }
        dirs.addAll(files);//所有的文件都要排在目录后面
        return dirs;
    }
}
