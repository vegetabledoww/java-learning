import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 题面：见同目录 LogSystem.md

public class LogSystem {
    // 每条日志的全局记录：所属文件编号、模块编号、文件内索引、日志长度。
    private record LogRecord(int fileId, int moduleId, int index, int length) {
    }

    // 文件当前状态：所属模块编号、文件当前长度、下一条日志的索引。
    private static final class FileState {
        int moduleId;  // 该文件所属模块编号
        int length;    // 文件当前长度
        int nextIndex; // 下一条写入日志的索引（从 1 开始）

        FileState(int moduleId, int length, int nextIndex) {
            this.moduleId = moduleId;
            this.length = length;
            this.nextIndex = nextIndex;
        }
    }

    // Query 返回的一条日志：模块编号、文件内日志索引、累计到本条时的文件长度。
    public record LogEntry(int moduleId, int index, int fileLength) {
    }

    private final int maxFileLength;   // 单个日志文件允许的最大长度
    private final long maxTotalLength; // 系统内所有日志允许的最大总长度
    private long totalLength;          // 当前所有日志的总长度
    private int nextFileId;            // 下一个可分配的文件编号（从 1 开始）

    // 模块编号 -> 该模块当前写入的文件编号。
    private final Map<Integer, Integer> currentFileByModule = new HashMap<>();
    // 文件编号 -> 文件当前状态。
    private final Map<Integer, FileState> files = new HashMap<>();
    // 队首始终是系统中最早写入且尚未删除的日志。
    private final Deque<LogRecord> logQueue = new ArrayDeque<>();

    // 构造日志系统：保存单文件上限和总长度上限，并初始化为空系统。
    public LogSystem(int maxFileLength, int maxTotalLength) {
        this.maxFileLength = maxFileLength;
        this.maxTotalLength = maxTotalLength;
        this.totalLength = 0;
        this.nextFileId = 1;
    }

    // 解法：为指定模块创建一个空日志文件，并把它设置为该模块的当前文件。
    // 返回系统内部唯一的 fileId，用于区分同一模块先后创建的多个文件。
    private int CreateFile(int moduleId) {
        int fileId = nextFileId++;
        files.put(fileId, new FileState(moduleId, 0, 1));
        currentFileByModule.put(moduleId, fileId);
        return fileId;
    }

    // 解法：当日志总长度超过上限时，按照全局写入顺序逐条淘汰最早的日志。
    // 淘汰时同步扣减总长度和所属文件长度；文件变空后还要删除文件状态。
    private void RemoveOldestLogs() {
        while (totalLength > maxTotalLength && !logQueue.isEmpty()) {
            LogRecord oldest = logQueue.pollFirst();
            totalLength -= oldest.length();

            FileState fileState = files.get(oldest.fileId());
            if (fileState == null) {
                continue;
            }

            fileState.length -= oldest.length();
            if (fileState.length != 0) {
                continue;
            }

            // 只有被删空的是该模块当前文件时，才清除当前文件记录。
            Integer currentFileId = currentFileByModule.get(oldest.moduleId());
            if (currentFileId != null && currentFileId == oldest.fileId()) {
                currentFileByModule.remove(oldest.moduleId());
            }
            files.remove(oldest.fileId());
        }
    }

    // 解法：向 moduleId 模块写入一条长度为 length 的日志。
    // 当前文件放不下时会创建新文件；写入后还会触发全局旧日志淘汰。
    // 返回本次写入所在文件淘汰后的实际长度；length 非法时返回 -1。
    public int WriteLog(int moduleId, int length) {
        if (length <= 0 || length > maxFileLength) {
            return -1;
        }

        int fileId;
        Integer moduleFileId = currentFileByModule.get(moduleId);
        if (moduleFileId == null) {
            fileId = CreateFile(moduleId);
        } else {
            fileId = moduleFileId;
            FileState currentFile = files.get(fileId);
            if ((long) currentFile.length + length > maxFileLength) {
                fileId = CreateFile(moduleId);
            }
        }

        FileState file = files.get(fileId);
        int index = file.nextIndex++;
        file.length += length;
        totalLength += length;
        logQueue.addLast(new LogRecord(fileId, moduleId, index, length));

        RemoveOldestLogs();
        return files.get(fileId).length;
    }

