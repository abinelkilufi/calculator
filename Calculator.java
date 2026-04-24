import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== CALCULATOR ===");

        System.out.print("Weka namba ya kwanza: ");
        double num1 = input.nextDouble();

        System.out.print("Weka operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        System.out.print("Weka namba ya pili: ");
        double num2 = input.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Jibu: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Jibu: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Jibu: " + result);
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Huwezi kugawa kwa sifuri!");
                } else {
                    result = num1 / num2;
                    System.out.println("Jibu: " + result);
                }
                break;

            default:
                System.out.println("Operator si sahihi!");
        }

        input.close();
    }
}