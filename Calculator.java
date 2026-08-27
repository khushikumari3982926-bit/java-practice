import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        System.out.println("=================================");
        System.out.println("      SIMPLE JAVA CALCULATOR     ");
        System.out.println("=================================");

        while (keepRunning) {
            System.out.print("\nEnter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter an operator (+, -, *, /, %): ");
            char operator = scanner.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            System.out.print("Java Git Practice");

            double result = 0;
            boolean validOperation = true;

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed!");
                        validOperation = false;
                    } else {
                        result = num1 / num2;
                    }
                    break;
                case '%':
                    if (num2 == 0) {
                        System.out.println("Error: Modulo by zero is not allowed!");
                        validOperation = false;
                    } else {
                        result = num1 % num2;
                    }
                    break;
                default:
                    System.out.println("Error: Invalid operator entered!");
                    validOperation = false;
                    break;
            }

            if (validOperation) {
                System.out.println("---------------------------------");
                System.out.println("Result: " + num1 + " " + operator + " " + num2 + " = " + result);
                System.out.println("---------------------------------");
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String choice = scanner.next();
            if (choice.equalsIgnoreCase("no") || choice.equalsIgnoreCase("n")) {
                keepRunning = false;
                System.out.println("\nThank you for using Calculator! Goodbye.");
            }
        }

        scanner.close();
    }
}
