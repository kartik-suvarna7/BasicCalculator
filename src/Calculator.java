import java.util.Scanner;

public class Calculator {
    public static void main (String[] args) {
        Scanner s = new Scanner(System.in);
        float a = 0, b = 0, ans = 0;
        int op = 0;

        while (op != 5) {
            System.out.println("Enter First Number");
            a = s.nextFloat();
            System.out.println("Enter Second Number");
            b = s.nextFloat();
            System.out.println("Enter operation to perform 1.Addition,2.Subtraction,3.Multiplication,4.Division,5.Exit");
            while (!s.hasNextInt()) {
                System.out.println("Please enter a valid operation");
                s.next();
            }
            op = s.nextInt();
            if (op == 1) {
                ans = a + b;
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
            } else if (op == 5) {
                System.out.println("Exit");
                break;
            } else {
                System.out.println("Please enter a valid operation");
            }
        }
    }
    }




