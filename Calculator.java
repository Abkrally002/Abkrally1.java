import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double noA, noB;
        char operator;
        double result;

        // Input first number
        System.out.print("Enter first number: ");
        noA = input.nextDouble();

        // Input operator
        System.out.print("Enter operator (+, -, *, /): ");
        operator = input.next().charAt(0);

        // Input second number
        System.out.print("Enter second number: ");
        noB = input.nextDouble();

        // Switch case
        switch (operator) {

            case '+':
                result = noA + noB;
                System.out.println("Result = " + result);
                break;

            case '-':
                result = noA - noB;
                System.out.println("Result = " + result);
                break;

            case '*':
                result = noA * noB;
                System.out.println("Result = " + result);
                break;

            case '/':
                if (noB != 0) {
                    result = noA / noB;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        input.close();
    }
}