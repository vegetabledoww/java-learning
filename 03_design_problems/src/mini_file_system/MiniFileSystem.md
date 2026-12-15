# 简易文件系统（目录操作）

> 对应实现：MiniFileSystem.java（自测入口 MiniFileSystemMain.java，78/78 passed）

模拟实现一套简易文件系统，维护一个"当前目录"，支持创建目录/文件、切换目录、删除、列出。
注意：不调用任何操作系统 API，纯内存模拟。

## 接口说明

1. MiniFileSystem()

   初始化，当前目录为根目录 `/`，根目录为空。

2. makeDir(dirName)

   在**当前目录**下创建目录；若与当前目录下已有的文件或目录重名则失败。
   成功 true，重名 false。

3. createFile(fileName)

   在**当前目录**下创建文件；重名规则同上（目录和文件共享一个命名空间）。

4. changeDir(pathName)

   切换当前目录：
   - pathName 为 `""`：不移动，返回 true；
   - 以 `/` 开头为绝对路径（从根开始），否则为相对路径（从当前目录开始）；
   - 路径逐级都是**已存在的目录**才切换成功返回 true，否则返回 false。
   约定：pathName 不含 `.` 与 `..`；末尾可能带一个 `/`（应忽略）；
   路径中间遇到文件或不存在的名字都算失败；**失败时当前目录不许变动**。

5. remove(name)

   删除**当前目录下**名为 name 的文件或目录（name 是单层名字，不是路径）。
   删除目录时递归删除其下所有子目录与文件。存在返回 true，否则 false。

6. listDir()

   返回当前目录的直接子项（不含孙辈）：目录在前、文件在后，各自按字典序升序。

## 关键考点备忘

- 树节点：每个目录一个"名字→子节点"表；文件节点不需要子表
- 重名判定必须目录/文件**统一查同一张表**（分别存两个集合就输了）
- changeDir 先在临时指针上走路径，**全程合法才提交**给 current
- 递归删除：把子树从父表里摘掉即可，无人引用整棵子树自然消失（GC），
  不需要手写递归
- listDir 排序：字典序是逐字符比（"m1" < "m10" < "m2"），和数字大小无关
- 路径切分：`"/a/b".split("/")` 会产生空串段，跳过即可；末尾 `/` 同理自然消化

## 示例一（基础：创建、重名、列出）

输入：

```
makeDir("abc")       // true
createFile("xyz")    // true
makeDir("xyz")       // false，xyz 已被文件占用
listDir()            // ["abc", "xyz"]
```

解释：文件与目录共享同一命名空间，`makeDir("xyz")` 撞上已有文件失败；
listDir 目录在前（abc）、文件在后（xyz）。

## 示例二（切换目录全家桶：相对/绝对/空串/尾斜杠/失败不动）

初始为空系统，依次执行：

```
makeDir("a")             // true
makeDir("b")             // true
changeDir("a")           // true，相对路径：从根进入 a
makeDir("c")             // true，c 建在 a 下面
changeDir("/b")          // true，绝对路径：从 a 直接跳到 b
listDir()                // []，b 是空的，c 不在这里
changeDir("c")           // false，从 b 出发相对找不到 c（c 在 a 下）
changeDir("")            // true，空路径不移动
changeDir("/a/c/")       // true，多级绝对路径，末尾斜杠忽略
changeDir("/")           // true，回到根
listDir()                // ["a", "b"]
```

解释：每步的当前位置：

```
changeDir("a")      根 → /a          （相对）
changeDir("/b")     /a → /b          （绝对从根起算）
changeDir("c")      失败：/b 下没有 c （相对基于当前目录！）
changeDir("/a/c/")  根 → /a/c        （逐段：a 是目录 ✓ c 是目录 ✓，尾斜杠无影响）
```

失败的 `changeDir("c")` 之后 `listDir()` 仍是 `[]`——**切换失败不许挪动当前目录**。

## 示例三（综合：递归删除与重建）

初始为空系统，依次执行：

```
makeDir("data")            // true
changeDir("data")          // true
makeDir("log")             // true，data/log
createFile("a1")           // true，a1 在 data 下（当前目录是 data！）
changeDir("/")             // true
changeDir("data/log")      // true，多级相对
createFile("a2")           // true，a2 在 log 里
listDir()                  // ["a2"]，只列 log 的直接子项，a1 是上一级的
changeDir("/")             // true
remove("data")             // true，data 连同 log、a1、a2 整棵消失
changeDir("data")          // false，证明是递归删除，子项没残留
listDir()                  // []
makeDir("data")            // true，名字已释放，可以重建
createFile("data2")        // true
listDir()                  // ["data", "data2"]，目录在前；remove 的对照见下
remove("nope")             // false，不存在
```

删除前目录树：

```
/
└── data/
    ├── log/
    │   └── a2      （文件）
    └── a1          （文件）
```

`remove("data")` 之后整棵子树消失（无需手写递归，摘掉 data 这一条链即可）；
`createFile("a1")` 时当前目录是 data 而不是 log——**每个操作都作用于"当前目录"**，
这是本题状态机最容易错的地方。

## 函数签名

题面原型：

```cpp
FileSystem();
bool makeDir(string dirName);
bool createFile(string fileName);
bool changeDir(string pathName);
bool remove(string name);
vector<string> listDir();
```

Java 练习骨架（整块复制到新文件即可开练；返回值先给哑值）：

```java
import java.util.ArrayList;
import java.util.List;

public class MiniFileSystem {

    public MiniFileSystem() {
        // TODO：初始化根目录，当前目录指向根
        //       先想清楚：一个"节点"需要存哪些信息？
    }

    public boolean makeDir(String dirName) {
        // TODO：当前目录下建目录；与已有文件或目录重名则 false
        return false;
    }

    public boolean createFile(String fileName) {
        // TODO：当前目录下建文件；重名规则同上
        return false;
    }

    public boolean changeDir(String pathName) {
        // TODO：空路径不动返回 true；绝对/相对路径逐级下钻，
        //       每级都必须是已存在的目录才切换；失败不许动当前目录
        return false;
    }

    public boolean remove(String name) {
        // TODO：删除当前目录下名为 name 的子项（文件/目录皆可），
        //       目录整棵消失；不存在返回 false
        return false;
    }

    public List<String> listDir() {
        // TODO：当前目录直接子项，目录在前文件在后，各自字典序
        return new ArrayList<>();
    }
}
```

来源：模拟设计类练习题