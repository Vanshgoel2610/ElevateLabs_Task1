package ElevateLabs;

import java.util.Scanner;

public class Task1 {

    // Addition of two numbers
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction of two numbers
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication of two numbers
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Division of two numbers
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n--- Java Console Calculator ---");
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter an operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result;

            switch (operator) {
                case '+': result = add(num1, num2); break;
                case '-': result = subtract(num1, num2); break;
                case '*': result = multiply(num1, num2); break;
                case '/': result = divide(num1, num2); break;
                default:
                    System.out.println("Invalid operator!");
                    continue;
            }

            System.out.println("Result: " + result);

            System.out.print("Do you want to perform another calculation? (yes/no): ");
            String choice = scanner.next();
            if (!choice.equalsIgnoreCase("yes")) {
                keepRunning = false;
            }
        }

        scanner.close();
        System.out.println("Calculator closed. Goodbye!");
    }
}