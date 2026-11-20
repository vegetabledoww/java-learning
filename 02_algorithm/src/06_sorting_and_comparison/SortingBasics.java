import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * 算法第 06 课：Java lambda 自定义排序。
 * 输入均非 null，元素非 null，学生行至少包含 [分数, 年龄]。
 * 辅助方法返回排序副本，不改变传入容器的顺序。
 * 运行 main 即可，不需要输入。
 */
public class SortingBasics {
    public static Integer[] sortDescending(Integer[] numbers) {
        Integer[] copy = numbers.clone();
        Arrays.sort(copy, (a, b) -> Integer.compare(b, a));
        return copy;
    }

    // 长度升序，同长时按字符串自然顺序。
    public static String[] sortByLength(String[] words) {
        String[] copy = words.clone();
        Arrays.sort(copy, (a, b) -> {
            int lengthOrder = Integer.compare(a.length(), b.length());
            if (lengthOrder != 0) {
                return lengthOrder;
            }
            return a.compareTo(b);
        });
        return copy;
    }

    // 每行 [分数, 年龄]：分数降序，同分时年龄升序。
    public static int[][] sortStudents(int[][] students) {
        // 只调整行顺序、不改行内元素，因此复制外层就足够。
        int[][] copy = students.clone();
        Arrays.sort(copy, (a, b) -> {
            int scoreOrder = Integer.compare(b[0], a[0]);
            if (scoreOrder != 0) {
                return scoreOrder;
            }
            return Integer.compare(a[1], b[1]);
        });
        return copy;
    }

    public static List<Integer> sortListDescending(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        copy.sort((a, b) -> Integer.compare(b, a));
        return copy;
    }

    public static void main(String[] args) {
        int[] basic = {3, 1, 5, 2};
        Arrays.sort(basic); // int[] 默认升序，不能传自定义比较器。
        System.out.println("int[] ascending = " + Arrays.toString(basic));

        Integer[] numbers = {3, 1, 5, 2};
        System.out.println("Integer[] descending = " + Arrays.toString(sortDescending(numbers)));
        System.out.println("original numbers = " + Arrays.toString(numbers));

        String[] words = {"banana", "fig", "pear", "kiwi", "apple"};
        System.out.println("words by length, then text = " + Arrays.toString(sortByLength(words)));

        int[][] students = {{90, 20}, {85, 18}, {90, 19}, {85, 17}};
        System.out.println("students by score desc, age asc = " + Arrays.deepToString(sortStudents(students)));
        System.out.println("original students = " + Arrays.deepToString(students));

        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 5, 2));
        System.out.println("List descending = " + sortListDescending(list));

        Integer[] extremes = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        System.out.println("extreme values descending = " + Arrays.toString(sortDescending(extremes)));
    }
}
