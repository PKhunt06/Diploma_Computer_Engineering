// Extra-P-2 Write a program in Java to Multiplication of two number using Hierarchical inheritance

import java.util.Scanner;

class Multiplication {
    public int multiply(int a, int b) {
        return a * b;
    }
}

class MultiplicationResult extends Multiplication {
    public void getResult() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        int result = multiply(num1, num2);

        System.out.println("Multiplication result: " + result);

        scanner.close();
    }
}

public class Main {
    public static void main(String[] args) {
        MultiplicationResult multiplicationResult = new MultiplicationResult();
        multiplicationResult.getResult();
    }
}
