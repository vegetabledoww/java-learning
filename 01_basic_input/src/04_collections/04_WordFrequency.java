import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class WordFrequency_04 {
    public static HashMap<String, Integer> countWords(ArrayList<String> words) {
        HashMap<String, Integer> frequencies = new HashMap<>();
        for (String word : words) {
            int oldCount = frequencies.getOrDefault(word, 0);
            frequencies.put(word, oldCount + 1);
        }
        return frequencies;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<>();

        System.out.println("Enter word count (0 to 1000):");
        int count = scanner.nextInt();
        System.out.println("Enter " + count + " words:");
        for (int index = 0; index < count; index++) {
            words.add(scanner.next());
        }

        HashMap<String, Integer> frequencies = countWords(words);
        System.out.println("words = " + words);
        System.out.println("distinct = " + frequencies.size());
        System.out.println("frequencies:");
        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
