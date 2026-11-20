import java.util.InputMismatchException;
import java.util.Scanner;

class ExceptionBasics_07 {
    public static int readInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException exception) {
                System.out.println("Invalid integer, try again.");
                scanner.next();
            }
        }
    }

    public static char readOperation(Scanner scanner) {
        while (true) {
            System.out.println("Enter operation (+, -, *, /):");
            String operation = scanner.next();
            if (operation.length() == 1
                    && "+-*/".indexOf(operation.charAt(0)) >= 0) {
                return operation.charAt(0);
            }
            System.out.println("Invalid operation, try again.");
        }
    }

    public static double calculate(int firstNumber, int secondNumber, char operation) {
        if (operation == '+') {
            return firstNumber + secondNumber;
        }
        if (operation == '-') {
            return firstNumber - secondNumber;
        }
        if (operation == '*') {
            return (long) firstNumber * secondNumber;
        }
        if (secondNumber == 0) {
            throw new ArithmeticException("cannot divide by zero");
        }
        return (double) firstNumber / secondNumber;
    }

    public static void printArrayValue(int[] numbers, int index) {
        try {
            System.out.println("array value = " + numbers[index]);
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("index is out of range");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = readInteger(scanner, "Enter first integer:");
        int secondNumber = readInteger(scanner, "Enter second integer:");
        char operation = readOperation(scanner);

        try {
            double result = calculate(firstNumber, secondNumber, operation);
            System.out.println("result = " + result);
        } catch (ArithmeticException exception) {
            System.out.println("calculation failed: " + exception.getMessage());
        } finally {
            System.out.println("calculation finished");
        }

        int[] numbers = {10, 20, 30};
        int index = readInteger(scanner, "Enter array index (0 to 2):");
        printArrayValue(numbers, index);
        scanner.close();
    }
}
