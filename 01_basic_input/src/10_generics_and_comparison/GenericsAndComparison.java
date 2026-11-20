import java.util.Arrays;
import java.util.Comparator;

class ScoreRecord implements Comparable<ScoreRecord> {
    private final String name;
    private final int score;

    public ScoreRecord(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public int compareTo(ScoreRecord other) {
        return Integer.compare(score, other.score);
    }

    @Override
    public String toString() {
        return name + " = " + score;
    }
}

class NameComparator implements Comparator<ScoreRecord> {
    @Override
    public int compare(ScoreRecord first, ScoreRecord second) {
        return first.getName().compareTo(second.getName());
    }
}

class ScoreDescendingComparator implements Comparator<ScoreRecord> {
    @Override
    public int compare(ScoreRecord first, ScoreRecord second) {
        return Integer.compare(second.getScore(), first.getScore());//先比较第二个值，后比较第一个
    }
}

public class GenericsAndComparison {
    public static <T> void printArray(T[] values) {
        for (T value : values) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {
        ScoreRecord[] records = {
                new ScoreRecord("Carol", 76),
                new ScoreRecord("Alice", 90),
                new ScoreRecord("Bob", 85)
        };

        System.out.println("original:");
        printArray(records);

        Arrays.sort(records);
        System.out.println("sorted by natural score:");
        printArray(records);

        Arrays.sort(records, new ScoreDescendingComparator());
        System.out.println("sorted by score descending:");
        printArray(records);

        Arrays.sort(records, new NameComparator());
        System.out.println("sorted by name:");
        printArray(records);
    }
}
