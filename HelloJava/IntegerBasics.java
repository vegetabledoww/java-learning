import java.util.Scanner;

public class IntegerBasics {
    public static long add(int firstNumber, int secondNumber) {
        return (long) firstNumber + secondNumber;
    }

    public static int findMax(int firstNumber, int secondNumber) {
        if (firstNumber >= secondNumber) {
            return firstNumber;
        }
        return secondNumber;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        long sum = add(firstNumber, secondNumber);
        int maximum = findMax(firstNumber, secondNumber);
        System.out.println("sum = " + sum);
        System.out.println("max = " + maximum);
        scanner.close();
    }
}
