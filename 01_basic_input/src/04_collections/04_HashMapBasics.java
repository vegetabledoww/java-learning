import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class HashMapBasics_04 {
    public static void printScores(HashMap<String, Integer> scores) {
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println("size = " + scores.size());
        System.out.println("empty = " + scores.isEmpty());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> scores = new HashMap<>();

        scores.put("Alice", 80);
        scores.put("Bob", 90);
        scores.put("Carol", 90);
        scores.put("David", 75);
        scores.put("Emma", 88);
        System.out.println("original:");
        printScores(scores);

        System.out.println("Enter name and score to add or update:");
        String updateName = scanner.next();
        int updateScore = scanner.nextInt();
        scores.put(updateName, updateScore);
        System.out.println("after put:");
        printScores(scores);

        System.out.println("Enter name to query:");
        String queryName = scanner.next();
        if (scores.containsKey(queryName)) {//查有此名
            System.out.println("score = " + scores.get(queryName));
        } else {
            System.out.println("student not found");
        }
        System.out.println("score or default = " + scores.getOrDefault(queryName, -1));

        System.out.println("Enter name to remove:");
        String removeName = scanner.next();
        boolean removed = scores.remove(removeName) != null;
        System.out.println("removed = " + removed);
        System.out.println("after remove:");
        printScores(scores);
        scanner.close();
    }
}
