# 第八课：文件读写与词频报告

## 1. 这一课学什么？

继续使用 `D:\JavaLearning\01_basic_input`，不新建项目，不改动前七课代码。

| 内容 | 文件 | 重点 |
|---|---|---|
| 文件读写程序 | `src/08_file_io/FileWordFrequency.java` | `Path`、`Files`、UTF-8、`IOException` |
| 输入文件 | `data/input.txt` | 待读取的单词 |
| 输出文件 | `data/report.txt` | 程序自动生成的统计报告 |

前一课学习了异常处理。这一课把异常处理应用到文件操作中，并复用第四课的 `ArrayList` 和 `HashMap` 完成词频统计。

前面资料：[第四课](04_collections_basics.md)、[第七课](07_exception_handling.md)。

本课先处理 UTF-8 文本文件，不讲二进制文件、对象序列化和数据库。

## 2. Path：表示文件路径

程序使用：

```java
Path inputPath = Path.of("data", "input.txt");
Path reportPath = Path.of("data", "report.txt");
```

这里的 `data/input.txt` 是相对路径。IDEA 运行 Java 程序时，通常以项目根目录 `D:\JavaLearning\01_basic_input` 作为工作目录，所以它指向：

```text
D:\JavaLearning\01_basic_input\data\input.txt
```

使用 `Path.of` 拼接路径，比手动把多个字符串和反斜杠拼在一起更清楚，也更容易跨平台。

## 3. Files：读取和写入

读取全部文本行：

```java
List<String> lines = Files.readAllLines(inputPath, StandardCharsets.UTF_8);
```

第二个参数明确指定 UTF-8，避免中文或其他文字在不同系统默认编码下出现乱码。

写入报告：

```java
Files.write(reportPath, reportLines, StandardCharsets.UTF_8);
```

如果目标文件不存在，`Files.write` 会创建它；如果已经存在，会覆盖原内容。本课每次运行都重新生成完整报告。

## 4. IOException 和 throws

文件可能不存在、没有权限，或者读取过程中发生系统错误，所以 `readWords` 声明：

```java
public static ArrayList<String> readWords(Path inputPath) throws IOException
```

`throws IOException` 表示这个方法可能把文件异常交给调用者处理。`main` 用 `try-catch` 接住它：

```java
try {
    ArrayList<String> words = readWords(inputPath);
    // 继续处理
} catch (IOException exception) {
    System.out.println("file operation failed: " + exception.getMessage());
}
```

这和第七课的 `throw` 不同：`throws` 写在方法声明上，是提前说明可能出现的异常；`throw` 是运行到某一行时主动抛出一个异常对象。

`IOException` 是受检异常。Java 编译器要求我们捕获它，或者在当前方法上继续写 `throws IOException`。本课选择在 `main` 统一处理，让程序给出提示后结束。

## 5. 从文本行提取单词

`readWords` 逐行读取文件：

```java
String trimmedLine = line.trim();
if (!trimmedLine.isEmpty()) {
    String[] lineWords = trimmedLine.split("\\s+");
}
```

处理过程是：

1. `trim()` 去掉一行两端的空白。
2. 空行不产生单词。
3. `split("\\s+")` 按一个或多个空白分隔单词。
4. 把这一行的单词依次加入 `ArrayList<String>`。

本课的单词规则是：空白负责分隔，大小写敏感，标点不自动删除。例如 `java` 和 `Java` 是两个键，`java,` 也和 `java` 不同。

## 6. 统计并生成报告

统计逻辑和第四课的 `WordFrequency` 相同：

```java
for (String word : words) {
    int oldCount = frequencies.getOrDefault(word, 0);
    frequencies.put(word, oldCount + 1);
}
```

`createReport` 把统计结果转换成可以写入文件的字符串列表。`HashMap` 不保证遍历顺序，所以报告中各单词的顺序可能变化，但每个单词对应的次数应该正确。

## 7. 在 IDEA 中运行

在 IDEA 中打开 `D:\JavaLearning\01_basic_input`，确认项目根目录下有 `data/input.txt`。在 `src/08_file_io` 中打开 `FileWordFrequency.java`，点击 `main` 左侧的绿色三角，选择运行 `FileWordFrequency.main()`。

运行成功后，Run 控制台会显示类似：

```text
words = 6
report written to: data\report.txt
```

然后在项目的 `data` 文件夹中打开自动生成的 `report.txt`，内容类似：

```text
distinct = 3
frequencies:
java = 3
cpp = 2
python = 1
```

`HashMap` 的遍历顺序不固定，因此三种单词的排列顺序可能不同。

如果提示找不到输入文件，先确认 IDEA 的运行工作目录是 `D:\JavaLearning\01_basic_input`，并确认文件名是 `input.txt`，而不是 `input.txt.txt`。

## 8. 动手练习

1. 在 `input.txt` 中加入中文单词，观察 UTF-8 读取和写入是否正常。
2. 让报告额外输出单词总数和不同单词数。
3. 修改程序，使报告写入 `data/report_copy.txt`，不要覆盖原报告。
4. 思考为什么 `Files.readAllLines` 适合小文件，而不一定适合非常大的文件。
5. 尝试删除 `data/input.txt` 后运行，观察 `Files.exists` 的作用。

学完后应该能解释：相对路径相对于什么目录？为什么要指定 UTF-8？`throws IOException` 表示什么？为什么文件操作通常需要 `try-catch`？
