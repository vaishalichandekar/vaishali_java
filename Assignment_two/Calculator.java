import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Number: - ");
        double num1 = sc.nextInt();
        System.out.print("Enter the Second Number Number: - ");
        double num2 = sc.nextInt();
        System.out.print("Enter operator : - (% , *, +, -, /) ");
        String op = sc.next();

        switch (op) {
            case "+":
                System.out.println("Addintion is : " + (num1 + num2));
                break;

            case "*":
                System.out.println("Multiplication is : " + (num1 * num2));
                break;
            case "-":
                System.out.println("Subtraction is : " + (num1 - num2));
                break;
            case "/":
                System.out.println("Division is : " + (num1 / num2));
                break;
            case "%":
                System.out.println("Mode is : " + (num1 % num2));
                break;
            default:
                System.out.println("Please Select the Valid operatio");
                break;
        }
        sc.close();
    }
}