    // 解法：按全局写入顺序查询所有尚未被淘汰的日志。
    // 每条 LogEntry 依次保存：模块编号、文件内日志索引、累计到本条时的文件长度。
    public List<LogEntry> Query() {
        List<LogEntry> result = new ArrayList<>();
        Map<Integer, Integer> lengthByFile = new HashMap<>();

        for (LogRecord log : logQueue) {
            lengthByFile.merge(log.fileId(), log.length(), Integer::sum);
            result.add(new LogEntry(log.moduleId(), log.index(), lengthByFile.get(log.fileId())));
        }
        return result;
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckCase(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面样例和边界测试，并汇总失败数量。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 题面示例一：测试同文件累加和超过单文件上限后新建文件。
        LogSystem example1 = new LogSystem(10, 100);
        List<Integer> writeResults1 = new ArrayList<>();
        writeResults1.add(example1.WriteLog(101, 2));
        writeResults1.add(example1.WriteLog(102, 5));
        writeResults1.add(example1.WriteLog(101, 5));
        writeResults1.add(example1.WriteLog(101, 5));
        writeResults1.add(example1.WriteLog(103, 5));
        List<LogEntry> expectedLogs1 = List.of(
                new LogEntry(101, 1, 2), new LogEntry(102, 1, 5), new LogEntry(101, 2, 7),
                new LogEntry(101, 1, 5), new LogEntry(103, 1, 5));
        failed += CheckCase(++total, List.of(2, 5, 7, 5, 5), writeResults1);
        failed += CheckCase(++total, expectedLogs1, example1.Query());

        // 题面示例二：淘汰的是最早的一条日志，不是整个文件。
        LogSystem example2 = new LogSystem(10, 12);
        List<Integer> writeResults2 = new ArrayList<>();
        writeResults2.add(example2.WriteLog(1, 4));
        writeResults2.add(example2.WriteLog(2, 5));
        writeResults2.add(example2.WriteLog(1, 3));
        writeResults2.add(example2.WriteLog(2, 4));
        List<LogEntry> expectedLogs2 = List.of(
                new LogEntry(2, 1, 5), new LogEntry(1, 2, 3), new LogEntry(2, 2, 9));
        failed += CheckCase(++total, List.of(4, 5, 7, 9), writeResults2);
        failed += CheckCase(++total, expectedLogs2, example2.Query());

        // 边界：文件被删空后，同一模块再次写入时 index 从 1 重新开始。
        LogSystem emptyFileCase = new LogSystem(6, 6);
        emptyFileCase.WriteLog(1, 4);
        emptyFileCase.WriteLog(2, 3);
        emptyFileCase.WriteLog(1, 2);
        List<LogEntry> expectedAfterEmpty = List.of(
                new LogEntry(2, 1, 3), new LogEntry(1, 1, 2));
        failed += CheckCase(++total, expectedAfterEmpty, emptyFileCase.Query());

        // 边界：恰好达到上限仍使用原文件，再多写一条才创建新文件。
        LogSystem exactLimitCase = new LogSystem(5, 20);
        List<Integer> exactResults = new ArrayList<>();
        exactResults.add(exactLimitCase.WriteLog(7, 2));
        exactResults.add(exactLimitCase.WriteLog(7, 3));
        exactResults.add(exactLimitCase.WriteLog(7, 1));
        List<LogEntry> expectedExactLogs = List.of(
                new LogEntry(7, 1, 2), new LogEntry(7, 2, 5), new LogEntry(7, 1, 1));
        failed += CheckCase(++total, List.of(2, 5, 1), exactResults);
        failed += CheckCase(++total, expectedExactLogs, exactLimitCase.Query());

        // 边界：淘汰同一当前文件中的旧日志后，文件继续使用且 index 不重置。
        LogSystem sameFileEvictionCase = new LogSystem(10, 10);
        List<Integer> sameFileResults = new ArrayList<>();
        sameFileResults.add(sameFileEvictionCase.WriteLog(1, 4));
        sameFileResults.add(sameFileEvictionCase.WriteLog(2, 3));
        sameFileResults.add(sameFileEvictionCase.WriteLog(1, 4));
        sameFileResults.add(sameFileEvictionCase.WriteLog(1, 6));
        List<LogEntry> expectedSameFileLogs = List.of(
                new LogEntry(1, 2, 4), new LogEntry(1, 3, 10));
        failed += CheckCase(++total, List.of(4, 3, 4, 10), sameFileResults);
        failed += CheckCase(++total, expectedSameFileLogs, sameFileEvictionCase.Query());

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 用 ArrayDeque 保存全局写入顺序，超过总容量时从队首逐条淘汰最早日志。
2. moduleId 只能找到模块，额外的 fileId 才能区分同一模块先后创建的多个文件。
3. 删除日志时必须同步维护总长度、文件长度和模块当前文件三个状态。
4. 单次 WriteLog 的均摊时间复杂度为 O(1)，因为每条日志最多入队、出队各一次；
   Query 的时间复杂度和返回结果数量均为 O(n)，系统额外空间复杂度为 O(n)。
*/
