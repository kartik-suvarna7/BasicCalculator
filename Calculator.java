import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        float a = 0, b = 0, ans = 0;
        int op = 0;

        while (op != 5) {
            System.out.println("----Calculator Menu----");
            System.out.println("1.Addition");
            System.out.println("2.Subtraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Division");
            System.out.println("5.Exit");
            System.out.println("Select an operation:");

            while (!s.hasNextInt()) {
                System.out.println("Please enter a valid operation.");
                s.next();
                System.out.println("Select an operation again:");
            }
            op = s.nextInt();

            if (op >=1 && op <=5){
                System.out.println("Valid operation");
                if (op == 5) {
                    System.out.println("Exiting the calculator");
                    break;
                }
            }else{
                System.out.println("Invalid input! Please enter an operation between 1 and 5.");
                continue;
            }
            System.out.println("Enter first number:");
            while (!s.hasNextFloat()) {
                System.out.println("Invalid input! Please enter a valid positive number.");
                s.next();
                System.out.println("Enter a first number again:");
            }
            a =s.nextFloat();
            System.out.println("Enter second number:");
            while (!s.hasNextFloat()) {
                System.out.println("Invalid input! Please enter a valid positive number.");
                s.next();
                System.out.println("Enter a second number again:");
            }
            b =s.nextFloat();

            if (op == 1) {
                ans = a+b;
                System.out.println("Addition is " + ans);
            } else if (op == 2) {
                ans = a - b;
                System.out.println("Subtraction is " + ans);
            } else if (op == 3) {
                ans = a * b;
                System.out.println("Multiplication is " + ans);
            } else if (op == 4) {
                if (b != 0) {
                    ans = a / b;
                    System.out.println("Division is " + ans);
                } else {
                    System.out.println("Cannot divide by zero");
                }
            }
        }
        s.close();
    }
}