# 简易文件系统

> 对应实现：SimpleFileSystem.java（main 自带测试，16/16 passed）

实现一个简易文件系统。系统中只管理目录之间的继承关系，并维护一个“当前目录”。
系统初始位于空的虚拟根目录，根目录本身没有目录编号。

目录路径使用连字符 '-' 连接。例如，目录 6 是目录 5 的子目录，目录 7 又是
目录 6 的子目录，那么目录 7 的完整路径表示为 "5-6-7"。

## 需要实现以下四个接口

1. SimpleFileSystem()
   初始化文件系统。此时系统中没有任何目录，当前目录为虚拟根目录。

2. string Enter(int dirId, bool inherit)
   创建编号为 dirId 的新目录，并进入该目录。

   - inherit 为 true：在当前目录下创建新目录，新目录继承当前目录的完整路径；
   - inherit 为 false：在虚拟根目录下创建一条新的独立目录分支；
   - 当当前目录为虚拟根目录时，inherit 为 true 和 false 的效果相同；
   - 创建新的根级分支时，系统中原有的其他目录和分支仍然保留；
   - 返回进入新目录后的完整路径。

3. string show(const string &content)
   返回“当前目录完整路径 + ": " + content”，中间使用英文冒号和一个空格。
   例如当前路径为 "5-6-7" 时，show("jzq") 返回 "5-6-7: jzq"。
   如果当前目录为虚拟根目录，则直接返回 content。

4. string leave(int dirId)
   删除编号为 dirId 的目录以及它的所有后代，并返回删除后的当前目录路径。

   - 如果当前目录位于被删除的子树中，当前目录退回到 dirId 的父目录；
   - 如果删除的是另一条非当前分支，当前目录保持不变；
   - 如果 dirId 不存在，不执行删除，直接返回当前目录路径；
   - 如果删除后当前目录回到虚拟根目录，返回空字符串 ""。

题目保证所有传给 Enter 的 dirId 都是正整数，并且在所有 Enter 调用中均不重复。

## 示例一

输入：

```
SimpleFileSystem fileSystem;
fileSystem.Enter(5, true);
fileSystem.Enter(6, true);
fileSystem.Enter(7, true);
fileSystem.show("jzq");
fileSystem.leave(6);
fileSystem.show("zm");
```

输出：

```
"5"
"5-6"
"5-6-7"
"5-6-7: jzq"
"5"
"5: zm"
```

解释：目录 5、6、7 依次形成继承链。删除目录 6 时，它的后代目录 7 也被删除，
当前目录退回到目录 5。

## 示例二

输入：

```
SimpleFileSystem fileSystem;
fileSystem.Enter(5, true);
fileSystem.Enter(6, true);
fileSystem.Enter(8, false);
fileSystem.Enter(9, true);
fileSystem.leave(5);
fileSystem.show("abc");
```

输出：

```
"5"
"5-6"
"8"
"8-9"
"8-9"
"8-9: abc"
```

解释：Enter(8, false) 在根目录下创建了独立分支 8-9，但原来的 5-6 分支仍被保存。
leave(5) 会删除整个 5-6 分支，因为当前目录位于 8-9，所以当前目录不受影响。

来源：D:\Code\C++code\05_design_problems\simple_file_system（C++ 原题，已忠实移植为 Java）
