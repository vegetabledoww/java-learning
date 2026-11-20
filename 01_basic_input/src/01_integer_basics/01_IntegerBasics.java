import java.util.Scanner;

class IntegerBasics_01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        long sum = firstNumber + secondNumber;
        int maximum = Math.max(firstNumber, secondNumber);
        System.out.println("sum = " + sum);
        System.out.println("max = " + maximum);
        scanner.close();
    }
}
