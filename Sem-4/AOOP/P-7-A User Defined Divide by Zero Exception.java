// P-7-A Write a program in Java to develop user defined exception for'Divide by Zero' error.

import java.util.Scanner;

class Main extends Exception {
    public Main(String message) {
        super(message);
    }

    public String toString() {
        return "Main: " + super.getMessage();
    }

    public static int divide(int a, int b) throws Main {
        if (b <= 0) {
            throw new Main("Error: Division by zero is not allowed.");
        }

        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter numerator: ");
        int a = scanner.nextInt();

        System.out.print("Enter denominator: ");
        int b = scanner.nextInt();

        try {
            int result = divide(a, b);
            System.out.println("Result: " + result);
        } catch (Main e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
