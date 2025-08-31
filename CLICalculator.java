import java.util.Scanner;

public class CLICalculator {
    public static void main(String[] args) {
        double num1, num2, result = 0;
        String operator;
        boolean valid = true;

        if (args.length == 3) {
            // ✅ Case 1: Use command-line arguments
            try {
                num1 = Double.parseDouble(args[0]);
                operator = args[1];
                num2 = Double.parseDouble(args[2]);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please provide valid numeric values.");
                return;
            }
        } else {
            // ✅ Case 2: Interactive mode
            Scanner sc = new Scanner(System.in);

            try {
                System.out.print("Enter first number: ");
                num1 = sc.nextDouble();

                System.out.print("Enter operator (+, -, *, /): ");
                operator = sc.next();

                System.out.print("Enter second number: ");
                num2 = sc.nextDouble();
            } catch (Exception e) {
                System.out.println("Error: Invalid input.");
                return;
            }
        }

        // Perform calculation
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Error: Invalid operator. Use +, -, *, /");
                valid = false;
        }

        if (valid) {
            System.out.println("Result: " + result);
        }
    }
}
