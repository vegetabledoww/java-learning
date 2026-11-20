import java.util.ArrayList;
import java.util.Scanner;

class ArrayListBasics_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();//新建一个 空数组

        System.out.println("Enter initial count (1 to 1000):");
        int count = scanner.nextInt();
        System.out.println("Enter " + count + " integers:");
        for (int index = 0; index < count; index++) {
            numbers.add(scanner.nextInt());
        }
        System.out.println("original = " + numbers);

        System.out.println("Enter one integer to append:");
        numbers.add(scanner.nextInt());
        System.out.println("after add = " + numbers);

        System.out.println("Enter update index and new value:");
        int updateIndex = scanner.nextInt();
        int newValue = scanner.nextInt();
        System.out.println("old value = " + numbers.get(updateIndex));
        numbers.set(updateIndex, newValue);
        System.out.println("after set = " + numbers);

        System.out.println("Enter index to remove:");
        int removeIndex = scanner.nextInt();
        int removedValue = numbers.remove(removeIndex);
        System.out.println("removed value = " + removedValue);
        System.out.println("after remove index = " + numbers);

        System.out.println("Enter value to remove (first occurrence only):");
        int target = scanner.nextInt();
        boolean removed = numbers.remove(Integer.valueOf(target));
        System.out.println("removed by value = " + removed);
        System.out.println("after remove value = " + numbers);

        System.out.println("indexed traversal:");          //下标遍历
        for (int index = 0; index < numbers.size(); index++) {
            System.out.println("index " + index + " = " + numbers.get(index));
            if(index == numbers.size() - 1)
                System.out.println("The numbers is end!");
        }

        long sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("sum = " + sum);
        System.out.println("size = " + numbers.size());
        System.out.println("empty = " + numbers.isEmpty());
        scanner.close();
    }
}
