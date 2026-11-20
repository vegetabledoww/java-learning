import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileWordFrequency {
    public static ArrayList<String> readWords(Path inputPath) throws IOException {
        List<String> lines = Files.readAllLines(inputPath, StandardCharsets.UTF_8);
        ArrayList<String> words = new ArrayList<>();
        for (String line : lines) {
            String trimmedLine = line.trim();
            if (!trimmedLine.isEmpty()) {
                String[] lineWords = trimmedLine.split("\\s+");
                for (String word : lineWords) {
                    words.add(word);
                }
            }
        }
        return words;
    }

    public static HashMap<String, Integer> countWords(ArrayList<String> words) {
        HashMap<String, Integer> frequencies = new HashMap<>();
        for (String word : words) {
            int oldCount = frequencies.getOrDefault(word, 0);//按键取值，取不到返回默认值0
            frequencies.put(word, oldCount + 1);//新建或修改键值对
        }
        return frequencies;
    }

    public static ArrayList<String> createReport(HashMap<String, Integer> frequencies) {
        ArrayList<String> reportLines = new ArrayList<>();
        reportLines.add("distinct = " + frequencies.size());
        reportLines.add("frequencies:");
        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            reportLines.add(entry.getKey() + " = " + entry.getValue());
        }
        return reportLines;
    }

    public static void main(String[] args) {
        Path inputPath = Path.of("data", "input.txt");
        Path reportPath = Path.of("data", "report.txt");

        try {
            if (!Files.exists(inputPath)) {
                System.out.println("input file not found: " + inputPath);
                return;
            }

            ArrayList<String> words = readWords(inputPath);
            HashMap<String, Integer> frequencies = countWords(words);
            ArrayList<String> reportLines = createReport(frequencies);
            Files.write(reportPath, reportLines, StandardCharsets.UTF_8);

            System.out.println("words = " + words.size());
            System.out.println("report written to: " + reportPath);
        } catch (IOException exception) {
            System.out.println("file operation failed: " + exception.getMessage());
        }
    }
}
