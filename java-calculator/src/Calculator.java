import java.util.Scanner;

public class Calculator {
    public static double add(double first, double second) {
        return first + second;
    }
    public static double subtract(double first, double second) {
        return first - second;
    }
    public static double multiply(double first, double second) {
        return first * second;
    }
    public static double divide(double first, double second) {
        if (second == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return first / second;
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an operation (+, -, *, /): ");
            String operation = scanner.next();
            System.out.print("Enter the first number: ");
            double first = scanner.nextDouble();
            System.out.print("Enter the second number: ");
            double second = scanner.nextDouble();

            double result;
            switch (operation) {
                case "+":
                    result = add(first, second);
                    break;
                case "-":
                    result = subtract(first, second);
                    break;
                case "*":
                    result = multiply(first, second);
                    break;
                case "/":
                    result = divide(first, second);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operation: " + operation);
            }

            System.out.println("Result: " + result);
        } catch (IllegalArgumentException exception) {
            System.err.println("Error: " + exception.getMessage());
            System.exit(1);
        }
    }
}
